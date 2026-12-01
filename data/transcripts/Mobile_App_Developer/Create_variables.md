---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Getting Started-Mobile" }
Chapter:  { Name: "Create variables" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/seRRwCCkQ5SJidwkBz2CB6 }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=C4E89EDC6E }
---

Title- Create variables
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2FhgA2rZMvTFQjEfMNB2XnXg_cover.png?alt=media&token=ca75894c-4146-49fe-b6f2-5269b673a470
Description- Hi everyone, welcome back. In this video, we'll learn how to create a variable in WaveMaker Studio. Variables are used to store and manage data that can be reused across pages and components.

Title- Open project
Timestamp- 00:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2F7S6j6tShfh3xttudCtjaKN_doc.png?alt=media&token=f318345e-20b2-4d1f-8d11-1dc5eff57849
Description- I'm currently inside a project opened in WaveMaker Studio. We are on the main page. Let's give an appropriate title to the page. Click on title.

Title- Update page title
Timestamp- 00:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2F38z6ToAZcPGPxUwfe4ZFNo_doc.png?alt=media&token=64e8d667-1a27-4876-b765-6df9a2da2035
Description- Now, in the Properties panel, update the page title to Inventory. This helps clearly identify the purpose of the page within the application and ensures better structure and readability. Next, we will create a new variable for the Inventory page. Variables are used to store and manage data that can be reused across components within the page. In our case, the variable will help us hold inventory-related data which can later be bound to UI components like lists or cards. Creating a page-level variable ensures the data is organized, easily accessible, and dynamically manageable as the application grows.

Title- Create variable
Timestamp- 01:03
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2Ft8ycKTGVoaHeGqZNCSP9VT_doc.png?alt=media&token=c100f5c3-ca2c-4d06-a217-f6f398490589
Description- On the top left side of the Page Designer, click on Variables. Select option variable.

Title- Variable dialog
Timestamp- 01:10
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2Ft78T9pb1NV3huxcFvw9aLW_doc.png?alt=media&token=c41c3157-8889-4ea5-9dfb-b234e3a412fb
Description- This action will initiate variable dialog to appear. To create a new variable, click on New Variable.

Title- Choose the target action for variable
Timestamp- 01:17
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2FmMFxdtLbAtQ9SiT9MDmPYu_doc.png?alt=media&token=5d134446-b0cf-4c68-ae33-7495b8de23b0
Description- WaveMaker provides different types of variables based on the data source you want to work with. Database CRUD is used to perform create, read, update, and delete operations directly on database tables. Imported APIs are used when you want to consume external APIs that have been imported using an OpenAPI or Swagger definition. Database APIs allow you to access database data through auto-generated REST services. Web Service is used to call external REST services. Java Service lets you invoke custom backend Java logic. Security Service is used for authentication and authorization-related operations. In this case, we select Imported APIs as the target action because our data is coming from an external API that has already been imported into the project, and we want to bind that API response to the Inventory page. We will see more in detail about this in upcoming video. Please Select Imported API.

Title- Provide variable details
Timestamp- 02:21
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2FhXg7Y7UZarR2rzVDe5tueq_doc.png?alt=media&token=5c6ac066-a3b3-4c52-94ad-5f14dec6eed7
Description- Once we select Imported APIs, the New Variable dialog opens for the Inventory page. Let's go through each field one by one. First is the Service field. This shows the imported API service available in the project. Here, we select ITManagementBundle, which contains all the API endpoints related to inventory management. Next is the Type field. We choose Other Endpoints because we are calling a custom API endpoint, not performing standard CRUD operations on a database entity. The Method field lets us choose the specific API operation we want to call. We select findInventories because this API returns the list of inventory items, which we want to display on the Inventory page. The Name field is used to give a meaningful name to the variable. Naming it clearly helps identify its purpose when binding data to UI components. Next is the Owner field. We select Page as the owner because this variable is only required within the Inventory page and does not need to be accessed globally across the application. After entering all the details, click on Done to create the variable. This variable will be used to fetch inventory data.

Title- Save the variable
Timestamp- 03:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2FgDN3ZBmacbydTkaJbuM6UC_doc.png?alt=media&token=6e675601-d003-4753-af9b-5af988b0cc90
Description- Click on save and close.

Title- Variable is now ready to be used
Timestamp- 03:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2Feo2jbCKxRkHbWjBWxi3V1n_doc.png?alt=media&token=8928b530-96cc-4ffb-8930-d79ae7998e51
Description- The variable is now ready to be used in the page.

Title- Create another variable
Timestamp- 03:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2F5JxAd4HhNhkdncNPUY19xG_doc.png?alt=media&token=134b4cd2-e1a7-41a3-bcab-9e5ed53e6cf0
Description- Similarly we will create another variable with highlighted details.

Title- Variable appears in the Variables list
Timestamp- 03:44
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FseRRwCCkQ5SJidwkBz2CB6%2FsD4ajZm1imtQfT5MKWZb7p_doc.png?alt=media&token=5a0d5ab0-3f56-464d-a255-df7c80fe4033
Description- After saving, the variable appears in the Variables list. These variables are now ready to be used in data binding, events, or expressions. We will be using these variables in the upcoming videos.

Title- Summary
Timestamp- 03:58
Thumbnail- 
Description- That's how you create a variable in WaveMaker Studio. In the next video, we'll see how to bind variables to UI components and use them in application logic. Thanks for watching, and see you in the next video.
