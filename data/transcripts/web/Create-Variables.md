---
Category: { Name: "Web App Developer" }
Module:  { Name: "Getting Started - Web" }
Chapter:  { Name: "Create Variables" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/mwhW5d7YG8iwgEy5cSgEWC }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=FE313FA8F8 }
---

Title- Quick guidde
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmwhW5d7YG8iwgEy5cSgEWC%2Fh5Evb8od9r4DdbgvvYz6kk_cover.png?alt=media&token=45160079-3e5c-4c90-81c7-2ea2477214b9
Description- Hi everyone, welcome back. In this video, we'll learn how to create a variable in WaveMaker Studio. Variables are used to store and manage data that can be reused across pages and components.

Title- Open Project
Timestamp- 00:13
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmwhW5d7YG8iwgEy5cSgEWC%2FqWVd6nkcBprUkQ7JTUM4j1_doc.png?alt=media&token=8ab77001-5671-41e9-9081-41638d9ea002
Description- I'm currently inside a project opened in WaveMaker Studio. To create a variable, first open the page named as Inventory where the variable will be used.

Title- Go to Variables
Timestamp- 00:24
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmwhW5d7YG8iwgEy5cSgEWC%2FdZ22yYhXGishQF32fr7ztx_doc.png?alt=media&token=9bad60c4-86bc-4ebb-9295-e93b18327ccc
Description- On the top left side of the Page Designer, click on Variables. Select option variable.

Title- Add New Variable
Timestamp- 00:31
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmwhW5d7YG8iwgEy5cSgEWC%2FjnRq5QPj6nZPeSmwLDew2D_doc.png?alt=media&token=4f5d4310-6520-4495-b90e-863d1a5d8cc3
Description- This action will initiate variable dialog to appear. To create a new variable, click on New Variable.

Title- Choose the Target Action for Variable
Timestamp- 00:38
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmwhW5d7YG8iwgEy5cSgEWC%2F8ixP1rk9vG19G82sYtsLbL_doc.png?alt=media&token=e7807d29-b2a6-485b-8cf8-4703b574b2f8
Description- WaveMaker provides different types of variables based on the data source you want to work with. Database CRUD is used to perform create, read, update, and delete operations directly on database tables. Imported APIs are used when you want to consume external APIs that have been imported using an OpenAPI or Swagger definition. Database APIs allow you to access database data through auto-generated REST services. Web Service is used to call external REST services. Java Service lets you invoke custom backend Java logic. Security Service is used for authentication and authorization-related operations. In this case, we select Imported APIs as the target action because our data is coming from an external API that has already been imported into the project, and we want to bind that API response to the Inventory page. We will see more in detail about this in upcoming video. Please Select Imported API.

Title- Provide Variable's Details
Timestamp- 01:41
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmwhW5d7YG8iwgEy5cSgEWC%2FnSCqPLtiLvJ6VBi6n7bZnH_doc.png?alt=media&token=6d2dd4a5-4cd9-4126-8f57-782d7bfaf469
Description- Once we select Imported APIs, the New Variable dialog opens for the Inventory page. Let's go through each field one by one. First is the Service field. This shows the imported API service available in the project. Here, we select ITManagementBundle, which contains all the API endpoints related to inventory management. Next is the Type field. We choose Other Endpoints because we are calling a custom API endpoint, not performing standard CRUD operations on a database entity. The Method field lets us choose the specific API operation we want to call. We select findInventories because this API returns the list of inventory items, which we want to display on the Inventory page. The Name field is used to give a meaningful name to the variable. Naming it clearly helps identify its purpose when binding data to UI components. Next is the Owner field. We select Page as the owner because this variable is only required within the Inventory page and does not need to be accessed globally across the application. After entering all the details, click on Done to create the variable. This variable will be used to fetch inventory data. Click on Done.

Title- Save Variable
Timestamp- 03:02
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmwhW5d7YG8iwgEy5cSgEWC%2FaN7jMDVcfQku1a5QPuDEFb_doc.png?alt=media&token=24a32a7e-4066-4676-81e2-2e428bbce0a2
Description- Click on save and close.

Title- The Variable is Ready to be Used
Timestamp- 03:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmwhW5d7YG8iwgEy5cSgEWC%2F1UQrqBFE9tCAyzTULtPgkz_doc.png?alt=media&token=09aa27ed-75c0-4d41-8305-96f9f8c943af
Description- The variable is now ready to be used in the page.

Title- Create Another Variable
Timestamp- 03:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmwhW5d7YG8iwgEy5cSgEWC%2F1yYwRfZGs4hdc7zZppSkbc_doc.png?alt=media&token=5d33d41b-f2aa-450c-83b9-c9a5b57b3e1c
Description- Similarly we will create another variable with highlighted details.

Title- All Variables Appear Under the Variable List
Timestamp- 03:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmwhW5d7YG8iwgEy5cSgEWC%2F5FyjaAQ7saKb1fDLXzcfq6_doc.png?alt=media&token=f6e0d9aa-13f0-42a8-931c-6891521de83f
Description- After saving, the variable appears in the Variables list. These variables are now ready to be used in data binding, events, or expressions. We will be using these variables in the upcoming videos. That's how you create a variable in WaveMaker Studio. In the next video, we'll see how to bind variables to UI components and use them in application logic. Thanks for watching, and see you in the next video.
