---
Category: { Name: "Web App Developer" }
Module:  { Name: "Getting Started - Web" }
Chapter:  { Name: "Building a CRUD Interface" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/qPv6Eh3U9tEqTJ2c5kKmxg }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=6F98488524 }
---

Title- Build CRUD Interface
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FuuG5SfPk9Sakf1EwEC3jtr_cover.png?alt=media&token=657b9add-a07b-4ee5-961c-59f5937acdab
Description- In this video, we'll continue building our CRUD interface in WaveMaker by focusing on data bindings. You'll learn how to connect UI components to data, bind lists and forms, and make the screen fully functional for CRUD operations.

Title- Open the Tickets Page
Timestamp- 00:14
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F8YryAosNoWGc6PfDvHmdnZ_doc.png?alt=media&token=3fa7c788-ec07-407d-b460-462e1604f5a8
Description- Let's get started by opening our project. From the projects list, select IT Management to launch the application.

Title- Open tickets page
Timestamp- 00:22
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FsMcxEN94V6PDWVBfMF3gHw_doc.png?alt=media&token=9ea7981b-757e-42c3-bd31-b05b9ba08574
Description- Next, from the Pages section, select Tickets to open the Tickets page.

Title- Review the Tickets Page Layout
Timestamp- 00:27
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FkfUMntrtuvqFVhRNiCYYNo_doc.png?alt=media&token=2341d165-d6de-45d2-b196-a8a6c9abc6bf
Description- Now, let's take a quick look at the Tickets page layout. At the top, we have the page title and a Create Ticket button. On the left side, a list displays all the available tickets. If you select any item in the list, on the right side, you can see the detailed view of the selected ticket.

Title- Identify the Header Section
Timestamp- 00:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FcyhvT1gfYFfwGcCGi3xGEH_doc.png?alt=media&token=6ae529af-eb96-42ee-98b9-2d352c394a37
Description- Let's start by building the highlighted section at the top of the page. This section contains the Tickets page title and the Create Ticket button, which will be used to add new tickets.

Title- Add Header Container
Timestamp- 00:59
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Feh4qYZ7cnrq7PrgnbChFuW_doc.png?alt=media&token=6c213836-9d74-46ca-a04b-65aa04893b1f
Description- Now, from the Components panel, drag and drop a Container onto the page. We'll use this container to structure the header section of the Tickets page.

Title- Add Title Label and Create Button
Timestamp- 01:09
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FqFqpBhdawfD4omaVw5MGxo_doc.png?alt=media&token=f7590d4d-e8a9-4c17-9195-78e591334e15
Description- Now, inside the container, we'll add the required components. From the Components panel, drag and drop a Label component into the container. This label will be used to display the Tickets page title. Next, drag and drop a Button component into the same container. This button will be used to create a new ticket. Placing both the label and button inside the container helps us align them properly and manage the layout of the page header. Once added, we can later adjust their styling and positioning as needed.

Title- Open Style Settings for Header Container
Timestamp- 01:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FwFZTLGsyBjVgiGRBVuo4Nu_doc.png?alt=media&token=24e556fa-5bbf-4d05-b365-40bba8069d69
Description- Now, select the container that holds the label and button. From the Properties panel on the right, switch to the Style tab.

Title- Configure Header Layout Spacing
Timestamp- 01:55
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FpTgerbYeFUKcV71cR6gWQv_doc.png?alt=media&token=b003574a-8c93-4a94-acee-8093223b1cb7
Description- With the container selected and the Style tab open, locate the Gap property. Set the Gap value to Auto. This automatically adjusts the spacing between the label and the button based on the available space inside the container. As a result, the label stays aligned to the left, and the button moves to the right, creating a clean and well-structured header layout. You can now clearly see the difference in the placement of the components.

Title- Set Page Title Caption
Timestamp- 02:25
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FnRsDPSfdtwrqWmL18oKyc4_doc.png?alt=media&token=45b3c661-142b-417a-8640-28f898fcc51a
Description- Next, select the Label component inside the container. From the Properties panel on the right, locate the Caption field. Update the caption value to Tickets. This label now acts as the page title, clearly indicating that this is the Tickets page.

Title- Apply Heading Style to Title
Timestamp- 02:43
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FeAmkiV6mjTvNcpca7JnjhN_doc.png?alt=media&token=02a39907-959d-4694-94c9-5489f934b07b
Description- With the Label component selected, switch to the Style tab in the Properties panel. Locate the Variant option. Set the variant to Heading One. This updates the label's appearance, making it stand out as the main heading of the page.

Title- Configure Create Ticket Button
Timestamp- 02:59
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fkm9C34LYuazRfQv1wnvTXB_doc.png?alt=media&token=007865e2-2ac3-4854-9da4-9205b62afbf7
Description- Now, select the Button component inside the container. From the Properties panel on the right, locate the Caption field. Update the caption value to Create Ticket. This button will be used to trigger the creation of a new ticket from the Tickets page. With both the page title and action button configured, the header section is now complete and ready for further functionality.

Title- Identify Ticket List Section
Timestamp- 03:24
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FxwFFJi69vWCrBdYcazC1QQ_doc.png?alt=media&token=d65158f2-65a9-40f1-aa2c-ea858bfd4058
Description- Next, let's build the highlighted section on the left side of the page. This section contains a List component that displays the ticket title and description. We'll use this list to show multiple tickets dynamically using the data we created earlier. In the next steps, we'll add the List widget and bind it to the ticket data so each ticket is displayed clearly and consistently.

Title- Add Container for Ticket List
Timestamp- 03:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FbCWHmttugZaV9Z8QGThyTH_doc.png?alt=media&token=eeeabbb9-7343-49c8-bd7b-36d8daf2df77
Description- To achieve this functionality, first drag and drop a Container component, as shown here. This container will act as the parent layout for the ticket list section. We'll use this container to organize the list items and control the layout and spacing on the left side of the page. Once the container is in place, we're ready to add the List component inside it.

Title- Select Tickets Data Variable
Timestamp- 04:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FpyHcbe1v9ejE9sS8uxUghu_doc.png?alt=media&token=b828def0-15d6-4b6b-ae01-21fa144c67a8
Description- Now that the container layout is ready, the next step is to connect real data to the list component. To do that, we need a variable that will supply the ticket data to our page. I've already created this variable in the previous video, so here I'll just select it instead of creating a new one. From the Variables panel, I'm choosing the getTickets API variable. This variable is responsible for fetching ticket records from the backend. I've also enabled 'Request data on page load', so the tickets are automatically retrieved as soon as the page opens.

Title- Add List Component
Timestamp- 04:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fbq9hH9AWhcwzeWnrs9ZnbY_doc.png?alt=media&token=5232f053-d644-4b31-8c08-75155503d4c9
Description- Next, I'll search for the List component from the Components panel.

Title- Configure List Data Source
Timestamp- 04:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F8ux2AFRo1hi2GEmXpq8tqZ_doc.png?alt=media&token=2a7b6fad-d703-4263-b15c-409b2ddad4c5
Description- After dropping the List into the container, WaveMaker opens the Configure List dialog. Here, I'll choose Variable as the data source. Then, I'll select the getTickets variable that we created earlier. In the data nodes, by default the dataset node is selected, that is the tickets list, that's the collection we want to display. Mark the green check that appears, it means the List is now correctly bound to our ticket data. I'll click Next to move on to the template and field binding steps.

Title- Select List Template
Timestamp- 05:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FrqexoMMWu7ULRLeQk2CsWJ_doc.png?alt=media&token=63b88d2b-42dd-41db-a237-9cc2cf98fe06
Description- select template as text.

Title- Enable List Pagination
Timestamp- 05:26
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FoU7dDUh4xDxZkQwKCVfXoY_doc.png?alt=media&token=d32b0a17-3bb4-44c8-8746-13ee81d03cf9
Description- Next, I'll configure how the list handles pagination. Here, I'll select Basic as the pagination type. This adds simple, user-friendly navigation controls so users can move through tickets page by page. Once that's set, I'll continue to the field binding step.

Title- Bind Title Field in List
Timestamp- 05:45
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FgwUoeSW9cyY2pq5pfwG4XE_doc.png?alt=media&token=f4c9eef3-89fd-42d2-8218-992f2853197e
Description- Now, it's time to map the fields from the variable to the properties of the elements in the selected template. In the Bind Fields step, select the Title component. From the list of available fields, choose the title field from the variable. This ensures that each list item displays the correct ticket title dynamically.

Title- Bind Description Field in List
Timestamp- 06:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F4TRf84mfqQWFPc6zFubBDS_doc.png?alt=media&token=0bb6daf8-e3bb-4234-9c09-d17fbe514e79
Description- Similarly, select the Body component and map it to the description field. Once the fields are mapped correctly, click on Done to complete the configuration.

Title- Verify List Layout on Canvas
Timestamp- 06:18
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fs13htqubnxgDYpyPtxYJpm_doc.png?alt=media&token=db9e2302-5dd4-48b9-8672-663148619fe0
Description- This is how the list appears on the canvas. Now, let's preview the application to see what we've built so far.

Title- Preview the Ticket List
Timestamp- 06:26
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fgjonq7T1Hiexpga1fLvzQc_doc.png?alt=media&token=7db70bd5-e58f-4245-8ce2-188fdbd5b384
Description- This is how the list component appears on the page after preview. Great! This is exactly what we were expecting.

Title- Plan the Ticket Details Section
Timestamp- 06:33
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FuTAjPBFJho3bEgJDGzPsPd_doc.png?alt=media&token=029be617-c944-4eb3-951b-41e29cec67af
Description- Next, we'll build the details section to display the selected ticket information.

Title- Add Container for Details Section
Timestamp- 06:38
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FdEuZkGzkTagdJcAsTazeVq_doc.png?alt=media&token=571b3a39-f6d9-4c89-b1ba-6d00e873597e
Description- Drag and drop a Container and position it on the right side of the List component, as shown here.

Title- Verify Page Layout Structure
Timestamp- 06:44
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F58n9UvsPwq2h4tL9Rm3ow7_doc.png?alt=media&token=eb013a73-1bf8-4e01-867b-39981baa63d5
Description- This is how the layout looks after placing the container on the right side of the list.

Title- Add Nested Container for Details Layout
Timestamp- 06:49
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FchnEgcAg1mphNfLC6eyRT2_doc.png?alt=media&token=243b3c32-0a93-4d75-a346-ae39824ab7d7
Description- Now, drag and drop another Container inside the existing container to further structure the layout. This is how the layout looks after placing the container inside the right-side section. On the left side, notice the Page Structure, also known as the Tree Structure. The Tree Structure shows a hierarchical view of all components on the page, exactly reflecting how containers are nested on the canvas. Here, you can see the newly added container listed inside the parent container, confirming that it has been placed correctly. This view is especially helpful when working with multiple nested containers, as it allows you to quickly select, verify, and manage components without relying only on the canvas. Using the Tree Structure helps maintain a clean layout, avoid incorrect nesting, and makes complex page designs easier to understand and manage. With the container structure in place, we can now proceed to add components inside this section to build the ticket details view.

Title- Review Details Section Structure
Timestamp- 07:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F1jdMx9HqzJdsKFfaGY6m88_doc.png?alt=media&token=00828415-57fa-45ea-9b76-99876b343685
Description- Now, let's set up the layout for the highlighted details section on the right side first. For now, we'll focus only on structuring the layout using containers. Once the structure is ready, we'll add components and bind data.

Title- Add Container for Details Layout
Timestamp- 08:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FnfPyyP5rVpzxThzHeKjx2r_doc.png?alt=media&token=f1e66253-acde-4040-9dc3-8f4e50dba0fe
Description- Drag and drop another Container to further organize the layout.

Title- Add Labels for Ticket Information
Timestamp- 08:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FnHAmXzTykq2hhyGZZcQyKj_doc.png?alt=media&token=ce3a0b68-cce8-4c69-92c9-75b7c2c27803
Description- Next, drag and drop two Label components into the container.

Title- Adjust Container Width Property
Timestamp- 08:16
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FnZ1hQwLFEnxDY2AV1Wu1V5_doc.png?alt=media&token=fbdad829-93cb-4306-94cf-a1930cbb2428
Description- Select the container, go to the Style tab, and set the Width to Hug so it adjusts to the content.

Title- Add Additional Label Component
Timestamp- 08:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FeXinH42QLkhK9uqwWuTmo9_doc.png?alt=media&token=a37dc415-9059-410f-ab23-de7c270f76c8
Description- Next, drag and drop another Label and position it next to the container that already holds two labels. You can always verify the placement of components using the Tree Structure on the left, as shown here.

Title- Configure Layout Gap for Labels
Timestamp- 08:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FqRFZkTPhiKNnA2ayrFYDiv_doc.png?alt=media&token=c6196276-7a77-4ab7-8748-d55a0a352765
Description- Finally, select the container and set the Gap property to Auto to ensure proper spacing between the labels.

Title- Add Label for Ticket Title
Timestamp- 08:42
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fj9bNjfHrofYkrm3SFwAmpc_doc.png?alt=media&token=bdaf908e-17db-45e4-9cc2-e9c31d4e271a
Description- Next, from the Components panel, drag and drop a Label widget into the container. We'll use this label to show the ticket title.

Title- Add Container for Ticket Details
Timestamp- 08:51
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F3FQT9BLSvRLCShwQ2arrh3_doc.png?alt=media&token=5808c4a7-6cea-4c81-92df-f35827d85365
Description- Now, place a Container just below the label. This will help us organize the ticket details.

Title- Add Label and Picture Components
Timestamp- 08:56
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F47i3daFMuGEBcLBsdEgB2z_doc.png?alt=media&token=db5fec6e-5dca-49fe-9549-314a63104f66
Description- Next, add a Label and a Picture component inside the container to display the ticket information.

Title- Configure Picture Component Height
Timestamp- 09:02
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FsFKd4DK3Er9T9vCfsqPK1Y_doc.png?alt=media&token=c594917a-1fde-4a27-abd0-e4cc42f72f6d
Description- Now, select the Picture component and update the height property to 150 pixels.

Title- Set Container Direction to Vertical
Timestamp- 09:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F2q3QHcr3K2YzC2TqWmtb5T_doc.png?alt=media&token=28a14e95-4f54-4370-a3a3-f7c3d9448661
Description- To align the components properly, select the container and change the direction to Vertical.

Title- Add Container with Labels for Additional Fields
Timestamp- 09:13
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F7E6ibGxN362H1bp43VXeWr_doc.png?alt=media&token=18ead6f5-194e-4183-a9e1-4ed66a17f09b
Description- Next, add one more Container and place two Label components inside it. Then, set the container direction as shown here.

Title- Copy Container Layout
Timestamp- 09:21
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FfhuM1Z96Ni1oNuozL5ywnd_doc.png?alt=media&token=a8052e23-3fd5-45c6-96da-bd0f9cc56b7d
Description- Next copy the container.

Title- Paste Container Layout
Timestamp- 09:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FaDqP8SVjkLFz9h7ZJ7nkG7_doc.png?alt=media&token=bea8080e-996a-424e-813d-29c2423c76dd
Description- and paste below it.

Title- Remove Unnecessary Labels
Timestamp- 09:25
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F1zL7zntCNzDFsemGwiUs5k_doc.png?alt=media&token=83b3015b-99e4-425a-b9f6-e1d375426792
Description- Delete the labels in the container.

Title- Review Target Layout Section
Timestamp- 09:28
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F3iyGXiPM1tdcELomxxuqxs_doc.png?alt=media&token=597e6cad-fc97-421d-9a2b-f065835c9825
Description- Next we will achieve the highlighted section in the design.

Title- Add Container for Additional Layout
Timestamp- 09:31
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F9B1JmjtZBze1i8dFNc6e9e_doc.png?alt=media&token=afb0c0cb-ce11-438b-9ccd-219180cef1db
Description- Drag and drop a container inside the container.

Title- Set Parent Container Direction
Timestamp- 09:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F9XiPqpoceSchWAiQwsQspF_doc.png?alt=media&token=c1356d3a-abee-4363-ad0d-7d87d82ed08c
Description- Select the parent container and set the direction as horizontal.

Title- Add Icon Component
Timestamp- 09:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F58UTJGST16FUpauqgux7CU_doc.png?alt=media&token=e1312871-f789-4773-83e1-153032128d87
Description- Drag and drop an icon into the container.

Title- Set up layout properties Add Labels and Duplicate Container
Timestamp- 09:42
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F9zny9j8JBFgViB3d76Z3RX_doc.png?alt=media&token=690f9bd0-6f8e-4e77-b6a6-2eb982832a10
Description- Next add two labels in the container, copy paste the container. The two containers will position side by side since we have selected the direction of the parent container as horizontal. Select the parent container and set the gap between two containers as 30 pixels.

Title- Adjust Icon Positioning
Timestamp- 09:59
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F3xivnjGSrXRSZCiCN18r8o_doc.png?alt=media&token=ae1d21b9-4f6e-4f09-bab1-a788413ecd98
Description- Next lets position the icon in the containers to match the design.

Title- Align Container Content
Timestamp- 10:03
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FsuMzkHMnV3uaRrXRn353tW_doc.png?alt=media&token=90579782-7ab2-4fe5-9868-8d3c4dafd133
Description- Select the appropriate container and set the alignment as center left.

Title- Verify Layout Alignment
Timestamp- 10:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FjFvJstvdidcrkdH7LqbJTe_doc.png?alt=media&token=9bbe36ca-0497-4068-87c8-7fed99435b8c
Description- Great! the layout appears as expected. Next copy the parent container and paste it.

Title- Duplicate Parent Container
Timestamp- 10:14
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F8ktBxHAXbcd6T4VgP4Wcyv_doc.png?alt=media&token=0a967d46-aced-4ec5-b595-53ef889a77c0
Description- This is how it will appear on the canvas.

Title- Add Padding to Container
Timestamp- 10:17
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F9mKdzbpsrY4pLyHLZWKSqY_doc.png?alt=media&token=7f631cdd-3d50-47c1-b3b3-55b70094e876
Description- Now let's style the container so the layout matches our design. Select the highlighted container and set the horizontal padding to 30 pixels. This adds proper spacing and improves the overall alignment of the content.

Title- Review Updated Layout
Timestamp- 10:30
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Ft1uffbh2rUmDhe5bAddwMa_doc.png?alt=media&token=8193d488-1cdf-43a1-a698-f8fe02abd60a
Description- With the padding applied, the layout now looks cleaner and more structured on the canvas.

Title- Apply Container Style Variant
Timestamp- 10:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FuLv8C2e6rdznG1G3xPHiGD_doc.png?alt=media&token=c5cfd043-69e6-42b2-a302-f60ed0017df8
Description- Next, let's apply a variant to the container to enhance its visual appearance. Select the container, open the Variant property, and choose the outlined style.

Title- Set up layout properties Add Additional Padding
Timestamp- 10:45
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F19HhEyTYGDADmZ6XjBLRDW_doc.png?alt=media&token=f4a191cd-7949-42a9-af99-125a6b0648af
Description- Next apply the padding as shown here.

Title- Apply Style to List Text
Timestamp- 10:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FwKeAKa4HL5nqyVuiCmZykP_doc.png?alt=media&token=3c1fb232-a197-42dd-ae8a-fd72a50912ff
Description- Select the list text from tree structure and set variant as outlined.

Title- Add Custom CSS Class
Timestamp- 10:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2F3G2g3AEV9iXDDoGAqqPKfB_doc.png?alt=media&token=01c106fe-2156-4d8c-b97b-0372b58fa633
Description- Next to match the design, select highlighted container and provide class name as app-container-default border-bottom.

Title- Open Style Tab for CSS
Timestamp- 11:01
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fban1fpqmEUp4e2K4vwxTbE_doc.png?alt=media&token=89869243-851d-4488-a53c-c8230e729e8a
Description- Go to style tab from the shown dropdown.

Title- Add Border Bottom Styling
Timestamp- 11:04
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FnpyWWcNF89sBSahcFoEVPV_doc.png?alt=media&token=9b093655-218d-4881-a72c-e1862ad788ff
Description- Write CSS for styling the border bottom.

Title- Add Padding to Container
Timestamp- 11:07
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FjuXZQiKYdKTk3V7YVs9gBi_doc.png?alt=media&token=3fdbbd3a-131f-426d-8d1a-12a695e97349
Description- Finally, select the highlighted container and provide padding as 30.

Title- Add Padding to Description Section
Timestamp- 11:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Ffympkopt8drcWzMaQ7CA8w_doc.png?alt=media&token=34a48ad6-a628-4512-808a-f2173f7acd41
Description- Also select the container which will have description of the selected item, give padding as shown here.

Title- Enable Select First Item in List
Timestamp- 11:18
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FtAJ6iSsdQ1e4U8fHmXmUTV_doc.png?alt=media&token=75879b09-b521-4154-9c89-7d71ce2b8dae
Description- Lastly, select the List component. Turn on the Select First Item toggle. This ensures that when the page loads, the first item in the list is automatically selected, giving users a better default view and avoiding an empty or unselected state.

Title- Start Binding Data to Labels
Timestamp- 11:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fjc4K6qzJxhnSXTS2WWSc3c_doc.png?alt=media&token=37b25681-ee18-415f-bb0c-53eca5645c29
Description- Now that the layout is ready, let's move on to data binding. Select the first label, then click on the bind icon next to the Caption property. This is where we connect the label to the data source so it can display dynamic values instead of static text.

Title- Open Binding Dialog
Timestamp- 11:51
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FnHDr4FtoPESScBc2zXYKPr_doc.png?alt=media&token=958e3e5d-7235-4dd8-9661-9d6c3a00c1a9
Description- The bind dialog is now open. Go to the Components tab. Since our labels are part of a list-based layout, the data is already available inside the List component. By expanding the List here, we can bind the label directly to the selected record, ensuring the UI updates automatically when the selection changes.

Title- Bind ID Field to Label
Timestamp- 12:11
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fpu7JhGz621XzkoHMsJYPAE_doc.png?alt=media&token=11d36497-c0ed-4daf-9f36-f6dfc9727207
Description- Choose the id field from the List component and click Bind. This ensures the label displays the ID of the currently selected record.

Title- Verify Binding on Canvas
Timestamp- 12:19
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FtTLpz2ycXV91xW6oEM4jFJ_doc.png?alt=media&token=bb877134-edb0-4ea4-817b-6842fbf18f8c
Description- You can now observe the binding directly on the canvas. Similarly bind the remaining labels.

Title- Select Next Label for Binding
Timestamp- 12:26
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FnKNun72TBe7tYcXCjNmp9j_doc.png?alt=media&token=1e931563-8e42-4f53-8706-48f2d9b581d4
Description- Now, select the second label in the same way.

Title- Bind Status Field
Timestamp- 12:29
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fg77h8TUrBrGfvV4FXwcDXZ_doc.png?alt=media&token=6149867a-e182-4a3d-814a-e51916c0f9b0
Description- Next, bind it to the Status field of the selected item in the list.

Title- Bind Remaining Fields
Timestamp- 12:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FbNegWKrkWRhvAc1rV6qmE3_doc.png?alt=media&token=cf80a22e-054f-494d-90be-0859bc40dbec
Description- Then, continue with the remaining labels, binding each according to the design. All required fields are in the Selected Item of the list.

Title- Select Picture Component for Binding
Timestamp- 12:43
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fe5N2PFoZQv9ZNVehdJruTm_doc.png?alt=media&token=50d93722-bc6a-41a6-aed6-d727135730b7
Description- For the Picture component, select it and go to the Picture Source bind property.

Title- Bind Image URL Field
Timestamp- 12:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2Fi5d2PBDrcxfXBoxihWd7j1_doc.png?alt=media&token=0595d0b0-0fe1-44c5-b3b6-57b615af8324
Description- In Components, open Selected Item, look for the Inventory Type object, expand it, and select the Image URL to bind.

Title- Preview the Application
Timestamp- 12:56
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FeYh3F3WAJre1X5fKZSja6S_doc.png?alt=media&token=2a05d1f6-7fea-4971-8d8b-a4d51223df31
Description- After you've bound all UI components to the appropriate fields in your data source, the Preview feature allows you to see the app exactly as it will appear to users. Click on Preview to see what we've built.

Title- Verify UI and Data Display
Timestamp- 13:09
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FdU4bENgPP1viAHxoqgHu1q_doc.png?alt=media&token=c716096d-86a7-41b6-af70-3dc007f57e7f
Description- Great! The UI now matches the design perfectly, and all dynamic data is displayed correctly through the bindings.

Title- Test Item Selection in the List
Timestamp- 13:17
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FqPv6Eh3U9tEqTJ2c5kKmxg%2FoygUixZxAUN7W6xwymET2m_doc.png?alt=media&token=0cfdcb4d-25a0-46a3-8d3a-a98954453aff
Description- Now, select any item in the list, and it will display the details of the selected item. With this step we conclude the video. In this video, we learned how to bind UI components to data in WaveMaker. We connected lists and labels to data sources, enabled selection behavior. This brings our interface to life and makes it fully data-driven. In the next part of the video we will see how to add a form and will then learn the further CRUD workflow.
