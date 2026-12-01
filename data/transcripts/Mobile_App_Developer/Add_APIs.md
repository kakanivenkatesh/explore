---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Getting Started-Mobile" }
Chapter:  { Name: "Add APIs" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/qq7obcReuqiW75L6Fdvy8L }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=B0B926D10C }
---

Title- Add APIs
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2FbbREJPijZyz3Xc63w8noti_cover.png?alt=media&token=59d092cf-0841-41d2-b3bb-10a8ab9d817f
Description- Hi everyone, welcome back. In this video, we'll learn how to import API Bundles and REST API in WaveMaker Studio. Importing API allows us to quickly connect backend services and use them directly in our application.

Title- Open project
Timestamp- 00:15
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2FpKFeSsqf7RqqDj5NPgU4MY_doc.png?alt=media&token=8a557e87-c041-4950-9e7b-7300194e3c1e
Description- In WaveMaker Studio, open the project that was created in the previous video. From here, we'll import backend API.

Title- Navigate to APIs section
Timestamp- 00:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2FkemkMku4VQqFKDRDScAWpa_doc.png?alt=media&token=a8cd9fdb-9fe6-4174-9711-50a7217d852c
Description- From the left navigation panel, select APIs. This section is used to manage all backend integrations, including databases and API. WaveMaker provides multiple options to integrate services. For this demo, we'll focus on importing Swagger API and REST API.

Title- Import new API
Timestamp- 00:41
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2F9JZZpXznoj4NntsTTqS2PG_doc.png?alt=media&token=2804073c-f809-49c7-8036-6e38cebc65e4
Description- To import a new API click on plus button.

Title- Import API Bundles
Timestamp- 00:44
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2F3HhWXvJpYXmnhxRfERpRX3_doc.png?alt=media&token=e3ba2a23-d9f4-46a2-bbd4-bbdd0f740c02
Description- First, let's import a Swagger API. Click on API Bundle.

Title- Provide the Swagger definition URL
Timestamp- 00:49
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2F1ARq76s7RzLw6f2KURvUUH_doc.png?alt=media&token=cdda28cf-39e8-40f0-af38-a9e7a6c972a2
Description- This action will initiate Import API dialog to appear. Here, you can provide the Swagger definition URL, or upload a Swagger file in JSON or YAML format. You can find the swagger file ready to import in the description of this video.

Title- Choose file
Timestamp- 01:06
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2FimTikYqdDwXehx8eFrbQ1w_doc.png?alt=media&token=5ae9b543-23d8-4bf0-931d-fc73807ea920
Description- Once the Swagger details are provided, click on Next.

Title- Provide service name
Timestamp- 01:11
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2FmbWPGziy3cuBKrCvFN1FMA_doc.png?alt=media&token=64ce97ff-8a4c-45fa-bf64-4245cb9aed05
Description- WaveMaker reads the Swagger definition and lists all available API endpoints. Review the endpoints and provide the appropriate Service name and click on Import to complete the import process.

Title- API Bundles
Timestamp- 01:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2F4vsmUw19RJP8bedpDUkN2E_doc.png?alt=media&token=0c2c1778-1350-4696-a32b-e40372da328f
Description- After the import is complete, the Swagger service appears under the API Bundles section. Each endpoint is automatically converted into a service operation that can be used in the application.

Title- Import Rest APIs
Timestamp- 01:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2FmDkhsYi73x5kfx1jHVTPKz_doc.png?alt=media&token=6cee2c3b-f220-450e-8aeb-e9882f01527f
Description- Next, let's see how we can import a REST API. In the Import APIs dialog choose REST API.

Title- Enter the Base URL of the REST service
Timestamp- 01:43
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2F3GkybLGSGXJ8jfEoiA3YLr_doc.png?alt=media&token=8ffb219b-c350-4bcd-8edc-79156449e2f0
Description- Here, enter the Base URL of the REST service. You can find it in the description of this video. Then, define the HTTP method, you may also define here the request parameters, headers etc as required.

Title- Test the REST API
Timestamp- 01:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2F2t3M4tUvMv2VXHFSYzn7Lh_doc.png?alt=media&token=3e22ab9e-1ea5-4b8a-a3a0-070df4042d2d
Description- WaveMaker allows us to test the REST API directly within the Studio. To do this click on Test button.

Title- Validate the API response
Timestamp- 02:04
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2FtxeFAQEHxxKfA9oVFXcynH_doc.png?alt=media&token=43c0cc6b-06d7-41dc-be05-6f65b7900fbe
Description- Validate the API response and click on Import.

Title- REST API are ready to be used
Timestamp- 02:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2Fqq7obcReuqiW75L6Fdvy8L%2FekeUG3hADKHi5poLiQAe1F_doc.png?alt=media&token=4eb124b1-bfb1-4b02-a6a7-89f3a3c5363f
Description- After the import is complete, the Rest API will appear under the Rest APIs section. Once imported, both Swagger and REST API are ready to be used. They can be bound to UI components, used in page events, or called from server logic.

Title- Summary
Timestamp- 02:24
Thumbnail- 
Description- That's how you import Swagger and REST API in WaveMaker Studio. In the next video, we'll see how to create a page in WaveMaker to build application functionality. Thanks for watching, and see you in the next video.
