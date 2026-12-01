---
Category: { Name: "Web App Developer" }
Module:  { Name: "Getting Started - Web" }
Chapter:  { Name: "Building a ticket creation form" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/98UN1tgpQ8aFLnjaSDJR13 }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=192984372D }
---

Title- Build ticket creation form
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Ftq4cfCWNBwQvYebmMTcpAT_cover.png?alt=media&token=a256c409-4e6b-448e-b0e9-1daa5ee20ae5
Description- Hi everyone! In this video, we're going to build a fully functional Ticket Creation form. You'll see how to configure form fields, bind them to datasets, and launch the form using a dialog—so users can easily submit new tickets.

Title- Open the project
Timestamp- 00:14
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fobof6FPrz1HbeoQEYLu142_doc.png?alt=media&token=337108e1-6901-4849-beb5-873e37f694e3
Description- To get started, open your WaveMaker workspace and go to the project you want to work on.

Title- Navigate to the Tickets page
Timestamp- 00:20
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fg9XXqbPVN8F2hh5Tsmu178_doc.png?alt=media&token=cef28a98-86b8-4a9e-8c8a-252483bc689b
Description- Navigate to the Tickets page from the left menu. This is where we'll build the ticket creation flow. Here, we'll add a form.

Title- Plan the Create Ticket Dialog
Timestamp- 00:29
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fs6deeNxfpn65PVHBX6wUYz_doc.png?alt=media&token=139e06ce-7366-4886-bd2c-79aa1d807705
Description- That opens when the user clicks Create Ticket.

Title- Review Tickets Page Workflow
Timestamp- 00:32
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FeiqkU5PwHGJx6ZY2BdR8Zk_doc.png?alt=media&token=78b27fb5-b001-4df2-a119-aff025db3649
Description- Any data submitted through the form will be automatically added to the list of tickets on this page.

Title- Start Importing the REST API
Timestamp- 00:38
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fp7gcw739EY4LDDhS2c2dho_doc.png?alt=media&token=7527f454-d840-4af0-82f7-895872a7ec6e
Description- To submit the form data, we'll use a REST API with the POST method. Click on the plus button to import the API.

Title- Select REST API Option
Timestamp- 00:46
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FmZ1sRcFEadivpGBNXJkMYe_doc.png?alt=media&token=6c181baf-f40c-4e12-8684-d8128e939c5d
Description- In the Import API dialog, choose REST API from the available options.

Title- Configure API Endpoint and Method
Timestamp- 00:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FmMBrh1RjdCzAEuLaYZLVy6_doc.png?alt=media&token=b0914c38-7e30-493b-a6ef-e9f774fcdeb0
Description- Here, we'll provide the REST endpoint URL which you can find in the description of this video. Select method as POST, since we're submitting data from the form.

Title- Add Request Body Parameters
Timestamp- 01:02
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FaWuLVPLoFioUG7kbqFMBnQ_doc.png?alt=media&token=f86363b6-f97b-4b72-bc8c-4c1700e73bb7
Description- Next, switch to the Body Params tab and provide the request payload. This data represents the ticket details that will be sent from the form to the backend service. Once the content is added, click Test to verify that the API is working as expected.

Title- Test the REST API
Timestamp- 01:18
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FjAfSq6ACipVPLNewHcPVJB_doc.png?alt=media&token=f37122f9-7c93-4654-8764-b671c5c2f498
Description- Once the content is added, click Test to verify that the API is working as expected. Once the test is successful, you can see the response returned by the service. Now, click Import to add this API to the project so we can use it in our form.

Title- Import the API into the Project
Timestamp- 01:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FdQ5tYJYxZYSd14LAcBD238_doc.png?alt=media&token=e3f483f0-4671-4d0f-8389-ba0bbb12bc04
Description- After clicking Import, the API is added to the project and appears under Imported APIs. Here, you can see the newly created POST service for ticket creation along with its response structure. This confirms that the API is ready to be used for binding data from the form.

Title- Add Dialog Component to Page
Timestamp- 01:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fjd2FHrPEdxvc8gUhXfbDPG_doc.png?alt=media&token=0ce9f153-a330-43e2-93df-73874c5a3191
Description- Go back to the Tickets page and drag a Dialog widget onto the canvas. This dialog will hold the ticket creation form.

Title- Place the Dialog on the Canvas
Timestamp- 02:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FuUJLtYouPgqjkrvDUY79EJ_doc.png?alt=media&token=219e86ce-d1ff-4c38-acaf-5896fb596bec
Description- After dragging it onto the page, the Dialog appears on the canvas like this.

Title- Remove Default Components from Dialog
Timestamp- 02:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F9F5Z59NhioAWdKXx2QatML_doc.png?alt=media&token=b5d3acab-d581-479d-8a9e-eda65ce58cfa
Description- Select and delete all the labels in the container.

Title- Set Dialog Title
Timestamp- 02:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FobGsNWKd2JiQGzxowuz8jf_doc.png?alt=media&token=ba3e6fb6-02b6-4f51-a2bc-c66862a1102e
Description- In the dialog properties, update the title to Create Ticket.

Title- Select the Dialog Close Button
Timestamp- 02:13
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F6n1ZfEcA5NTKEdYuRHXHEA_doc.png?alt=media&token=4dd20549-b6da-43f9-8d48-1e85eac96440
Description- Also select the close button.

Title- Remove the Close Button
Timestamp- 02:15
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FbqLpkCLSZAz5rnWiEMuayD_doc.png?alt=media&token=b6162d3e-8dbe-47f2-887a-24224b4d8ead
Description- Press delete key to delete the button.

Title- Open Variables Panel
Timestamp- 02:18
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fojq4VxYhv7W84B6zBseiK8_doc.png?alt=media&token=98cfdb47-b522-4b8c-b565-affc9e18cbbe
Description- Now, let's create the required variables and keep them ready. These variables will help us bind the form fields to the dataset. When the user submits the form, the posted data will automatically be added to the tickets list. To get started, click on Variables.

Title- Start Creating Service Variables
Timestamp- 02:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fh98cYGqmjkhxVC7NfuqZQQ_doc.png?alt=media&token=db50061e-3fc2-4ba3-8165-0cfd85a4e7f0
Description- We will be creating two service variables. These will help us submitting new ticket requests. Click on New Variable to continue.

Title- Configure Variable for POST API
Timestamp- 02:43
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FrQNcjaEMq3bbRtgaEe2U8C_doc.png?alt=media&token=3768db8c-0b4b-4140-9f34-39a625f46d17
Description- We will set the first variable to the POST REST API imported earlier.

Title- Configure Variable for GET API
Timestamp- 02:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F5m712uUJSbvUKYzwhR3dk6_doc.png?alt=media&token=7c76b666-e4b2-498e-b4de-409927e7dd09
Description- Next, we will set the second variable to the highlighted service that we created in the previous video.

Title- Select Web Service as Variable Type
Timestamp- 02:54
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FaT8uKKh9jkwdBrtECk7sv8_doc.png?alt=media&token=269663f8-9942-4ad0-a377-df15124ffce8
Description- Start by selecting Web Service, which allows us to connect to the REST API.

Title- Complete Variable Configuration
Timestamp- 02:59
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FsHfiw9iaVFPFZG1N1HmWGe_doc.png?alt=media&token=03c59e89-041a-44ca-b688-5d98d8ac4d9a
Description- Select the service, enter the name as shown, and click Done.

Title- Save and Review Variable Setting
Timestamp- 03:03
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F6BRW6Fp3zJcj2VEU2v1oKj_doc.png?alt=media&token=b4005b30-67ab-4eed-9dc6-7b7633447ce3
Description- You can now see the newly created variable listed here. Click Save & Close to store the configuration and exit the dialog. Also, ensure that both behavior options—Update Data on Input Change and Request Data on Page Load—remain unchecked. Keep both options unchecked because this variable is intended to run only when triggered manually, such as during form submission. Enabling Update Data on Input Change would call the API every time a field changes, leading to unnecessary requests. Similarly, Request Data on Page Load would invoke the service as soon as the page opens, which isn't required for this setup and could impact performance.

Title- Create Second Service Variable
Timestamp- 03:46
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F3eXZ8FA668qRS3FksRFqvJ_doc.png?alt=media&token=096a455d-4636-43e4-aa56-926e2b83723f
Description- Let's create the second variable. Here, select service as GetReference.

Title- Configure Second Variable Details
Timestamp- 03:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FstxhFRrkiBPB4prgPvc4ND_doc.png?alt=media&token=20bf43c8-2f34-49ae-84d2-01fc75fb6e10
Description- Enter name and click on done.

Title- Save and Close Variable Setup
Timestamp- 03:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F54E1eu8rxbS1BfHewvrvvz_doc.png?alt=media&token=e69d360a-bb5c-45d1-866a-8d95dc1351f3
Description- Click on save and close. The variables are ready to be used in the form.

Title- Return to the Page Dialog
Timestamp- 03:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FvTDwsW5BHyfoZbBN7nt3Hf_doc.png?alt=media&token=c5cfc902-9e90-47f9-a814-1ffcf4d38669
Description- Navigate back to the page dialog.

Title- Add Form Component to Dialog
Timestamp- 04:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fw2zyvKVKdpqAR5ZqB4FeDF_doc.png?alt=media&token=bbc3e2d4-5d34-44a8-ab02-134761329db2
Description- Drag and drop a Form component into the container within the dialog, as shown here.

Title- Open Configure Form Dialog
Timestamp- 04:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fo5LjsaR5FWqxptDxxsrqmH_doc.png?alt=media&token=7999dc26-34fc-4b25-9cd7-da8baf19a1d3
Description- This action will open the Configure Form dialog. Here, select the form submit variable.

Title- Set Form Layout Columns
Timestamp- 04:11
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FwqdWneTGVPgpn2LekURBGY_doc.png?alt=media&token=9251bc09-a997-4e94-941d-03877b81cd71
Description- Select column two to match the design.

Title- Configure Form Fields and Select Inputs
Timestamp- 04:14
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FpV9jpaoFjW3jfGW14ozt53_doc.png?alt=media&token=75e3e0c1-170b-4d2a-aec7-f3a06b9d9a6b
Description- Here, I've updated the titles for fields such as Category, Device Type, Priority, and Status. I've also set the View As option to Select for these fields to match the design. Click Done to continue.

Title- Review Generated Form Layout
Timestamp- 04:28
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FuirZKC4sK7zQvemiWd7XLv_doc.png?alt=media&token=50113722-9646-46e2-bebb-d896f4642316
Description- Great! The form is now ready. Next, let's update the labels on the form.

Title- Update Form Label Caption
Timestamp- 04:33
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fg9pzVtRcbsk4M3HBnLFMZh_doc.png?alt=media&token=083d6093-0ceb-4f10-bbea-ca766b976bec
Description- Select the Label component and update the caption as shown here.

Title- Open Form Advanced Settings
Timestamp- 04:37
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FkXFeoJitRZJ7FEQPrZW2xK_doc.png?alt=media&token=57c43616-679d-411b-a7e2-b8cae54a19da
Description- Next, let's adjust the alignment of the fields. We'll keep the Title at the top and move the Description field to the end of the form. To do this, go to Advanced Settings.

Title- Move Title Field to the Top
Timestamp- 04:49
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2Fp15kkmof459VNMZxFPNt5W_doc.png?alt=media&token=1b474d84-3806-436d-a8ac-b0224f0516e4
Description- Select title field and start pressing up arrow key.

Title- Position Title Field Correctly
Timestamp- 04:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F29R7a1PXPFkdr3cL3Q8SyC_doc.png?alt=media&token=99117fe4-6f06-471e-9390-4989ba00637b
Description- Till the field is positioned on the top of the list.

Title- Move Description Field to the Bottom
Timestamp- 04:56
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FmsYExhHBtDciAcboW9GJpC_doc.png?alt=media&token=eff95ac2-1e0f-4017-9119-b784cb385e9d
Description- Similarly select description field and press down arrow key.

Title- Save Field Arrangement Changes
Timestamp- 05:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F91PvjMJxPRd1ecDaNMAxXk_doc.png?alt=media&token=0950c0a7-5a4e-4893-9311-a0e99831e1b3
Description- To position it in the bottom. Click on save to save the change.

Title- Review Updated Field Order
Timestamp- 05:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F7Nh8nLxY5sKMwQJQqNzUTK_doc.png?alt=media&token=05591b53-a263-4bfc-be61-10cd92445f6f
Description- Great! Now you can notice the change.

Title- Start Binding Form Dropdown Fields
Timestamp- 05:09
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FttvZA4FYYrdazLM3CbCRHR_doc.png?alt=media&token=cc8feb2f-3046-42ea-a5e9-3f1144733d75
Description- Finally, bind the Category field to the category list so the dropdown displays the available options for users to select. Scroll down in the Properties panel to locate the Dataset value for this component, then click the Bind icon.

Title- Bind Category Dataset
Timestamp- 05:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F8qXPXQA7kMgg9foVTx5rH5_doc.png?alt=media&token=774da3eb-faf6-4699-9eed-cb6ba812ddd2
Description- This action will open the Bind dialog. Expand the Variables node, select the Category, and then click on Bind.

Title- Configure Data and Display Fields
Timestamp- 05:31
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FgeqzN7PB4F63ZLWK1TmEcY_doc.png?alt=media&token=317e2af5-cbf2-4dcc-833b-61c09263bb23
Description- Next select data field as ID and display field as name.

Title- Bind Device Type Dataset
Timestamp- 05:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F19q12yCmuH5Kr7h1mKu7TP_doc.png?alt=media&token=8bcc4005-a694-4c18-bf3e-6e59f1aecf7c
Description- Now select device type.

Title- Bind Remaining Dropdown Fields
Timestamp- 05:38
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F1tdUB1p893eJp6hpr1un4u_doc.png?alt=media&token=3f992bdd-c67b-481c-bf92-efafac97b2d4
Description- And do the binding as shown here. Similarly select next select field, bind it to device type dataset and set the data field and display field as ID and Name respectively. Repeat the same steps for the remaining two dropdowns Priority and Status. With that, we've finished all the configuration and bindings for the Form component.

Title- Configure Create Ticket Button Action
Timestamp- 06:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FpoaNAMZaWNJ6MXekndytGo_doc.png?alt=media&token=d3195246-6526-47fe-ba73-3ec907c4eb61
Description- Finally, go to the page and select the Create Ticket button. Open the Events tab, and for the On Click mouse event, set the action to Dialog → Open. Now, when a user clicks the Create Ticket button, the form we just built will open, and they can submit a new ticket from here. Let's see what we've built. Click on Preview.

Title- Preview the Application
Timestamp- 06:22
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FjrRaUoh4ZXzK1ujrbciU6k_doc.png?alt=media&token=b620ba09-102a-4c2b-b42f-7b6f9e8e3c79
Description- Click on create ticket button.

Title- Open the Create Ticket Form
Timestamp- 06:25
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FrRFdJAum4Urf6N3edNPYUb_doc.png?alt=media&token=dc7c4bdd-aca2-42f5-ba87-694a17678b52
Description- Great! Create ticket form appears.

Title- Enter Ticket Details
Timestamp- 06:28
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2FfjyTAE6JwiTSKqXHg5gbJx_doc.png?alt=media&token=83702372-26e7-438d-896f-932574d1a3ee
Description- Enter new IT ticket request and click on save.

Title- Verify Ticket Creation in List
Timestamp- 06:32
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F98UN1tgpQ8aFLnjaSDJR13%2F1gUzLNSLWymzvZEX9aRiy5_doc.png?alt=media&token=1ae858e7-872c-45ee-880a-2969528f5492
Description- The new ticket gets added in the list. To summarize, we configured the form component, bound all select fields to their respective datasets, and connected the Create Ticket button to open the dialog. Now you have a complete, working Ticket Creation flow that lets users submit new tickets directly from your page. Thanks for watching, and happy building with WaveMaker!
