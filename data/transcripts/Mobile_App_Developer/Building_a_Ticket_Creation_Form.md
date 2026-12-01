---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Getting Started - Mobile" }
Chapter:  { Name: "Building a ticket creation form" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/iHjN9i9QFwMbsnNDwiQmno }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=53A66FBBE0 }
---

Title- Building a ticket creation form
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FeBBRg24QMoDQ1Z4M66vzPU_cover.png?alt=media&token=8cbf7a30-960f-47e7-a917-2333bb1216a8
Description- Hi everyone! In this video, we're going to build a fully functional Ticket Creation form. You'll see how to configure form fields bind them to datasets—so users can easily submit new tickets.

Title- Open project
Timestamp- 00:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FkiC8v4kpfPB1cTjdeX4Ywu_doc.png?alt=media&token=bb34230d-23e0-4592-9b77-adb3330aeeb7
Description- To get started, open your WaveMaker workspace and go to the project you want to work on.

Title- Navigate to the Tickets page
Timestamp- 00:18
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F85cBtsUNCpkZBR7iob5UGf_doc.png?alt=media&token=3c3192c4-91b4-4973-a378-d465eedd0df3
Description- Now, navigate to the Tickets page from the left menu. This is where we'll build the ticket creation flow. The use case here is simple — when the user clicks on the Create Ticket button,

Title- About request form
Timestamp- 00:31
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Fqn9bfKLSwa15oC7Ghhff9k_doc.png?alt=media&token=c9406b28-ca69-4759-bbf8-7c79d8c31f7f
Description- They should be able to submit a new request. In the next steps, we'll configure the form and set up the logic to handle ticket creation.

Title- Submitted request will be added to the list
Timestamp- 00:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FemnaY9wU1thpzZXPTSKtSm_doc.png?alt=media&token=bbb2b370-022b-4560-ab65-7dfc3c7819ce
Description- Any data submitted through the form will be automatically added to the list of tickets on this page.

Title- Submit the form data
Timestamp- 00:45
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FkJT4ZEpFkzYEQKqTdoK5AA_doc.png?alt=media&token=88c05ef4-b015-4dca-8220-59a11decaf55
Description- To submit the form data, we'll use a REST API with the POST method. Click on the plus button to import the API.

Title- Import APIs
Timestamp- 00:54
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FefLSxyLS3XqJbz6QjLyrXm_doc.png?alt=media&token=4dfe4880-a8ab-4a5c-b2b8-f97165067d6e
Description- In the Import API dialog, choose REST API from the available options.

Title- Provide REST endpoint URL
Timestamp- 00:59
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F223P9g9bc2t422C4hjguwC_doc.png?alt=media&token=1f068f54-b898-4b26-816d-48579623558d
Description- Here, we'll provide the REST endpoint URL which you can find in the description of this video and select POST, since we're submitting data from the form.

Title- Body params
Timestamp- 01:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F3uWN5sF9qiDjv5UEQgAReq_doc.png?alt=media&token=ec721b1f-8833-43e7-a3a0-c40aba0f5894
Description- Next, switch to the Body Params tab and provide the request payload. This data represents the ticket details that will be sent from the form to the backend service.

Title- Test the APIs
Timestamp- 01:18
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FbZa3XbCTDomunDBKDrDhpb_doc.png?alt=media&token=07c0c41e-0901-4bab-b9d7-6d7f157a59e1
Description- Once the content is added, click Test to verify that the API is working as expected. Once the test is successful, you can see the response returned by the service. Now, click Import to add this API to the project so we can use it in our form.

Title- Add APIs to the project
Timestamp- 01:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F3sPsSer5r8KsXmoLSRJuMQ_doc.png?alt=media&token=4f25c70c-cb17-4afe-a01d-4af6c4e9aff6
Description- After clicking Import, the API is added to the project and appears under Imported APIs. Here, you can see the newly created POST service for ticket creation along with its response structure. This confirms that the API is ready to be used for binding data from the form.

Title- Create a new page
Timestamp- 01:54
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FidDT1SMUVP9ATrboMmniS3_doc.png?alt=media&token=eb77b40c-e524-405b-9992-1e5efa0d1962
Description- Go to the pages section and click on plus button to create a new page.

Title- Enter page name
Timestamp- 01:58
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Fp2upVwfo55TNuP44JCA6ve_doc.png?alt=media&token=9d138abf-1eda-41db-a9a5-b89a936c6567
Description- Give the page name as Create Ticket.

Title- Ticket creation form
Timestamp- 02:01
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Fds9BVxBpec6cPNzrKXrKY9_doc.png?alt=media&token=22b491c2-acbd-4d03-979a-eb05e4914d91
Description- This page will hold the ticket creation form. Click on the top nav.

Title- Page title
Timestamp- 02:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F1xJ2dUZ4hT5d31k6eQ7MSF_doc.png?alt=media&token=74556359-0d00-4bed-836f-587ffe54e44b
Description- Enter page title. Now, let's create the required variables and keep them ready. These variables will help us bind the form fields to the dataset. When the user submits the form, the posted data will automatically be added to the tickets list. To get started, click on Variables.

Title- Service variables
Timestamp- 02:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FuibyJwnqxUAGDwScmDhz6C_doc.png?alt=media&token=abc4db10-41d7-4190-af55-38758c0ca36e
Description- We will be creating two service variables. These will help us submitting new ticket requests. Click on New Variable to continue.

Title- Post Rest API
Timestamp- 02:31
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F2bT9k2smJo88nVdhnAaqxa_doc.png?alt=media&token=061b7292-b3ac-4bc3-94ab-d814320ba930
Description- We will set the first variable to the POST REST API imported earlier.

Title- Get APIs
Timestamp- 02:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Fg1sqiHot4j2NHZRcL4zDZz_doc.png?alt=media&token=ab2f197b-1d9d-4a14-9a45-24142f11af74
Description- Next, we will set the second variable to the highlighted service that we created in the previous video.

Title- Choose the target action for the variable
Timestamp- 02:42
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FraocqWGMSHBTjCFDKtQMyw_doc.png?alt=media&token=2c314860-022a-4292-add9-60bdeafa0468
Description- Start by selecting Web Service, which allows us to connect to the REST API.

Title- Select the service
Timestamp- 02:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F9hMHzWqqHFiVdn9Tfj3BgT_doc.png?alt=media&token=b7ea95aa-b019-4191-87db-29a1a8abe98c
Description- Select the service, enter the name as shown, and click on Done.

Title- The variable is ready to be used
Timestamp- 02:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FiGRkThfaQLUjs4LLA3uztK_doc.png?alt=media&token=eff01a07-f17d-4ccd-8556-d713b76b2444
Description- You can now see the newly created variable listed here. Click Save & Close to store the configuration and exit the dialog. Also, ensure that both behavior options—Update Data on Input Change and Request Data on Page Load—remain unchecked. Keep both options unchecked because this variable is intended to run only when triggered manually, such as during form submission. Enabling Update Data on Input Change would call the API every time a field changes, leading to unnecessary requests. Similarly, Request Data on Page Load would invoke the service as soon as the page opens, which isn't required for this setup and could impact performance.

Title- Create second variable
Timestamp- 03:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FbXCGEqM7YwZE3vs5oCHbSY_doc.png?alt=media&token=7c85c4b9-39d7-4a43-ad0d-2610fbb8e0f1
Description- Lets create second variable, here select service as GetReference.

Title- Select service and provide a name
Timestamp- 03:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Fm8T5cAXafUVJCJvn8D4eno_doc.png?alt=media&token=d7266a90-4539-4ea5-982f-0f9cc9a796a5
Description- Enter name and click on done.

Title- Save the variable
Timestamp- 03:42
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Fo1NVCbDuCF8vtyTdjycbkx_doc.png?alt=media&token=c33fe8bf-0165-48fe-abca-378c89d3cc08
Description- Click on save and close, the variables are ready to be used in the form.

Title- Add form component
Timestamp- 03:46
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F1wLiQBWvdaTTKEoJgjBW6U_doc.png?alt=media&token=d6d1a858-4e0b-4ddd-9e78-2f1a1bc9b9aa
Description- Navigate back to the page. Drag and drop form on to the canvas.

Title- Configure Form
Timestamp- 03:51
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FwqEmXpvKa6BMYSV8JncBUk_doc.png?alt=media&token=f22b1939-9b8e-4587-954e-b09859269a93
Description- This action will open the Configure Form dialog. Here, select the form submit variable.

Title- Select a template
Timestamp- 03:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FpxPJ54nMKBdx9RszP99WX4_doc.png?alt=media&token=7cc40595-c2d4-4aa0-959d-ad7c181eb2f8
Description- You will find the template already selected, click on next.

Title- Configure fields
Timestamp- 04:01
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FxyAH6o1gzTsNP4Qv7vECc8_doc.png?alt=media&token=88d15dbe-8e81-4386-b716-9bd7b698111d
Description- Here, I've updated the titles for fields such as Category, Device Type, Priority, and Status. I've also set the View As option to Select for these fields to match the design. Click Done to continue.

Title- Update the labels
Timestamp- 04:15
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F3nvg84j59iEpo7jGx6wMs6_doc.png?alt=media&token=6848211f-5c3b-4e06-b322-96a072d33b82
Description- Great! The form is now ready. Next, let's update the labels on the form.

Title- Adjust the alignment of the fields
Timestamp- 04:20
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FsTw3ykF6qhyR2WNfvdounC_doc.png?alt=media&token=67c07474-1def-467e-9c2c-80623f2b4d25
Description- Let's first adjust the alignment of the fields as per the design. We'll keep the Title at the top and move the Description field to the bottom of the form. To do this, go to Advanced Settings.

Title- Advanced settings
Timestamp- 04:32
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FcDbNk65NTP4fdGrNzBJpdD_doc.png?alt=media&token=673b83aa-2968-4449-aca9-1f25733042be
Description- Select title field and start pressing up arrow key.

Title- Field positioning on the top
Timestamp- 04:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FwedtetE7Q8nPdM6jEAQuSp_doc.png?alt=media&token=a5b19d7d-b26f-4be0-9c1f-591f840c44a0
Description- Till the field is positioned on the top of the list.

Title- Field positioning on the bottom
Timestamp- 04:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Fv8AV5LGvJ1JvMJepeUonQ8_doc.png?alt=media&token=4aaa6e21-bbc3-4359-9b2d-cc31f1ba4f91
Description- Similarly select description field and press down arrow key.

Title- Save the changes
Timestamp- 04:43
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Fd4dpRg3h3ntyNKAixESnUm_doc.png?alt=media&token=8a5ae47c-983e-402a-a345-01a20efecdf5
Description- To position it in the bottom. Click on save to save the changes.

Title- Notice the change
Timestamp- 04:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F6N2WDxYgFMspgfYKjmgezk_doc.png?alt=media&token=e02ed728-f881-48ad-9f44-8f1c4c943d48
Description- Great now you can notice the change.

Title- Bind the Category field
Timestamp- 04:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FfFVjpydA6LsE2ipQ4NHQgn_doc.png?alt=media&token=daadb200-9c15-40dc-b9ec-00c2834ce78a
Description- Finally, bind the Category field to the category list so the dropdown displays the available options for users to select. Scroll down in the Properties panel to locate the Dataset value for this component, then click the Bind icon.

Title- Expand the Variables node
Timestamp- 05:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F2e2di8QEDtQEjiqvADPCk7_doc.png?alt=media&token=4c72daed-2165-41c9-aba5-abfa19ec7be5
Description- This action will open the Bind dialog. Expand the Variables node, select the Category, and then click on Bind.

Title- Data field
Timestamp- 05:13
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F45J4d1B4sxSLXpbt9sKBSC_doc.png?alt=media&token=c2ab4555-b2df-471a-a044-618710bf16a5
Description- Next select data field as ID and display field as name.

Title- Select device type
Timestamp- 05:17
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FkeQJtmjZEGRbVELHwQvYCc_doc.png?alt=media&token=fccc18c4-768f-42bc-b1f4-bf899be33981
Description- Now select device type.

Title- Provide dataset value and display field
Timestamp- 05:20
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FbTohHTcKUeWHyYL5Hxknbv_doc.png?alt=media&token=8d619abe-6dfa-4ee1-8017-557277c706fc
Description- And do the binding as shown here. Similarly select next field, bind it to device type dataset and value for data field and display field as ID and Name respectively. Repeat the same steps for the remaining two dropdowns Priority and Status. With that, we've finished all the configuration and bindings for the Form component.

Title- Add a navigation action
Timestamp- 05:41
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Fa52SBKv2EyyuWyRs8JV85C_doc.png?alt=media&token=6bed002a-6bdd-4ff4-96cd-d484a0712511
Description- Now that we've completed the form configuration, the next step is to add a navigation action. Once the user submits the ticket form successfully, they should be redirected back to the Tickets page. To do this, go to the top panel and click on Actions. Here, we'll create a new action that triggers after the form submission. This action will handle the navigation and ensure a smooth user experience by automatically taking the user back to the Tickets list page. This way, after creating a ticket, users can immediately see their submitted request in the Tickets page.

Title- New action
Timestamp- 06:18
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FptvXTbGDwcE9Zgkxr68TdA_doc.png?alt=media&token=fd91fc15-9c8f-4d9f-8889-9b8f134fd4c9
Description- Click on new action.

Title- Choose the target action for the variable
Timestamp- 06:20
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FrzkJmyRgiAWkEZgDoRZY8L_doc.png?alt=media&token=c2d47c08-b495-46eb-937b-67bed0c605a5
Description- Here, we need to choose the target action for the variable. From the available options, select Navigation. The Navigation action allows us to redirect the user to another page after the form submission is completed successfully. Since our goal is to take the user back to the Tickets page after creating a ticket, we'll use this Navigation option. Select Navigation, and then proceed to configure the target page.

Title- Configure the Navigation action
Timestamp- 06:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F67qLPgnwRESnKv6kattWBb_doc.png?alt=media&token=6969135e-0f3f-481b-b926-aaf918b0d869
Description- Now we'll configure the Navigation action. For the Navigation Target, select Page. Next, under Page Name, choose the Tickets page — since this is where we want the user to be redirected after submitting the form. You can provide a meaningful name for this action, such as NavigationActionTickets, to keep it clear and maintainable. Keep the Owner set to Page. Once all the required fields are configured, click on Done to save the action.

Title- Save the changes
Timestamp- 07:19
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F8e9godQQEuQqB5RVRfbx3T_doc.png?alt=media&token=c9c9d24c-d3d3-466e-a319-fd4b834b468d
Description- Click on save and close.

Title- Add onSuccess property to the variable
Timestamp- 07:21
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F6Qz3YvPMYh6RamEmh4mRA1_doc.png?alt=media&token=9b5bb28b-3a34-4623-a27b-7ca2ffe4630f
Description- Next, select the Post Ticket Form variable. Go to the Events tab. Under the On Success event, click on the dropdown and choose JavaScript. We are adding this because once the service call is successful — meaning the ticket has been created — we want to trigger the navigation logic. By configuring the On Success event, we ensure that the redirection happens only after the ticket is successfully submitted.

Title- To add function template
Timestamp- 07:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FnqnWgojHYv96ym5X9shpdi_doc.png?alt=media&token=1ca8c408-9a7d-4c63-b97c-cc14fa560811
Description- Click on the link click here.

Title- Add logic to trigger the navigation action
Timestamp- 07:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FfX8xHsQxSRmTH6Twcon8bB_doc.png?alt=media&token=46b38228-ff90-426a-8709-2cee328e162f
Description- Now, inside the JavaScript editor, we'll write the logic to trigger the navigation action after the ticket is successfully created. Here, we define the onSuccess function for the Post Ticket Form variable. Inside this function, we call the navigation action that we created earlier. We pass the required data — such as the Ticket ID — and then invoke the action. This ensures that once the ticket is created successfully, the application automatically redirects the user to the Tickets page. After entering the script, make sure to save your changes.

Title- Request body
Timestamp- 08:28
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F5B7zzzQNFnz1WgGu6CNbeo_doc.png?alt=media&token=68f90474-2dc1-448f-bcd4-7a36bafa345c
Description- Now, go back to the Post Ticket Form variable and open the Data tab. Here, you'll see the Request Body under Input Fields. Make sure to delete the existing Request Body binding. This step is important because if we keep the previous request data, the same payload may be reused every time a new ticket is submitted. By clearing it, we ensure that each submission sends fresh data entered by the user in the form. Once removed, save the changes.

Title- Configure the Create Ticket button
Timestamp- 08:58
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Fa1QPT8pEBbXrfxB1AznG7z_doc.png?alt=media&token=5aa2a489-bcbd-46b6-b8e1-879fd0f6b2a3
Description- Finally, let's configure the Create Ticket button. Open the Tickets page and select the Create Ticket button. Now go to the Events tab. Under the On Tap event, select the navigation action — in this case, Go to Page CreateTicket. This ensures that whenever the user clicks on the Create Ticket button, they are redirected to the Create Ticket page. With this, the navigation flow from the Tickets page to the ticket creation form is successfully configured. Lets Preview.

Title- Preview
Timestamp- 09:30
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2F5iWK1b1nuQMfkVPUpLX331_doc.png?alt=media&token=8bc9c175-8b9a-4e3f-acdb-36a0d3f8d235
Description- Click on create ticket button.

Title- Create ticket form
Timestamp- 09:32
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2Funnu49DzGLbjqQ5pwFY3Ur_doc.png?alt=media&token=9a5e91ab-ae5f-4fb9-9a41-d10b9f6afda0
Description- Great! Create ticket form appears.

Title- New IT ticket request
Timestamp- 09:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FoJTotdAa1J8tUQfGezzLkn_doc.png?alt=media&token=f4949b4b-d909-44ad-92c6-44238dfa8f0c
Description- Enter new IT ticket request and click on save.

Title- New ticket get added
Timestamp- 09:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FiHjN9i9QFwMbsnNDwiQmno%2FjE5MUNFcS7FN5P37mBMAH2_doc.png?alt=media&token=4aaa481b-2e92-47b2-94a1-23ddc97d3705
Description- The new ticket get added in the list. To summarize, we configured the form component, bound all select fields to their respective datasets, and connected the Create Ticket button to open the dialog. Now you have a complete, working Ticket Creation flow that lets users submit new tickets directly from your page. Thanks for watching, and happy building with WaveMaker!
