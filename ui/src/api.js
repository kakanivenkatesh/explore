// Every call from the browser goes through these two helpers, so you can see exactly what the UI sends.

// Plain REST call to the backend (through the Vite proxy).
export async function getJson(url) {
  const res = await fetch(url)
  const text = await res.text()
  let data = null
  try { data = text ? JSON.parse(text) : null } catch { data = { raw: text } }
  if (!res.ok) throw new Error((data && data.error) || `HTTP ${res.status}`)
  return data
}

// One MCP message: JSON-RPC 2.0 POSTed to /mcp. Returns { request, response } so the UI can show both.
let nextId = 1
export async function mcp(method, params = {}) {
  const request = { jsonrpc: '2.0', id: nextId++, method, params }
  const res = await fetch('/mcp', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(request),
  })
  const text = await res.text()
  let response = null
  try { response = text ? JSON.parse(text) : null } catch { response = { raw: text } }
  return { request, response, status: res.status }
}
