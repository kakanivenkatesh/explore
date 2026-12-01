---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Getting Started - Mobile" }
Chapter:  { Name: "Building a CRUD Interface" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/3yysuiQ2Doru4xRnW8gg71 }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=8F9AA9D3DE }
---

Title- Building a CRUD Interface in WaveMaker
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FvVFPk5WPg6ufc1sTyw9Kri_cover.png?alt=media&token=e7b9ab97-a33f-4208-ae98-ef0ea2eec17a
Description- In this video, we'll continue building our CRUD interface in WaveMaker by focusing on data bindings. You'll learn how to connect UI components to data, bind lists and forms, and make the screen fully functional for CRUD operations.

Title- Open project
Timestamp- 00:14
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F92oKgKCp9pryubWzwUnvnT_doc.png?alt=media&token=059ee9b6-be69-443b-b4cd-5ba594b57896
Description- Let's get started by opening our project. From the projects list, select IT Management App to launch the application.

Title- Tickets page
Timestamp- 00:22
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FttBoL3dpneShsr5Siq9ZGp_doc.png?alt=media&token=2bb84f31-a718-44a9-b0ff-e3d75413fb08
Description- Next, from the Pages section, select Tickets to open the Tickets page.

Title- Observe tickets page layout
Timestamp- 00:27
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F6hjqf79Vtmzovbxa8Aspwf_doc.png?alt=media&token=9b6d0bc9-91a5-4fd5-82f4-6f3cef447e6d
Description- Now, let's take a quick look at the Tickets page layout. At the top, you can see the page title along with the Create Ticket button for adding new requests. Just below, the detailed view of the selected ticket appears at the top of the list, making it easy to review important information right away. Underneath, a list displays all available tickets, allowing you to quickly browse and select other items.

Title- Start building the page
Timestamp- 00:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FhPmoeK8qyVoRxraN4rtGjd_doc.png?alt=media&token=6ef3a7b2-d304-47ec-9a73-1ef3e0c695db
Description- Let's start by building the highlighted section at the top of the page. This section contains the Tickets page title and the Create Ticket button, which will be used to add new tickets.

Title- Begin by configuring the top navigation bar
Timestamp- 01:03
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FsZskKjCxDypoyzcZTQWTaH_doc.png?alt=media&token=3d5fba6c-09d0-4094-a911-3b92089f3c3c
Description- Let's begin by configuring the top navigation bar. Select the mobile navbar component, then set the Title to 'Tickets' to match the page. Next, turn off the 'Show Back Button' option, as per the design it does not require backward navigation. This helps keep the interface clean and user-friendly.

Title- Add container onto the canvas
Timestamp- 01:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FoTaUgepLN48c3Su7gBgHNJ_doc.png?alt=media&token=bf0324a5-1d2d-4c61-8582-1f5a194e577a
Description- Start by dragging and dropping a Container onto the canvas. Rename it to 'Main Container' for better organization. Then, in the Properties panel, set the Direction to vertical so that all upcoming components are arranged in a clean, top-to-bottom layout.

Title- Add another container inside the Main Container
Timestamp- 01:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FkCpum3ZsSMqFNJEJmERq5S_doc.png?alt=media&token=ba134433-0703-412d-a30c-60abc478397e
Description- Next, add another container inside the Main Container and rename it to 'Button Container' for better clarity. This container will be used to hold the button we'll add shortly, helping us keep the layout organized and structured.

Title- Drag and drop a Button
Timestamp- 01:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fth9UxsizQzZ1HqsTjdFPfi_doc.png?alt=media&token=d43ca774-b578-470f-8d74-91e856b30bc5
Description- Now, drag and drop a Button into the Button Container. After adding it, select the container and adjust the Alignment as shown to position the button correctly and match the intended design.

Title- Update its Caption
Timestamp- 02:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fi5sUWoqDJMBFxoj1PMwxeL_doc.png?alt=media&token=261590c6-c3e1-458d-bf1c-537dc6c82f37
Description- Next, select the button and update its Caption to 'Create Ticket.' This clearly communicates the button's purpose and aligns with the design.

Title- Enhance the button by adding an icon
Timestamp- 02:14
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fcitwx9fhj4Rsi3BWV5mYnQ_doc.png?alt=media&token=b242b307-978d-4d96-97ad-e6fe4e0f0fe7
Description- Next, enhance the button by adding an icon. In the Properties panel, navigate to the Graphics section and enter the Icon Class as shown. This adds a visual cue to the 'Create Ticket' button and helps it stand out while matching the design.

Title- Add varient
Timestamp- 02:29
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FvYaPizZR66TiMotU8LdGd6_doc.png?alt=media&token=8757d07e-4494-4025-9b3a-3e9522b0d36f
Description- Now, with the button selected, go to the Style tab in the Properties panel. Under the Variant option, choose filled-primary. This applies the primary styling to the button, making it more prominent and aligned with the application design.

Title- Build the highlighted part of the page
Timestamp- 02:44
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fg9zzMLF2eZVHoCt3Ropq9Z_doc.png?alt=media&token=e42bbacd-62a4-489f-93c7-d8961abb8150
Description- Next we will build the highlighted part of the page. First, we'll add a Container to structure this section of the layout. Inside this container, we'll later place the required Label components. For now, we'll just position the container. After adding the List widget below it, we'll return to this container and continue building it further.

Title- Add a container that will hold all the ticket details
Timestamp- 03:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FmVvt1rWsUBaR7eqhfY8qMu_doc.png?alt=media&token=33e02a99-b7f1-43b7-9d58-095ee329100c
Description- Now, let's add a container that will hold all the ticket details. This container will act as the section where we display the complete information related to a selected ticket from the list. Lets name this container as Details Container.

Title- Add another container
Timestamp- 03:19
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FhP2AKtry9hRL9cGtDjYbSw_doc.png?alt=media&token=89ab3fba-1d06-4b6b-bb09-39b35cccba06
Description- Now, let's add another container. This one will hold the list component that displays all the tickets. It will serve as the main section for presenting the ticket list clearly and in an organized layout. Lets label this container as List Container.

Title- Create variable
Timestamp- 03:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FrG4k5zA68F7yb4Shrn6hgV_doc.png?alt=media&token=1ed49751-74ed-4645-9748-b2d47e0565e0
Description- Before we drag and drop the List component into the container, we first need to create a variable to hold the ticket data. To do this, click on the Variables section and create a new variable. This variable will be used to store and display the list of tickets.

Title- New variable
Timestamp- 03:51
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fe7qrJrzdNfHMLBiAbVf2CS_doc.png?alt=media&token=1f006267-6eb0-4f1d-bbc4-0323dfbd6450
Description- Now, click on New Variable.

Title- Select target action
Timestamp- 03:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F9Wpzr1y3j3YCtCcKxPCD3q_doc.png?alt=media&token=53f9e183-475a-4069-b47c-8d91ac129b3a
Description- Select Imported API as target action for variable.

Title- Select service
Timestamp- 03:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FibBePiY16kx6VKpmeauVWs_doc.png?alt=media&token=177addd2-e701-40ac-a147-0dfedb4dd448
Description- Select service and enter details as provided here. This variable is responsible for fetching ticket records from the backend. Click on done.

Title- Request data on page load
Timestamp- 04:07
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Furq2LGKqHakmMkXT98NjJt_doc.png?alt=media&token=6f15c06b-95d6-4d1a-9480-e168092bb3a2
Description- I've enabled 'Request data on page load', so the tickets are automatically retrieved as soon as the page opens. Click on Save and close.

Title- Search for the List component
Timestamp- 04:17
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FnsN6q42EUzGQa3d4FKUyxs_doc.png?alt=media&token=e826bf13-d0c0-46ef-a903-137c0cad4ff4
Description- Next, I'll search for the List component from the Components panel.

Title- Name the container
Timestamp- 04:21
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FeYMU2W1bRSfDDmMKQWmaxh_doc.png?alt=media&token=6bc62545-686b-4a73-8fc2-eadb04de1ed4
Description- After dropping the List into the container named as List container.

Title- Configure list
Timestamp- 04:25
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FhCBzTNvTTKn5wa9Pu6nUN1_doc.png?alt=media&token=04ae5062-6b8b-4e91-bee3-a85b25bce74a
Description- WaveMaker opens the Configure List dialog. Here, I'll choose Variable as the data source. Then, I'll select the getTickets variable that we created earlier. In the data nodes, by default the dataset node is selected, that is the tickets list, that's the collection we want to display. Mark the green check that appears, it means the List is now correctly bound to our ticket data. I'll click Next to move on to the template and field binding steps.

Title- Select a template
Timestamp- 04:55
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FgDn11oWC7KzkScwBPRnkiy_doc.png?alt=media&token=35873630-5f51-4cb7-97b5-08683d6e6cd8
Description- Select template as text.

Title- Map the fields
Timestamp- 04:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fen3bRvBuriY5A5tuetFMjg_doc.png?alt=media&token=7d0d9e35-26a7-4603-840b-202a6e0b08e7
Description- Now, it's time to map the fields from the variable to the properties of the elements in the selected template. In the Bind Fields step, select the Title component. From the list of available fields, choose the title field from the variable. This ensures that each list item displays the correct ticket title dynamically. Once the field is mapped correctly, click on Done to complete the configuration.

Title- List appears on the canvas
Timestamp- 05:24
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FmbpsSxRBiCfsr3sYxN5gQY_doc.png?alt=media&token=22d3e3d1-0d33-4665-992f-ab464c1af795
Description- This is how the list appears on the canvas.

Title- Add another component
Timestamp- 05:27
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F6LKiELA7JhD7uHgTy5g2PU_doc.png?alt=media&token=5c10fc83-7abc-4a4f-b065-de1bc58f0f3e
Description- Next drag and drop a label component, from the properties panel click on captions bind property.

Title- Go to bind dialog
Timestamp- 05:33
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F2d4kfyUt947u2VN8fxzaxk_doc.png?alt=media&token=b2032f49-c8d6-4dde-99bf-4f36e0519610
Description- In the Bind dialog, expand the Get All Tickets variable. From the available fields, select description, and then click on Bind. This will connect the label to the description field so that each ticket's description is displayed dynamically in the list. Click on Bind.

Title- Apply padding
Timestamp- 05:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F6SpiuahFhvfdzB95ZAaN6u_doc.png?alt=media&token=0bb2b52d-94d0-4794-9961-ea68b7e788e7
Description- Select the List Container. In the Properties panel, apply padding as shown. This will add proper spacing inside the container and improve the overall layout and visual alignment of the list items.

Title- Style the component
Timestamp- 06:03
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FiL6YUSosYYNtLe1Rvrsok1_doc.png?alt=media&token=53219b9b-4e0f-49bb-9cc6-b6bae25bf109
Description- Select the first label component that displays the ticket title. Go to the Style tab and choose the appropriate variant. Then, in the Class Name field, set the heading style to H six. This will format the ticket title as a heading and make it stand out clearly in the list. Lets preview to see what we have built.

Title- Preview
Timestamp- 06:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F7F6ZnmCgi7x6PoJxgUJkZk_doc.png?alt=media&token=c4b72f17-b330-4896-b90d-54f9a8a92981
Description- This is how the list component appears on the page. Great! This is exactly what we were expecting.

Title- Build the Details section
Timestamp- 06:29
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FoLRzoasChj3QtLvb6UMyV8_doc.png?alt=media&token=97b34d04-3508-4477-9000-edb027d4438c
Description- Now that the list is ready, let's move on to building the Details section. This section will display the information of the ticket selected from the list. When a user taps on a ticket, its complete details will appear in the details view, allowing them to review the issue description, status, category, and other relevant information in one place.

Title- Display the selected ticket information
Timestamp- 06:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F5zb54NpdTVJt7bjCUmkexW_doc.png?alt=media&token=0a3aec53-d659-4158-bced-890c21923a19
Description- To display the selected ticket information, first select the page. In the Properties panel, scroll down to the Page Params section and add a new parameter named 'ticketId'. Set its type to Integer. This parameter will help us identify which ticket is selected from the list. Next, we'll create a variable that will use this ticketId inside the Details container to fetch and display the selected ticket's data.

Title- Navigate to the top menu
Timestamp- 07:16
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FoJECp3qj8ePLaPRMpWebSa_doc.png?alt=media&token=2f1fd7ea-2715-4b0b-8266-fada0fc0f025
Description- Next, navigate to the top menu and click on the Variables tab. Here, we'll create a new variable named 'svGetTicketsByID'. This service variable will be responsible for fetching the details of the selected ticket based on the ticketId parameter we just created.

Title- New Variable
Timestamp- 07:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FvXzQPVMp3LyAZD5hnUkxaB_doc.png?alt=media&token=8d71b2c7-f62f-4281-a9ca-b89b5377a288
Description- Click on new variable.

Title- Choose target action for Variable
Timestamp- 07:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F7vK2MYB4cbNaaRULrs29U5_doc.png?alt=media&token=03b00f3e-3d19-4b46-9631-8336cd4d04fb
Description- Click on New Variable. In the 'Choose target action for Variable' dialog, select Imported APIs under the APIs section. Since our ticket details are being fetched from an imported API, this option allows us to connect the service variable directly to the required backend endpoint. Once selected, click Done to proceed.

Title- Select the appropriate Service
Timestamp- 07:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F2yer6JgGM1VduSGC1nbTSA_doc.png?alt=media&token=665b14d2-ff11-4477-ab97-39a39bbaf978
Description- In the New Variable dialog, first select the appropriate Service from the dropdown. Then choose the required Method that will fetch ticket details by ID. Next, enter the Name as 'svGetTicketsByID' and make sure the Owner is set to Page. Once all the details are configured correctly, click on Done to create the service variable.

Title- Save the changes
Timestamp- 08:20
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fi6556xRNRg4PvXZJJp97AM_doc.png?alt=media&token=42cf4120-e92e-43b2-bda7-a2487c64ead5
Description- Click on save and close.

Title- Open the svGetTicketsByID variable
Timestamp- 08:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FwrX8GkPKeX6s8fkXWoK3X9_doc.png?alt=media&token=b6e4c9e0-1830-48ff-87fb-7b03679dfc58
Description- Great, the service variable has been created successfully. Now, open the svGetTicketsByID variable and navigate to the Data tab. Under Input Fields, you'll see the id parameter. Click on the bind icon next to the id field. This will allow us to pass the selected ticket ID dynamically from the page parameters.

Title- Page Params
Timestamp- 08:44
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fswzt3KgTz56i7scYtkdiJe_doc.png?alt=media&token=144c9a6a-b7fe-48cc-9e38-79e1dd3aab76
Description- In the Bind dialog, switch to the Page Params tab. Here, you'll see the ticketId parameter that we created earlier. Select ticketId and click on Bind. This connects the service variable's id input field to the page parameter, ensuring that the correct ticket details are fetched based on the selected ticket.

Title- Switch to the Use Expression tab
Timestamp- 09:06
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fa466LZD3gcsxkvKjwQNwsN_doc.png?alt=media&token=8138d218-6727-4616-a598-eaafacb56097
Description- Now, switch to the Use Expression tab. Here, we'll enter a conditional expression to handle both scenarios — when a ticket is selected and when it's not. Type the expression as shown on the screen. This logic checks whether the pageParams.ticketId is null. If it's not available, it falls back to the selected item's ID from the list. Otherwise, it uses the ticketId from the page parameters. This ensures that the correct ticket ID is always passed to the service variable dynamically.

Title- Use expression
Timestamp- 09:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fot2eoJuqfxnw2QavFBLKxg_doc.png?alt=media&token=93ea53d6-a7c2-4aa9-92c5-5721a6ea8dde
Description- Click on bind and done.

Title- Input fields
Timestamp- 09:41
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fah9WGmgSjnU8gNCU3B6in1_doc.png?alt=media&token=66a534f3-1d45-4895-8698-2de330c49161
Description- You can see that the binding has now been successfully applied to the Input Field for the ID parameter. This means the service variable will dynamically receive the correct ticket ID based on either the selected list item or the page parameter. Once the binding is confirmed, click on Save & Close to apply the changes. With this, our service variable configuration is complete.

Title- Design the Details Container
Timestamp- 10:06
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FvcbSXiS8S6fSBMcqeBfaax_doc.png?alt=media&token=26d070c0-fb98-40f1-9445-18eefb320b20
Description- We've successfully configured our Get Tickets By ID service variable. Now, it's time to design the Details Container, where the selected ticket information will be displayed. Whenever a user selects an item from the list, the corresponding ticket details should automatically appear in this section. Let's begin designing the details container by adding the required UI components inside it.

Title- Set up the layout for the highlighted details section
Timestamp- 10:31
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fv6MSvWckB3uudgiCVcJLvx_doc.png?alt=media&token=4bf66b27-009e-4fce-b21a-97066f6b6719
Description- Now, let's set up the layout for the highlighted details section at the top of the page. At this stage, we'll focus only on structuring the layout using containers. We're not adding data binding yet — just building the visual structure. As you can see, this section consists of two containers arranged horizontally. The left container will hold the image along with the three labels displayed below it. The right container will contain only the text-based information, such as the title and description. To begin, let's first position these two containers properly to create the basic structure of our details section.

Title- Add another Container
Timestamp- 11:10
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F7VwC2HEHvvgmnnNnuYsaDj_doc.png?alt=media&token=6faec312-4067-4720-8376-a6c1d7d73ab0
Description- Now, drag and drop another Container inside the DetailsContainer to further organize the layout. This container will act as one of the inner sections of our details area. For now, simply place it inside the parent container — we'll adjust alignment and positioning in the next step.

Title- Add another container inside the DetailsContainer
Timestamp- 11:27
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fc6kCLco9hdH8yXjiCTMi7P_doc.png?alt=media&token=27ab0f15-3c12-4147-82fc-ae2e5d02bc1f
Description- Similarly, drag and drop another Container inside the DetailsContainer. With this, the DetailsContainer will now have two child containers. These two containers will represent the left and right sections of our details layout. In the next step, we'll organize and label them properly to define their roles.

Title- Rename these two child containers
Timestamp- 11:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F9U9rZ6PveKn7L1gr6omUTa_doc.png?alt=media&token=ce28efdf-f51a-4d0a-a695-d70389ca812b
Description- To better organize our layout, let's rename these two child containers. Select the first container and rename it to LeftContainer. Then select the second one and rename it to RightContainer. This makes the structure clearer and helps us easily identify which section will hold the image content and which will contain the text information.

Title- Add picture component
Timestamp- 12:09
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FrbGFuomksAgdJ8rvuJSnpx_doc.png?alt=media&token=ef7785b3-e695-42dc-954f-349bddf34d46
Description- Now, drag and drop a Picture component into the container labeled as the image container — which is our LeftContainer. For now, simply place the Picture component inside the container. We'll adjust its size and properties in the next step.

Title- Set the Resize Mode
Timestamp- 12:25
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F9QR2zhtftaytTTYaN8v5s5_doc.png?alt=media&token=57e38495-3c88-40d4-931a-178de790f72a
Description- Now, select the Picture component. From the Properties panel, set the Resize Mode to Contain so the image fits properly within its boundaries without being cropped. Next, set both the width and height to 70 pixels. This ensures the image maintains a consistent size and aligns properly within the left section of our details layout.

Title- Select the ImageContainer
Timestamp- 12:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F8TUHtTzMZifjUsEK6W2uEf_doc.png?alt=media&token=ae1d9106-e512-4a3d-91a1-9c98bee992e1
Description- Next, select the ImageContainer. From the Layout settings, change the direction to Vertical so the image and the labels stack one below the other. Set the width to Fill to allow it to take the available space, and keep the gap set to Auto for consistent spacing between elements. Finally, adjust the padding as needed to match the design layout. With this, the structure of the left section is properly aligned and ready for the label components.

Title- Drag and drop another Container
Timestamp- 13:18
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FbE4u8UsgMrJ7e5hLLEPR5j_doc.png?alt=media&token=2b188fb2-4b41-4658-8bda-026f54900a69
Description- Next, drag and drop another Container inside the ImageContainer. This container will hold the text information that appears below the image. Now, add three Label components inside this new container, as shown. These labels will display the ticket details such as status, category, or priority. With this step, the layout for the left section is complete — we now have one image at the top and three labels neatly arranged below it.

Title- Work on the RightContainer
Timestamp- 13:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fs7wqRJ8CcamnfzH3g5RvYk_doc.png?alt=media&token=507121cf-2d23-452d-8103-c98ec11f3b84
Description- Next, let's work on the RightContainer, which will contain only text information. Select the RightContainer from the page structure panel. This container will hold the ticket details such as title and description. At this stage, we are just selecting and preparing the container. We will configure its layout and add components in the next steps.

Title- Align the components properly
Timestamp- 14:10
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FsNaRBRobANLJQsJHfQDfVK_doc.png?alt=media&token=5099ace4-0d72-4920-939d-fdc8aa67beea
Description- To align the components properly, select the container and change the direction to Vertical. Also provide gap and padding to match the design.

Title- Add ticket title
Timestamp- 14:20
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fmv548p9inpFxR42u4hSY2d_doc.png?alt=media&token=5f31c923-f519-415a-972f-0a6cd4bd3937
Description- Now, drag and drop a Label component into the RightContainer. This label will be used to display the main text information, such as the ticket title. After adding the first label, copy it.

Title- Create multiple text fields
Timestamp- 14:33
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FaUFs7upB6RvLJvoVLBPofS_doc.png?alt=media&token=69122bc2-2259-4904-9aee-dd18f8dae38f
Description- And paste it five times inside the RightContainer. This will create multiple text fields that we will use for displaying different ticket details. Make sure all labels remain properly aligned within the container before moving to the next step.

Title- Match the design
Timestamp- 14:49
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fwgxk53H7mkej4S6Z7iWCeW_doc.png?alt=media&token=7a2c7358-b890-4f4c-94ac-30d7676f7fb5
Description- To match the design, select the third label inside the RightContainer. Now press Shift plus Tab together to move up one level in the hierarchy. This will allow us to generate an auto layout for the grouped labels from the right navigation panel. This step ensures we're applying the layout to the correct parent container.

Title- Add Auto Layout
Timestamp- 15:10
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fvt3iZMuhMucdEGawMqNYwy_doc.png?alt=media&token=9845b099-c798-4362-b166-7c968a84aaf2
Description- Now, from the right navigation panel, click on Add Auto Layout. This will automatically arrange the selected labels into a structured layout, making them easier to align and manage.

Title- Consistent spacing and proper alignment
Timestamp- 15:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FwDBys4M241LWhgpwhYBVHd_doc.png?alt=media&token=c8ed8036-8a45-4e5e-886e-1e696c1bb6da
Description- Applying auto layout ensures consistent spacing and proper alignment according to the design.

Title- Select the auto layout container
Timestamp- 15:29
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FkjwtfkzvxAjDN7vEswh9eF_doc.png?alt=media&token=eef6fd86-4ce9-4906-a012-a90756979431
Description- Now select the auto layout container. Set the Width to Fill so it stretches across the available space inside the RightContainer. Keep the Gap set to Auto to maintain consistent spacing between the labels. This ensures the text elements are properly distributed and aligned according to the design.

Title- Select the last container inside the RightContainer
Timestamp- 15:51
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FmUoqheg6vzkTvso115PQ93_doc.png?alt=media&token=6f747d97-472a-4e2b-adf5-0ecba9b3485f
Description- Now select the last container inside the RightContainer. Apply the same layout settings as before. Set the Width to Fill so it stretches across the available space. Keep the Gap set to Auto to maintain consistent spacing between the labels. This ensures both containers follow the same alignment and spacing rules for a clean and balanced layout.

Title- Layout is ready
Timestamp- 16:15
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FbvH29QSfPMqk88a8bvA5a8_doc.png?alt=media&token=38cab619-bfd7-4d87-bc86-f13b228640f6
Description- Now that the layout is ready, let's move on to data binding. Select the first label, then click on the bind icon next to the Caption property. This is where we connect the label to the data source so it can display dynamic values instead of static text.

Title- Expand the getTickets By ID variable
Timestamp- 16:32
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FcBEw6sDNMJuVxDgUDrJkjJ_doc.png?alt=media&token=6409fffe-39c2-4758-997b-c1bcd863b486
Description- In the Bind dialog, expand the getTickets By ID variable. Then expand the data node to view the available fields.

Title- Bind fields
Timestamp- 16:40
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FtdEAhaW8hCzm6STBD2mzJD_doc.png?alt=media&token=c50dea7b-3f26-4c3a-9761-6a9582fc5635
Description- From the list, select the title field and click Bind. We are choosing getTickets By ID because this API call retrieves the details of a single ticket based on its unique ID. Since this page is designed to display the details of a specific ticket, we need to bind the label to the data returned by this request. This ensures the title is dynamically loaded instead of using static text.

Title- Switch to the Style tab
Timestamp- 17:06
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Fs1YrxPpMJ5nbz5DRAv2oPR_doc.png?alt=media&token=e9f2ae9d-0a26-4500-af4e-4db616aa6b93
Description- Now switch to the Style tab. Set the Variant to Primary. Then go to Additional section and add the class name H. This adjusts the typography to match the design specifications, ensuring the title has the correct size and visual emphasis.

Title- Select the second label
Timestamp- 17:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F5T851MuF2hYDWsCvueMyTP_doc.png?alt=media&token=ea2f2424-af7f-43a7-8b2e-327fbe8d9a78
Description- Now select the second label. Click on the bind icon next to the Caption property. From the same getTickets By ID variable, choose the description field and click Bind. Since both the title and description come from the same ticket details response, we use the same variable. This ensures the description is dynamically loaded based on the selected ticket.

Title- Configure the third label on the page
Timestamp- 17:46
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F9EeWwPospbgtbSJRMfh1D1_doc.png?alt=media&token=86f09cc1-9895-4eef-98f7-4365a412be58
Description- Now, select the highlighted label in the right container. Once selected, navigate to the Properties panel and locate the Caption property. In the Caption field, enter "Assigned To:". This caption acts as a static label that clearly indicates what the dynamic value represents. It improves readability and ensures users understand that the value displayed next to it refers to the person assigned to the ticket. After adding the caption, you'll see it reflected immediately in the canvas.

Title- Text matches the design
Timestamp- 18:17
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F4c8fzszy2o4W674fD4Duwo_doc.png?alt=media&token=52bbf2a6-ac9e-4cc0-9313-da3202e1e573
Description- Make sure the text matches the design specifications before moving to the next step.

Title- Select another label on the page
Timestamp- 18:22
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2Ffb94swVVtpqMARyysz66cA_doc.png?alt=media&token=5b91c71d-0e5f-4e7a-a5ad-90ade5620813
Description- Now, select the next label, which is the value label next to Assigned To. Go to the Caption property and click on the bind icon. From the same getTickets By ID variable, expand the data object and select the appropriate field that represents the assigned user — for example, the user's full name. Click Bind. Since we are using the same service variable, the data will automatically update whenever a different ticket is selected.

Title- First ticket is selected by default
Timestamp- 18:51
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2F4pfQpjCgbxoRLcaB2niCmK_doc.png?alt=media&token=85904fbe-bcc7-4ec5-83cb-721f9b43fecc
Description- Next, select the List component. In the Properties panel, go to the Order By section and select id. This ensures that the tickets are displayed in a consistent and predictable order. Then scroll down to the Behavior section. Toggle on the Select First Item property. Enabling this option automatically selects the first record when the page loads. This helps display the ticket details immediately, without requiring the user to manually select an item. Once done, verify the preview to ensure the first ticket is selected by default.

Title- Sort property
Timestamp- 19:27
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FiRcUekZrDc4HCe7g6QJN7g_doc.png?alt=media&token=67c16043-bd79-4e13-9de7-a6b561d2db03
Description- Now, open the getAllTickets service variable. Under the Data tab, locate the sort property. Set the sort value to id desc. This ensures that the tickets are fetched in descending order based on their ID, so the most recently created tickets appear at the top of the list. Once updated, click on Save & Close.

Title- UI matches the design
Timestamp- 19:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F3yysuiQ2Doru4xRnW8gg71%2FtFKC2KyWJmG3g1PeLvLWPe_doc.png?alt=media&token=7e03e16f-ae0f-4803-8c14-41a7b30c390e
Description- Great! The UI now matches the design perfectly, and all dynamic data is displayed correctly through the bindings. As you can see, the tickets are displayed in descending order, with the most recently created ticket appearing at the top. Also, notice that the first ticket is automatically selected, and its details are displayed on the right side. This confirms that the sorting and Select First Item configurations are working correctly. Now, select any item in the list, and it will display the details of the selected item. With this step we conclude the video. In this video, we learned how to bind UI components to data in WaveMaker. We connected lists and labels to data sources, enabled selection behavior. This brings our interface to life and makes it fully data-driven. In the next part of the video we will see how to add a form and will then learn the further CRUD workflow.
