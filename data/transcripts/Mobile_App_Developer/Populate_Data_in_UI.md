---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Getting Started-Mobile" }
Chapter:  { Name: "Populate Data in UI" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/sppgVJKFdR9d5SvEJTrWXi }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=B974732863 }
---

Title- Populate Data in UI
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2Fm9FcRHSmxFDd6vqysoX3Zw_cover.png?alt=media&token=0cfc3236-9158-4535-a2fa-282e731bf919
Description- Hi everyone, welcome back. In this video, we'll learn how to populate data in a Card component using a variable created in the previous video. We'll bind the variable to the Card component to display data dynamically.

Title- Walkthrough - what has been built
Timestamp- 00:13
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2FceZCoMXqnGYPk3dyrHQGFo_doc.png?alt=media&token=b6f319a8-ca13-476a-813a-39136be2469f
Description- This is how the Inventory page will look in preview once the card is populated using a variable. At the top of the page, you can see a label named Inventory. Below it, the card section displays a list of devices, where each card shows a device image, the device name, its type and status. Now, let's start building this page.

Title- Open Inventory page
Timestamp- 00:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2F3Nwutoo3tpBBNqtA1aXr3t_doc.png?alt=media&token=9bc20f29-8664-4405-9abc-5e402b17f54c
Description- I'm currently inside a project opened in WaveMaker Studio. Let's open the page where the Card widget will be configured.

Title- Add component to the page
Timestamp- 00:42
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2Fc8Ud2Eq7xGNoeP7koo6DXT_doc.png?alt=media&token=35200243-0537-433d-aca6-713f387fff1f
Description- First, drag and drop a container component on to the canvas.

Title- Inventory page building
Timestamp- 00:46
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2F8VfhEbf81JZkyTLJ5eDJDL_doc.png?alt=media&token=0126e350-82c1-4ae4-86fa-6f608ddd388e
Description- Then, drag and drop card into the container.

Title- Configure Cards
Timestamp- 00:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2FizxV53hj3DKYCFKFGuW91V_doc.png?alt=media&token=ffd0d9a7-21e2-47f4-ace9-f905ab997f4e
Description- This action will initiate configure card dialog to appear.

Title- Configure Cards - select variable
Timestamp- 00:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2FjYHd6VcogYQikGmFdH9iyb_doc.png?alt=media&token=4ca79382-4247-4b75-ad38-756084923171
Description- At this step, we'll choose the data source for the card component. In the Configure Cards dialog, select Variable as the source of data, as shown here. Then, choose the GetInventory variable from the list. This variable was created in the previous video and is connected to the Swagger endpoint that returns the inventory list.

Title- Configure Cards - select a template
Timestamp- 01:16
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2FtQE8BzezuGoUjLDwveEg5b_doc.png?alt=media&token=b407147b-ec0d-4c3a-b8a4-c1cc8afb3f6a
Description- Next, we'll choose a template for the card layout. From the available options, select the Media template, as highlighted here. This layout allows us to display an image along with supporting text, making it ideal for showing inventory details such as the device image, name, and type.

Title- Configure Cards - customize fields
Timestamp- 01:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2FcNQakk56XhgGYbkVhTvwtz_doc.png?alt=media&token=0543bfb8-6710-4201-a91b-fec579da638c
Description- Now, let's bind the fields for the card. In the Bind Fields section, select the Picture component. For the source, choose the image URL field from the inventory data, as shown here. This ensures that each card displays the correct device image pulled dynamically from the inventory list.

Title- Configure Cards - customize fields
Timestamp- 01:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2F5RWP8C4QQ8kDhpkd5FYbnq_doc.png?alt=media&token=8ff839f5-abe9-4a11-a495-9b5b0dcf9f3e
Description- Next, let's bind the Title field for the card. In the Bind Fields section, select the Title component. For the caption, choose the name field from the inventory data, as shown here. This ensures that each card displays the device name correctly.

Title- Bind the sub title field for the card
Timestamp- 02:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2F6w1SRS8d9U8bjaNSby9JLX_doc.png?alt=media&token=ba4955c8-a024-4afe-b6dc-26555ac64381
Description- Now, let's bind the sub title field for the card. In the Bind Fields section, select the sub title component. Choose the appropriate field from the inventory data to display the device type, as shown here.

Title- Customize field display
Timestamp- 02:21
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2Ft6K1tDWLF5V1F4YjRjLBVZ_doc.png?alt=media&token=7ad4d460-7e5f-4463-ad99-59b90de205ce
Description- Next, for description select caption as status. This completes the data binding for each card. Click on Done.

Title- Complete card configuration
Timestamp- 02:30
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2FdjewBAK4jey2cPnb4DgiNb_doc.png?alt=media&token=7d8f1d01-9a17-4336-892f-1f7f755e004a
Description- At this point, the card configuration is complete. You can now see the Inventory page populated with data from the variable. Each card displays the device image, name, type and status. This confirms that the card widget is correctly bound and ready for preview. Click on Preview.

Title- Preview
Timestamp- 02:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FsppgVJKFdR9d5SvEJTrWXi%2F63NR7LTs2QrmVLvQ8P9Awd_doc.png?alt=media&token=e57617b3-506e-4bfd-9840-bebca4e11b90
Description- Perfect! The preview looks just right. Our Card widget is now successfully displaying the data.

Title- Summary
Timestamp- 02:55
Thumbnail- 
Description- That's how you populate data in a Card component using a variable in WaveMaker Studio. In the next video, we will set up the card layout. Thanks for watching, and see you in the next video.
