---
Category: { Name: "Web App Developer" }
Module:  { Name: "Reusable Components" }
Chapter:  { Name: "Prefab Overview" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/v1xCKdSQpSEved6xMps2V7 }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=6B043B5917 }
---

Title- Prefab Overview
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FtSUw5uLj8HRi25bsXX5MJE_doc.png?alt=media&token=df37e789-966a-4979-9cf4-052efdb54e3c
Description- Welcome to this video on Prefabs. This video will give you an overview of what Prefabs are.

Title- What a Prefab is
Timestamp- 00:05
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FucLk1SmPBxgD4B2T9zgVux_doc.png?alt=media&token=33716db7-7b2c-4e1d-8202-4e509726f4cb
Description- A Prefab is an application component that bundles together several elements required to deliver a specific functionality. These elements include the user interface, business logic, event handling, or interactions with backend APIs. By packaging these elements together, Prefabs allow developers to encapsulate functionality into a single component that can be integrated into different parts of an application.

Title- Key Characteristics of Prefabs
Timestamp- 00:32
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2F1AJuTczFE6ujz96TzLsmoE_doc.png?alt=media&token=2951ed8d-66a4-4a41-8a86-eede2ae4a71d
Description- Prefabs have several characteristics that make them powerful in application development. They are reusable, meaning the same Prefab can be used across different pages or applications. They are also modular, encapsulating UI elements, services, properties, events, or methods into a single self-contained unit. Once published, Prefabs are distributable and can be shared across teams or across an entire organization. Prefabs can also integrate with backend services through APIs, enabling them to fetch and process data dynamically. Finally, Prefabs support seamless consumption, allowing applications to use them without needing to understand their internal structure.

Title- Prefab Features
Timestamp- 01:17
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2Fp1bsBSuFN1nwo2oqFJzeUx_doc.png?alt=media&token=0a6d8d68-5900-471f-ba30-98bf972e6eca
Description- Prefabs include several configurable features that enable interaction with the applications in which they are used. Properties allow developers to configure the behavior, appearance, or input data of the Prefab. Events enable the Prefab to communicate with the parent application by notifying it when specific actions occur. Methods allow the parent application to invoke functions within the Prefab, enabling external control or interaction with the component.

Title- How Prefab Communicates with an Application
Timestamp- 01:46
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FvRTeeBJe6a9mF4dvgC22yi_doc.png?alt=media&token=548b2013-b371-484b-8068-ab182284775e
Description- This diagram shows how a Prefab and an application are clearly separated, but still work together.

Title- Prefab Architecture (Prefab Layer)
Timestamp- 01:53
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FdQzcKhroAj88wGjzsczuBS_doc.png?alt=media&token=ebf7364f-52d5-45ef-b291-b814ce40a925
Description- On the left side is the Prefab, which is the reusable component.

Title- Prefab Architecture (Application Layer)
Timestamp- 02:00
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FmeWBfwZ1J454KAcVsmMQUd_doc.png?alt=media&token=512d38a5-a05d-4d27-bbf8-b0cc4ed290a3
Description- On the right side is the application, which is where the Prefab is used.

Title- Prefab Architecture Key Idea
Timestamp- 02:05
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FrvTVLwDSXJVNNpn9zRKKze_doc.png?alt=media&token=1ce70f9c-923d-4c54-ba1f-77bb5f488272
Description- The key idea is that the Prefab is responsible for the UI and interaction, while the application is responsible for data, logic, and backend communication.

Title- Prefab Architecture (UI Layer)
Timestamp- 02:10
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2F2cBpH4ajHmufMcFECC8rdf_doc.png?alt=media&token=d93931d7-ad2b-4e6d-8a60-7fdcf292a8a6
Description- Starting with the Prefab, the top layer is the UI. This includes the components, styles, and interactions that the user sees.

Title- Prefab Architecture (API Layer)
Timestamp- 02:22
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FrVoPRni4jsBUCSkXvDxNxu_doc.png?alt=media&token=26d56876-02b7-4d7c-bc51-c702e73e19dd
Description- Below that is the API layer, which defines how the Prefab communicates with the application. The API layer consists of three parts. Properties are used to receive data from the application and can also send updated values back. Events are used by the Prefab to notify the application when something happens, such as a user action. Methods are actions that the application can call on the Prefab to control its behavior.

Title- Prefab Architecture (Configuration & Assets)
Timestamp- 02:51
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FdKxnPA33ToRD1ymgkmhzrE_doc.png?alt=media&token=6163270e-5752-479d-8d30-96cc6ccecb7d
Description- Below this, the Prefab also contains configuration and assets such as scripts, styles, and images, and everything runs within the Prefab runtime.

Title- Prefab Architecture (Application Side)
Timestamp- 03:02
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2Fxk35G7KnXq5y7RXsQrZZWD_doc.png?alt=media&token=eed3a643-162d-4583-a160-5a39a770bc9f
Description- On the application side, the application manages variables and data, contains screens and components where the Prefab is placed, handles business logic, and connects to backend services or APIs.

Title- Prefab Architecture (Communication Layer)
Timestamp- 03:15
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FqtUYkYhGfWXDkZGtubYwTE_doc.png?alt=media&token=1198b12f-eacd-46e8-a185-59105a033c64
Description- The communication between the two happens through the flows shown in the center. The application passes data into the Prefab using properties. The application can call methods on the Prefab to trigger actions. When something happens inside the Prefab, it sends events back to the application. In some cases, the Prefab can also send updated values back through outbound properties.

Title- Overall Prefab Architecture
Timestamp- 03:41
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FuZxKd574NyxdUUmcuECsd3_doc.png?alt=media&token=4742be5c-b1a5-4240-bd77-c3d41c8bb7d3
Description- Overall, the application provides data and control, the Prefab handles the UI and interaction, and they communicate through properties, events, and methods. This separation is what makes Prefabs reusable and easy to integrate across different applications.

Title- Summary
Timestamp- 03:59
Thumbnail- https://static.guidde.com/v0/qg%2Fpxy1eXFnfbUOHGeNGS9SNmPztYW2%2Fv1xCKdSQpSEved6xMps2V7%2FkKnMDEvrAbRKTfPBbLv4G2_doc.png?alt=media&token=18e950bc-28f3-4f1e-9de9-319d3be6ba89
Description- Alright, so that's Prefabs in a nutshell. They bundle UI, logic, and API interactions into a single reusable component, while the application handles data and backend.
