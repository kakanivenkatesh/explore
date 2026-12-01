---
Category: { Name: "Web App Developer" }
Module:  { Name: "Security in Web Application" }
Chapter:  { Name: "Demo Security Provider part2" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/swVRXUCmwZAMyT8w8niW3v }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=5583BF8307 }
---

Title- Demo Security Provider part2
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F4GEdn2wWRGhT7A8kCHLd3D_cover.png?alt=media&token=b6149843-8e0c-47d8-a9a1-aa718e49d621
Description- Hello everyone! Continuing our journey from where we left off. This video builds on our previous discussion about authentication using the Demo Provider in WaveMaker. To fully understand the context, it's important to review the earlier content as it lays the groundwork for what we'll cover next.

Title- Authorization
Timestamp- 00:18
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F6z4WxDHcNML5QyYJNdkLFr_doc.png?alt=media&token=90cf017a-83d4-4454-9995-dec5d783e047
Description- Moving on to authorization.

Title- Introduction to Authorization
Timestamp- 00:20
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2Fjp6HgzCVM1BUqKUuq36ndA_doc.png?alt=media&token=d6c43660-1f9f-4914-b3a6-49e700dfaf43
Description- this is where user roles and permissions come into play, regulating access to different parts of the application based on the user's identity and role.

Title- Introducing to RBAC
Timestamp- 00:30
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F2CEu8N6AtAnvpMjARhA88J_doc.png?alt=media&token=1f18b18d-367f-4700-b496-68dc8431e4c0
Description- Now, let's delve into RBAC (Role-Based Access Control).

Title- Introduction to RBAC - Role-Based Access Control
Timestamp- 00:34
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FjkbapShLUqzK9qQf9FkhF8_doc.png?alt=media&token=19b820ed-0829-42b8-a980-e7f3d5c39c8c
Description- RBAC is a powerful concept for effectively managing user permissions. It allows you to define distinct roles within your application, each carrying specific sets of permissions. For example, an admin might have access to all features, whereas a regular user might be limited to certain functionalities.

Title- RBAC Implementation in WaveMaker
Timestamp- 00:54
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F4xz6xYt5Dzx4RBvSQ8sjbR_doc.png?alt=media&token=804e905f-b0b8-41ca-abf3-c5adabaa4e07
Description- Implementing RBAC in WaveMaker is straightforward. In the upcoming slides, you'll learn how to create roles and allocate permissions to them. Imagine having the ability to control data viewing, editing, or deletion with just a few clicks—that's the power of RBAC in WaveMaker. Let's now proceed to the practical implementation

Title- Overview of Application Pages (User & Admin)
Timestamp- 01:15
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FchnjFuSKDrZicZ4iDL12V1_doc.png?alt=media&token=59d4619b-746e-4482-b869-80620bbc9da9
Description- In the same previous application created two pages, one as User Page and another as Admin Page.

Title- Buttons for navigation
Timestamp- 01:22
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FhJXhT3b11eMTBsojbEt4vv_doc.png?alt=media&token=ad18359f-4ea7-44b3-bd92-6bcb0dd0221c
Description- In the Main Page, I added two buttons, Goto user page which navigates to user page on click And

Title- Function of Navigation Buttons
Timestamp- 01:29
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F4Zht5ymz68K5NHzBAKRuHD_doc.png?alt=media&token=c95e5faa-6523-4d41-bf24-b30da5adb301
Description- admin page, this will navigate to admin page on click. and in user page and admin page added button that will navigate to main page on button click.

Title- Security button
Timestamp- 01:40
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F68TQgRAQJFdcRFtufLSX1T_doc.png?alt=media&token=4a2280dd-c26a-4a3b-b9b9-be6e157b821c
Description- Let's enable RBAC.

Title- Navigate to Security
Timestamp- 01:42
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FmohSWvmHBj4ejwDfovbeRi_doc.png?alt=media&token=0bc3e5a8-2ea6-4e5a-a88c-806d56bb2fae
Description- Here's what you do: First, head to the Security tab within WaveMaker.

Title- Authentication & Authorization Tab
Timestamp- 01:47
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F3XLa5PeTYYwZshNWh9CqMW_doc.png?alt=media&token=ef989987-32a0-4af8-95a6-46ae4872a60e
Description- Next, navigate to the Authentication & Authorization section.

Title- Navigate to App Roles
Timestamp- 01:51
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FuUuwg6smxCsSv9GD4JbNf8_doc.png?alt=media&token=f40c74e8-ee74-4a09-9ab0-b678f9869782
Description- Goto "App Roles" section

Title- Configure Landing pages
Timestamp- 01:53
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2Fqbym48gqRU6vt1SjjkFuSL_doc.png?alt=media&token=c3f65ed6-5972-4277-85d8-fca95cfece5f
Description- In this section, you can configure landing pages for specific roles. here, by default Main is the landing page for both user and admin role.

Title- Add New Roles
Timestamp- 02:03
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2Fc94H5yX5Dtz96aQXeBr3BG_doc.png?alt=media&token=2f9ca664-3420-4188-88b9-af5429189633
Description- You can also add new roles to the corresponding landing pages with this option.

Title- Navigate to pages
Timestamp- 02:09
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FmVQNfEtDRvvJ1Fmm57LwZq_doc.png?alt=media&token=6db712d7-d8b6-421f-9e90-bec95799c61e
Description- now goto "Pages" section

Title- Configure RBAC for Pages
Timestamp- 02:11
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FnBg3QLBLtGsc7QK8BEt5xg_doc.png?alt=media&token=8113e51d-5e80-4641-aee4-65b1203b039c
Description- Here, you can map different role access to pages. In General wavemaker provides different access levels, they are everybody, authenticated and Specific Role. For instance, you can assign the "User" role to regular users and the "Admin" role to admin.

Title- Configure Roles for Particular page
Timestamp- 02:27
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FdeKU4TqYKhQdHz4z49gJxj_doc.png?alt=media&token=d0817bff-fdf8-424d-9b78-bd50abd6c672
Description- For Admin page select the admin role from the dropdown.

Title- Multiple Role Selection
Timestamp- 02:31
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2Fndvc81N8D9d3BsX7MPAzRq_doc.png?alt=media&token=bb96fc74-2093-4e9b-b36a-c07c823adb6f
Description- You can also give multiple role acces for single page, For now you can select admin.

Title- User pages
Timestamp- 02:37
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FtogkMb8fUQjHvEVxfZEdpB_doc.png?alt=media&token=8800abdc-447e-469a-9fb9-653b05ce6342
Description- Now lets map user page to User role

Title- Page Access for Users
Timestamp- 02:40
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FcEYSY8XHN7eWhnks5sCtph_doc.png?alt=media&token=31a10d0c-db0d-4a69-b353-b2464c6b6000
Description- Click on the dropDown and select the User

Title- Save RBAC configurations
Timestamp- 02:43
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FdtAiqEYxs41XejfsyTNVMb_doc.png?alt=media&token=43289284-96df-4cfd-919e-4e66c80a1876
Description- Save your RBAC settings by clicking on the "Save" button.

Title- Preview Application
Timestamp- 02:47
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F5Z1xGXaa5W2zCrzJDysMML_doc.png?alt=media&token=054baaed-df88-4f65-9721-a6162b0837ba
Description- Preview the appplication

Title- Admin Login
Timestamp- 02:49
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FnwXJoapdyG5DUJ1vphhNQN_doc.png?alt=media&token=9dbe1381-c423-422a-aa3e-88c55ead989e
Description- For now lets go with Admin credentials

Title- Login
Timestamp- 02:52
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F1HPSr1PyLWYvmgJfaHKq9N_doc.png?alt=media&token=9a09e2c2-9895-40b4-afe4-ff2da8823133
Description- Click on "Login"

Title- Admin landing page
Timestamp- 02:54
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FjWF3xvrDnFwLFzVirxyAwG_doc.png?alt=media&token=c797fdb4-4946-4b5d-a449-35f6b9c74cdf
Description- Now you will land to the main page

Title- "Goto Admin Page" Button
Timestamp- 02:57
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F19nACKFagxdkTqhjFCwBCX_doc.png?alt=media&token=72d1aa41-9730-4f42-ad08-c3a7d991694f
Description- Lets try to access both Admin and User page, as you have logged in with admin credintials, you will have access to the Admin page, you can verify on clicking "Goto Admin Page" button.

Title- Page for Admin Access only
Timestamp- 03:08
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2FjuKPhC2pvj2mQyTHbvAVVb_doc.png?alt=media&token=05fb0225-8fa7-4e83-82a0-e0b65bc03e34
Description- Great !!! you are on the Admin Page.

Title- Back To Landing page
Timestamp- 03:10
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F31YaLUePHV4tcQfpXX6FAC_doc.png?alt=media&token=6488b68a-aefb-4ed7-9ff3-aea999176691
Description- Now go back to the main page and try to access user page

Title- Test User Page Access
Timestamp- 03:15
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F4cQYxz45RjfHZqxSgtuf4c_doc.png?alt=media&token=675281ec-9e18-400f-ba3e-8d6dd40403c4
Description- You are in Main page. Lets try to access the user page.

Title- Admin denied Access to user Only Access page
Timestamp- 03:19
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2FswVRXUCmwZAMyT8w8niW3v%2F1GAKqjojdy4zoaPos36Ud7_doc.png?alt=media&token=625d37b1-0b51-4152-8339-82817aad20b1
Description- As you have configured user page with only user access. And logged in as Admin user, so you will not have acces to the user page. hence you can see this error as access denied. Similarly you check with other credintials.
