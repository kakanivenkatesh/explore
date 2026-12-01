---
Category: { Name: "Web App Developer" }
Module: { Name: "Security in Web Application" }
Chapter: { Name: "Cross-Origin Resource Sharing(CORS)" }
GuiddeUrl: https://embed.app.guidde.com/playbooks/qxyaXYawyRb7owpdTK9Qv2
AcademyUrl: https://academy.wavemaker.ai/Watch?wm=731F7902A0
---

Title- Quick guidde
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FqxyaXYawyRb7owpdTK9Qv2_2NFnurSWFzMNoNsKGmUNEC_cover.png?alt=media&token=6dcce726-3f7d-4814-8ea2-8874147ebac2
Description- This tutorial is a continuation of the topic of safeguards, and in previous tutorials, we covered XSS and SQL injection. In this, we will discuss about CORS.

Title- CORS (Cross-origin Resource Sharing) definition
Timestamp- 00:11
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FqxyaXYawyRb7owpdTK9Qv2_iArGHoWRxxW2ihvUvw4zhZ_doc.png?alt=media&token=f4ab3e7f-47b0-4f82-9787-1ec1b3b997b1
Description- CORS is a browser security policy blocking same-origin violations; it stops apps on one domain accessing resources from another domain unless permitted.

Title- Sharing resources across domains and setup path
Timestamp- 00:34
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FqxyaXYawyRb7owpdTK9Qv2_8PNDEvYNSezuQPMCBHTDci_doc.png?alt=media&token=de7c3520-8b5f-45c9-99a2-e2f562cedb7e
Description- If cross-domain access is required, configure CORS, specify trusted domains, and explore WaveMaker mobile app CORS settings.

Title- App 1 / App 2 scenario
Timestamp- 01:01
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FqxyaXYawyRb7owpdTK9Qv2_jnxquTVfGC6ZEUuEjJPabE_doc.png?alt=media&token=d934d7af-1193-4cfb-b192-1d2d517c177a
Description- To access department data across domains, Application 1 consumes Application 2’s API; CORS config must allow application 1 as origin.

Title- AppChef build + install flow
Timestamp- 01:36
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FqxyaXYawyRb7owpdTK9Qv2_663ommeemiTFXK652fEGUy_doc.png?alt=media&token=9a892aa8-4087-4d75-959d-0e6c27f8f76a
Description- Host app on cloud, use AppChef for APK/IPA packaging from WaveMaker studio, publish to app stores.

Title- WaveMaker CORS config path
Timestamp- 02:03
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FqxyaXYawyRb7owpdTK9Qv2_hzBpWJzDw4hg8hT9VX5Jxr_doc.png?alt=media&token=071a16f2-d805-4494-8d86-6bc378813405
Description- Open app2 in WaveMaker, API tab select hrdb department entity, go Security > Safeguards > toggle CORS > configure

Title- credentials/max-age/path entries/setup origin
Timestamp- 03:07
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FqxyaXYawyRb7owpdTK9Qv2_fgqYeGNQCRAcvA6SMvvhx6_doc.png?alt=media&token=f64bb6d7-af54-4270-a7ea-f862fd467946
Description- Configure allow credentials if needed, set Max Age, path entries (root/*), adjust allowed origins for each API path.

Title- save, preview, verify
Timestamp- 04:38
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FqxyaXYawyRb7owpdTK9Qv2_bhfyXSgZPLr9kkzMjgsTfJ_doc.png?alt=media&token=03919a56-7ad7-4b9b-8958-e960007676b5
Description- Save CORS configuration, preview app to host APIs, test device app access, confirm Department data flows with CORS enabled.

Title- summary
Timestamp- 05:07
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FqxyaXYawyRb7owpdTK9Qv2_8aqYLZjJ7muMBAurg5VTNw_doc.png?alt=media&token=21399379-e5ec-4fcb-8a18-48b4566145bd
Description- In this tutorial we covered CORS and steps to configure it in a WaveMaker mobile application.
