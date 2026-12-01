---
Category: { Name: "Web App Developer" }
Module:  { Name: "Getting Started - Web" }
Chapter:  { Name: "Populate data in the UI" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/mHQYXtSAPKfDxZs8ZiUHQk }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=0F491A1553 }
---

Title- Quick guidde
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2Fx64uUxXvVa38UwF8DY5TDq_cover.png?alt=media&token=0560434e-8a37-4cb4-8fed-6dea5721e5a9
Description- Hi everyone, welcome back. In this video, we'll learn how to populate data in a Card component using a variable created in the previous video. We'll bind the variable to the Card component to display data dynamically.

Title- Inventory Page Overview
Timestamp- 00:13
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2Fx711q1ieVPWRWAjfvhEmib_doc.png?alt=media&token=3752a848-b6b4-41a9-b77f-70ccba525db1
Description- This is how the Inventory page will look in preview once the card is populated using a variable. At the top of the page, you can see a label named Inventory. Below it, the card section displays a list of devices, where each card shows a device image, the device name, and its type. Now, let's start building this page.

Title- Open the WaveMaker Project
Timestamp- 00:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2F5Kha5Zo7z9rJ3JMJEtcMKy_doc.png?alt=media&token=18f349f5-dae9-43c2-ba91-f26f314832fa
Description- I'm currently inside a project opened in WaveMaker Studio. Let's open the page where the Card widget will be configured.

Title- Add a Label Component
Timestamp- 00:43
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2F2rgVAvGGpauMJbUPjo9B6B_doc.png?alt=media&token=bafc5d26-15cb-421f-ab3e-b22f50e4d615
Description- First, drag and drop a label widget.

Title- Set Label Caption as Inventory
Timestamp- 00:46
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2FrSSHkvtekiQKXbqRDN5DKL_doc.png?alt=media&token=a810ee94-de3c-4888-bb91-3e7c6bcc5dfa
Description- Go to the properties panel and enter caption as Inventory.

Title- Apply H1 Style to the Label
Timestamp- 00:51
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2FgaJoi8cUJHuzucWGczctos_doc.png?alt=media&token=f0067480-d0ea-481e-834d-c799eb988e1c
Description- Switch to style tab and select H1 as variant.

Title- Add a Container Component
Timestamp- 00:54
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2F6StzJCMXJH8u1fwVHw5ikw_doc.png?alt=media&token=8054b84c-1425-4b41-b45c-1ef5ddefc144
Description- Next, drag and drop a container component onto the canvas.

Title- Add a Card Component
Timestamp- 00:58
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2Fgm9JmhT3xjdJgYBsWMZs5X_doc.png?alt=media&token=3494e66a-ddfa-4977-891c-7fe37f316d31
Description- Then, drag and drop card into the container.

Title- Card Configuration
Timestamp- 01:01
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2FgK41JR3JsmqXvcSEMuQegt_doc.png?alt=media&token=5483a18f-8187-43b8-ac3a-8c078b70eedb
Description- This action will initiate configure card dialog to appear.

Title- Select Data Source Variable
Timestamp- 01:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2Fa5MyjgP6trPWtyPzjL7X2h_doc.png?alt=media&token=da892204-f043-4217-b34c-aab2ce728471
Description- At this step, we'll choose the data source for the card component. In the Configure Cards dialog, select Variable as the source of data, as shown here. Then, choose the GetInventory variable from the list. This variable was created in the previous video and is connected to the Swagger endpoint that returns the inventory list.

Title- Choose Card Template Layout
Timestamp- 01:28
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2Fmyec7i1CwGqvxmJQkdEq6B_doc.png?alt=media&token=be4b6203-8a40-408d-bf91-4b487113220f
Description- Next, we'll choose a template for the card layout. From the available options, select the Media template, as highlighted here. This layout allows us to display an image along with supporting text, making it ideal for showing inventory details such as the device image, name, and type.

Title- Pagination for Cards
Timestamp- 01:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2F9bgaeNwoxiSwjZGarujfrz_doc.png?alt=media&token=af420d03-0c74-4bce-bb5f-7d030b780fe3
Description- Next, we'll configure pagination for the card component. Under Pagination, select the Basic option, as highlighted here. This ensures the inventory cards are displayed in manageable pages, making the data easier to navigate and improving the overall user experience.

Title- Bind Image Field to Card
Timestamp- 02:04
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2FaB2wqnbwC5DRWh9zYbMcek_doc.png?alt=media&token=6006b018-2b96-4d45-9539-6afd9dbc7bac
Description- Now, let's bind the fields for the card. In the Bind Fields section, select the Picture component. For the source, choose the image URL field from the inventory data, as shown here. This ensures that each card displays the correct device image pulled dynamically from the inventory list.

Title- Bind Title Field to Card
Timestamp- 02:21
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2Fk8Bz2buK26mws437iWP1pP_doc.png?alt=media&token=6d2448a6-cba3-4ab5-89a9-0e1e80988bcd
Description- Next, let's bind the Title field for the card. In the Bind Fields section, select the Title component. For the caption, choose the name field from the inventory data, as shown here. This ensures that each card displays the device name correctly.

Title- Bind Body Field to Card
Timestamp- 02:37
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2FtEBtr5x3hW2ye5e9Nr57C7_doc.png?alt=media&token=954522b3-2c86-42b1-a294-7de2d1273e3a
Description- Now, let's bind the Body field for the card. In the Bind Fields section, select the Body component. Choose the appropriate field from the inventory data to display the device type, as shown here. This completes the data binding for each card. Click on Done.

Title- Complete Card Configuration
Timestamp- 02:54
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2FacpXrFCGdYFfS1VnCxGVR9_doc.png?alt=media&token=bc6ecde7-b08a-461c-b2c6-53464788bca6
Description- At this point, the card configuration is complete. You can now see the Inventory page populated with data from the variable. Each card displays the device image, name, and type, along with pagination at the bottom. This confirms that the card widget is correctly bound and ready for preview. Click on Preview.

Title- Preview the Inventory Page
Timestamp- 03:13
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmHQYXtSAPKfDxZs8ZiUHQk%2Ft1QJo7MonpjWt2sH5bhD1W_doc.png?alt=media&token=52e8edac-e4dd-47c0-83ad-ef437685ec41
Description- Perfect! The preview looks just right. Our Card widget is now successfully displaying the data. That's how you populate data in a Card component using a variable in WaveMaker Studio. In the next video, we will set up the card layout. Thanks for watching, and see you in the next video.
