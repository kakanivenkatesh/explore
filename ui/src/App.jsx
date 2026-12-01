import { useEffect, useState } from 'react'
import { getJson, mcp } from './api.js'

export default function App() {
  const [tab, setTab] = useState('catalog')
  return (
    <div className="app">
      <header>
        <h1>Academy Catalog</h1>
        <nav>
          <button className={tab === 'catalog' ? 'on' : ''} onClick={() => setTab('catalog')}>Catalog</button>
          <button className={tab === 'mcp' ? 'on' : ''} onClick={() => setTab('mcp')}>MCP tools</button>
        </nav>
      </header>
      {tab === 'catalog' ? <Catalog /> : <McpPanel />}
    </div>
  )
}

// ---- Tab 1: certifications -> modules -> chapters (UI -> backend -> Academy dev API)
function Catalog() {
  const [list, setList] = useState(null)
  const [selected, setSelected] = useState(null)
  const [detail, setDetail] = useState(null)
  const [error, setError] = useState('')

  useEffect(() => {
    getJson('/api/certifications').then(setList).catch((e) => setError(e.message))
  }, [])

  const open = (c) => {
    setSelected(c.id); setDetail(null); setError('')
    getJson(`/api/certifications/${c.id}`).then(setDetail).catch((e) => setError(e.message))
  }

  return (
    <main className="two">
      <section>
        <h2>Certifications {list && <span className="muted">({list.length})</span>}</h2>
        {error && <div className="err">{error}</div>}
        {!list && !error && <p className="muted">Loading from the backend...</p>}
        {list && list.map((c) => (
          <button key={c.id} className={'card' + (selected === c.id ? ' sel' : '')} onClick={() => open(c)}>
            <b>{c.title}</b>
            <span className="muted">{c.category} · {c.moduleCount ?? 0} modules · {c.totalDuration ?? 0} min · {c.access}</span>
          </button>
        ))}
      </section>
      <section>
        <h2>Modules</h2>
        {!selected && <p className="muted">Pick a certification.</p>}
        {selected && !detail && !error && <p className="muted">Loading...</p>}
        {detail && (
          <>
            <h3>{detail.title}</h3>
            <p>{detail.description}</p>
            {(detail.modules || []).map((m) => (
              <div className="module" key={m.id}>
                <b>{m.sequence != null ? `${m.sequence}. ` : ''}{m.title}</b>
                <ul>
                  {(m.chapters || []).map((ch) => (
                    <li key={ch.id}>{ch.title} {ch.duration != null && <span className="muted">({ch.duration} min)</span>}</li>
                  ))}
                </ul>
              </div>
            ))}
            <details><summary>Raw JSON from the backend</summary><pre>{JSON.stringify(detail, null, 2)}</pre></details>
          </>
        )}
      </section>
    </main>
  )
}

// ---- Tab 2: talk to the MCP server by hand (initialize -> tools/list -> tools/call)
function McpPanel() {
  const [tools, setTools] = useState([])
  const [tool, setTool] = useState('')
  const [args, setArgs] = useState('{}')
  const [log, setLog] = useState([])

  const run = async (method, params) => {
    const r = await mcp(method, params)
    setLog((l) => [r, ...l])
    return r
  }
  const handshake = async () => {
    await run('initialize', { protocolVersion: '2025-03-26', capabilities: {}, clientInfo: { name: 'catalog-ui', version: '1.0.0' } })
    const r = await run('tools/list')
    const t = r.response?.result?.tools || []
    setTools(t)
    if (t.length) { setTool(t[0].name); setArgs(t[0].inputSchema?.required ? '{"certificationId": 1}' : '{}') }
  }
  const call = () => {
    let parsed = {}
    try { parsed = JSON.parse(args || '{}') } catch { alert('Arguments must be valid JSON'); return }
    return run('tools/call', { name: tool, arguments: parsed })
  }

  return (
    <main className="two">
      <section>
        <h2>MCP server (:8001)</h2>
        <p className="muted">MCP is JSON-RPC over HTTP POST. Step 1 is the handshake, step 2 lists tools, step 3 calls one.</p>
        <button onClick={handshake}>1. initialize + tools/list</button>
        {tools.length > 0 && (
          <>
            <h3>Tools</h3>
            {tools.map((t) => (
              <label key={t.name} className="tool">
                <input type="radio" name="tool" checked={tool === t.name} onChange={() => { setTool(t.name); setArgs(t.inputSchema?.required ? '{"certificationId": 1}' : '{}') }} />
                <span><b>{t.name}</b><br /><span className="muted">{t.description}</span></span>
              </label>
            ))}
            <h3>Arguments (JSON)</h3>
            <textarea rows={3} value={args} onChange={(e) => setArgs(e.target.value)} />
            <button onClick={call}>2. tools/call</button>
          </>
        )}
      </section>
      <section>
        <h2>JSON-RPC log (newest first)</h2>
        {log.length === 0 && <p className="muted">Nothing sent yet.</p>}
        {log.map((r, i) => (
          <details key={i} open={i === 0}>
            <summary>{r.request.method} <span className="muted">HTTP {r.status}</span></summary>
            <pre>{JSON.stringify(r.request, null, 2)}</pre>
            <pre>{JSON.stringify(r.response, null, 2)}</pre>
          </details>
        ))}
      </section>
    </main>
  )
}
