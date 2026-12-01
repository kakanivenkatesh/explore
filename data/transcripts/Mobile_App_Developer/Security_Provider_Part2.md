---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Mobile App Security" }
Chapter:  { Name: "Security provider - Part2" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/bVKvLEAVBpxEikkDV4znHX }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=46AC56B5A7 }
---

Title- Security provider - Part2
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2F4YrzbELTbyfpC5os2ggP1A_cover.png?alt=media&token=b87acf24-f949-49af-ae54-02ebe035c808
Description- Hello everyone! Continuing our journey from where we left off. This video builds on our previous discussion about authentication using the Demo Provider in WaveMaker. To fully understand the context, it's important to review the earlier content as it lays the groundwork for what we'll cover next.

Title- Introduction to Authorization
Timestamp- 00:10
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2F3M28kBmP1zdfiTRLFUxYMc_doc.png?alt=media&token=fbe6f927-97e8-441a-bf04-7525bca8d42c
Description- Moving on to authorization.

Title- Understanding User Roles and Permissions
Timestamp- 00:21
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2Fjds5rTMAbhwvRETiuzdF1A_doc.png?alt=media&token=3deb9acb-033e-4fc2-9041-163350a41394
Description- This is where user roles and permissions come into play, regulating access to different parts of the application based on the user's identity and role.

Title- Introduction to Role-Based Access Control (RBAC)
Timestamp- 00:30
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FagfdM21yfXZL75GfBxHnAJ_doc.png?alt=media&token=e071081b-7c2d-4979-80de-f59f2b0f3291
Description- Now, let's delve into RBAC (Role-Based Access Control).

Title- RBAC Concept Overview
Timestamp- 00:35
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2Fdz1NkDZgsfreAVwfJ9uqLE_doc.png?alt=media&token=912481b6-91fb-4296-a66a-0fe84bf40681
Description- RBAC is a powerful concept for effectively managing user permissions. It allows you to define distinct roles within your application, each carrying specific sets of permissions. For example, an admin might have access to all features, whereas a regular user might be limited to certain functionalities.

Title- Implementing RBAC in WaveMaker
Timestamp- 00:55
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2F5F14XcSVtWH7YF249ca1tq_doc.png?alt=media&token=7d1d8eaf-db27-4031-9342-62be9e7f1941
Description- Implementing RBAC in WaveMaker is straightforward. In the upcoming slides, you'll learn how to create roles and allocate permissions to them. Imagine having the ability to control data viewing, editing, or deletion with just a few clicks—that's the power of RBAC in WaveMaker. Let's now proceed to the practical implementation.

Title- Create Admin and User Pages
Timestamp- 01:16
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FaV9B7Mah5taujFAKfAFUY9_doc.png?alt=media&token=24453543-c695-44f7-8477-c658352a2d9e
Description- In the same previous application created two pages, one as User Page and another as Admin Page.

Title- Add Navigation Items to the Left Menu
Timestamp- 01:23
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FjsQ3BWHTXabXknNpPVtwJm_doc.png?alt=media&token=19e51b17-159a-47c7-9b97-95ed8d065bdc
Description- In the left nav, I added three navigation items as shown here.

Title- Configure Navigation On-Tap Events
Timestamp- 01:28
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2Fjddh2R8jVHhxzcLQAt6gUA_doc.png?alt=media&token=1326212e-6f05-4953-8e2f-f2a43a9e5215
Description- Select each navigation item and set the respective on-tap event. For example, for the admin page, select the on-tap event as 'go to page Admin'.

Title- Open Security Settings
Timestamp- 01:39
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FkjTaXDJ4jVJ28X8A3BkE1N_doc.png?alt=media&token=8cef8861-5249-46d3-b730-eee73849ab33
Description- Let's enable RBAC.

Title- Access the Security Configuration Panel
Timestamp- 01:42
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2F3zFWAWQz2k4PciRBt7GG96_doc.png?alt=media&token=9d534cab-eec0-4242-a64e-8788951c4241
Description- Here's what you do: First, head to the Security tab within WaveMaker.

Title- Navigate to Authentication & Authorization
Timestamp- 01:47
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2Fe7a8X1pX8GJ8fHwREVjNzk_doc.png?alt=media&token=ac970834-c608-4d5d-99db-42eb361f6331
Description- Next, navigate to the Authentication & Authorization section.

Title- Open App Roles Configuration
Timestamp- 01:50
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FiAubWV7WDWWhSEv2PvjSE5_doc.png?alt=media&token=d3c77b38-e199-4763-ae6c-5096df721d88
Description- Goto "App Roles" section.

Title- Configure Landing Pages for Roles
Timestamp- 01:54
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FcFg1fHkyhQkky8KgQ8kugy_doc.png?alt=media&token=778f3f0d-3792-47aa-ab9c-a0de73967d05
Description- In this section, you can configure landing pages for specific roles. Here, by default Main is the landing page for both user and admin role.

Title- Add New Application Roles
Timestamp- 02:03
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2Fvd5eBAAzF3UVDFRM2DmtYa_doc.png?alt=media&token=b7b85238-be03-4161-b05c-d29453d89103
Description- You can also add new roles to the corresponding landing pages with this option.

Title- Open Page Access Configuration
Timestamp- 02:08
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FjfKav74wmGKG8hCfUkhJgn_doc.png?alt=media&token=f503c9d4-7dbd-436c-9e06-6006e4316816
Description- Now goto "Pages" section.

Title- Configure Role-Based Page Access
Timestamp- 02:11
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2F7qAbKDMwGzz936HN5qupdD_doc.png?alt=media&token=7300d624-a1c0-4c81-8947-32267c1369e3
Description- Here, you can map different role access to pages. In General WaveMaker provides different access levels, they are everybody, authenticated and Specific Role. For instance, you can assign the "User" role to regular users and the "Admin" role to admin.

Title- Assign Admin Role to Admin Page
Timestamp- 02:27
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2Fj8jS8KrWgFwEe6MwHA3cRx_doc.png?alt=media&token=9a53fd13-9568-4537-8e43-bf0c3df1ab08
Description- For Admin page select the admin role from the dropdown.

Title- Confirm Admin Role Access
Timestamp- 02:31
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2Fwp7MofFGoC3j9sbUJ2N2Ub_doc.png?alt=media&token=48d83caa-737f-40c9-8d94-42e4d4ef979d
Description- You can also give multiple role access for single page. For now you can select admin.

Title- Assign User Role to User Page
Timestamp- 02:37
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FhR1FPJZEDtnqqEUpCNrkTW_doc.png?alt=media&token=9ea05e06-6fb3-4db9-ab89-67b03a02fd70
Description- Now lets map user page to User role.

Title- Confirm User Role Access
Timestamp- 02:40
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2F8ycBqfGTcDhpdcU3tL4WNn_doc.png?alt=media&token=a82ffddf-4caf-4af0-80d4-7a075d2cb0ad
Description- Click on the dropDown and select the User.

Title- Save RBAC Configuration
Timestamp- 02:43
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2F9LkCEQVCqM6oz7T5nzHUSU_doc.png?alt=media&token=740c034e-d2b7-4e20-bd9d-7c6ddf70c3ec
Description- Save your RBAC settings by clicking on the "Save" button.

Title- Configure Navigation Item Security for Admin Page
Timestamp- 02:47
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2Fs6EXYTaCbpQnMSePYSsftb_doc.png?alt=media&token=cf1c73f2-c386-41cc-afc5-3391ad4bb4ea
Description- Now, from the Pages section, select left nav and add nav items as displayed here. Select first nav item 'Admin Page', go to security tab and assign the user role as admin.

Title- Configure Navigation Item Security for User Page
Timestamp- 03:01
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FoT4SqPLTds1j4gyz1J2Y88_doc.png?alt=media&token=2b651747-67cf-45fe-922e-9358e92dcca0
Description- Similarly, select the second nav item, user page, and from security tab assign the user role as user.

Title- Configure Navigation Item Security for Common Page
Timestamp- 03:09
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2Fhb6YkLqviwHdadqgRPJK1F_doc.png?alt=media&token=668668b5-366b-4fff-8edb-1d17077739a4
Description- For the last navigation item labelled as common page, assign the user roles as both admin and user.

Title- Preview the Application
Timestamp- 03:17
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FchUV21Ek2uGBmjrwpja6SX_doc.png?alt=media&token=b843593e-9279-48ee-a1e9-38033f8b356c
Description- Preview the application.

Title- Login with Admin Credentials
Timestamp- 03:20
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FnXJvGgHgbTrgShonsCLord_doc.png?alt=media&token=8a5a61db-9afd-4fb0-95bd-842b4750c346
Description- For now lets go with Admin credentials.

Title- Sign In to the Application
Timestamp- 03:23
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2F2fWUn9vVmpf8qKCyi3s8DD_doc.png?alt=media&token=db77b258-e4ab-4bcd-bee4-79f9b70362bd
Description- Click on "Sign in".

Title- Open the Navigation Menu
Timestamp- 03:25
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FeV1NARLPdfDKhqVdGrPy43_doc.png?alt=media&token=876f2b28-69f4-477f-81a0-a6b6abe1c425
Description- Now you will land to the main page.

Title- Verify Accessible Pages for Admin Role
Timestamp- 03:28
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FiPLBHCgBAErn2pZDsRwJ8t_doc.png?alt=media&token=94ef2054-6051-4005-9043-7f98c0e0707a
Description- Let's try accessing both the Admin and User pages. Since you're logged in with admin credentials, you'll have access to the Admin page. You can confirm this by clicking the hamburger menu item.

Title- Access the Admin Page
Timestamp- 03:40
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FnhZcjtcbrhaGj27n59ofR5_doc.png?alt=media&token=e7ea8a43-c0ab-4c6b-a851-226bb074ac5a
Description- Great!!! You can only see Admin Page and Common Page. Click on Admin Page to see if you can access the page.

Title- Verify Access to the Common Page
Timestamp- 04:00
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2FdRgNn8qYpFWLPhZpUtdkSN_doc.png?alt=media&token=3711db3e-c956-4ee2-8e75-50ea2ff23654
Description- Great! You have access to the admin page. Similarly, you can access the common page as well.

Title- Confirm Restricted Access for User Page
Timestamp- 04:20
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FbVKvLEAVBpxEikkDV4znHX%2F3SnmTp6KiScuxZPmxz2ThH_doc.png?alt=media&token=23f0308f-9038-49aa-b25a-e659f6df0f4e
Description- Since the User page is configured to allow access only to role as users, and you're currently logged in as an Admin, you won't have access to the User page. As a result, the navigation item for the User page is not visible in the left menu. You can try logging in with different credentials to verify this behaviour. With this step, we conclude the video. In this video, we learnt the implementation of authorization with Demo security provider. We've not only explored the theory of Role-Based Access Control but also practically implemented it within our WaveMaker application. With just a few clicks, we've defined who can access specific pages and ensured a seamless and secure user experience.
