---
Category: { Name: "Web App Developer" }
Module:  { Name: "Security in Web Application" }
Chapter:  { Name: "Single Sign On and openId config" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/3qHVeAJa8RmUbvH9JAizPN }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=021F93AF3B }
---

Title- Single Sign On and openId config
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FuL7UJ5FA2GfUQ5Tns5vvWy_cover.png?alt=media&token=472bda40-a37d-400c-9684-102196b60b85
Description- Welcomeback. Today, we're exploring Open ID and its integration with WaveMaker. This video covers the basics of SSO(Single Sign-On) before getting into the details of OpenID. Join me as we uncover the secrets behind simplified, secure, and user-friendly authentication experiences. Let's dive in!

Title- SSO: Single Sign- On
Timestamp- 00:20
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fb5hVjwFyaQg19wT7DzqG8v_doc.png?alt=media&token=547a1ac6-9869-459e-9cb0-aed66253b271
Description- First things first, let's talk about Single Sign-On or SSO.

Title- SSO: Single Sign-On - keys
Timestamp- 00:25
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FhwP7fYgaMED7PEKvyDC9JU_doc.png?alt=media&token=97b425b7-f656-40a2-98b2-241e586cffdc
Description- Imagine you have a magical key that unlocks multiple doors. In the digital world, SSO is that magical key. It's a user authentication process that allows you to access multiple applications with a single set of login credentials. No more remembering a plethora of usernames and passwords! SSO simplifies the login experience, making it seamless and hassle-free.

Title- Why does SSO matter?
Timestamp- 00:50
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FbUmbmNnBcgseJ3LhYyaTh8_doc.png?alt=media&token=7e85b076-59a4-455e-903d-d66d74310dbf
Description- But why does SSO matter? Picture this: you're a user navigating through various applications – email, CRM, project management tools, and more. With SSO, once you log in to one application, you gain access to all others without the need to log in again. It's not just convenient; it significantly enhances security. By centralizing authentication, SSO reduces the risk of password-related vulnerabilities and unauthorized access. Now that we understand the power of SSO,

Title- Open ID Connect
Timestamp- 01:24
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fcgnao2SYvQzevGuqUh8DTW_doc.png?alt=media&token=f27328ca-accd-48ad-ab95-86b2761ff142
Description- let's talk about Open ID – a crucial component in the world of seamless authentication.

Title- Decentralized authentication protocol
Timestamp- 01:30
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FrYNMe19eMq4HJP1CE3D2Ur_doc.png?alt=media&token=7c71c837-6f19-445a-86a8-ef8fedb36ac6
Description- Open ID is an open standard and decentralized authentication protocol which allows us to use single account to sign into multiple web applications. With Open ID, the user's account information and the authentication process is handled by Identity Provider Server and not by the web application. The Login with Google or Login with facebook option that we generally come across on the websites follows this type of protocol. The authentication is performed by google or facebook and only the user identity like email ID, user ID, and other attributes are passed to web application.

Title- Terms
Timestamp- 02:08
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FeHJhb74kkuQ2Wz1wYjAWe9_doc.png?alt=media&token=9f779925-b60f-4a8e-96c9-34fce911230a
Description- Let us first look at the few terms used in the Open ID context.

Title- A relying party
Timestamp- 02:12
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F65iaPi7LcHqDRWnVLJ1kFu_doc.png?alt=media&token=7dc010a5-bba0-4c17-9c87-970eec11862d
Description- A relying party is a application, or service that relies on an Identity Provider for user authentication. Instead of handling the authentication process itself, the relying party redirects users to the IDP server. In this case the WaveMaker app is the Relying Party.

Title- Identity Provider
Timestamp- 02:30
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F6PAwbJodEr6X45mnChp5yf_doc.png?alt=media&token=d0e4e101-ae8b-4db6-9c57-502b1a832173
Description- Identity Provider is a service that verifies the identity of users. It acts as a trusted third party service, that authenticates users, and provides information about their identity to relying parties.

Title- Examples
Timestamp- 02:43
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FgTL934RUztUSJn55NUf7WM_doc.png?alt=media&token=7a230164-e781-4c06-ac8a-bda60af0f91e
Description- example: okta, Auth O, google etc.,

Title- User Agent
Timestamp- 02:47
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fopkgwj4vtK7nttxutGsUV6_doc.png?alt=media&token=4056c301-3973-46b5-978c-766697cc0c28
Description- User Agent is the browser or mobile app from which the application is accessed

Title- Registering Relying Party with the Identity Provider
Timestamp- 02:52
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FcpkVoBV925PMjqgzbH6qP8_doc.png?alt=media&token=437ddd23-df4b-4ba2-aae8-9e8364da883e
Description- Let us now see how to register the Relying Party, which is the WaveMaker app with the IDP. In this tutorial, we will use okta. So you can configure your own IDP provider or any existing provider if you have.

Title- Configuring Open ID in Wavemaker
Timestamp- 03:06
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F1m6mSP8Kej63wqiBfmmfUi_doc.png?alt=media&token=598e6f9b-1bb2-4853-ab20-ba22dcceb9e8
Description- This Configuring OpenId in Wavemaker follows 4 steps.

Title- Identity Provider Information
Timestamp- 03:10
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FmihkHNfZmwuTFb2pdMrka1_doc.png?alt=media&token=71695d0b-87fd-455b-a98f-e4c82340fb73
Description- Identity Provider Information. where you need to provide information in wavemaker from IDP provider.

Title- Service Provider Information
Timestamp- 03:17
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FuRdposifbbsnAyNzH8pCLw_doc.png?alt=media&token=c1903f93-9809-446d-bfeb-b888b1af1dbe
Description- Service Provider Information. This is where you need to create app integration in okta.

Title- Integration Information
Timestamp- 03:23
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FpNiFYCMWSjrxHYJbtJgZeB_doc.png?alt=media&token=6a06d1ad-ddb8-453c-a051-df81f9c4f530
Description- Integration Information. In this step you need to privde information in wavemaker application that comes from the okta app integration.

Title- Role Mapping
Timestamp- 03:32
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F1k8HY3d2DtxjXFDVwcZCy8_doc.png?alt=media&token=9dfa88bf-7c37-4137-a38e-874fb969d6ce
Description- Role Mapping. Now let's see them in step by step.

Title- Create an application
Timestamp- 03:36
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F9uw2HGiGpcxU5LEMBa9QLC_doc.png?alt=media&token=ea3eb563-58d4-40d5-abcf-fae3a363c821
Description- Create an application in wavemaker, oor open the application where you want to configure the open ID security.

Title- Go to Security tab
Timestamp- 03:42
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fq7x1vmhdwpHJx88VjCi7aw_doc.png?alt=media&token=5802fc4a-ef2f-47c0-9eac-a904414be09f
Description- to configure open ID security go to Security tab

Title- Select "Authentication & Authorization"
Timestamp- 03:46
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F55YbG4rj3BKqSAVyP8x62S_doc.png?alt=media&token=5a4b74b4-0fc7-47ad-95ed-b3a007ed9dad
Description- Navigate to the "Authentication & Authorization" section.

Title- Enable the authentication
Timestamp- 03:50
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FbGhU8NqSL8Q84Xp7pdjo6Z_doc.png?alt=media&token=45d48838-2c55-4dd4-8ebd-ef97f7825a54
Description- Enable the authentication

Title- configure the open ID
Timestamp- 03:53
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FhHnmGrhgachBDU6sh9WJjF_doc.png?alt=media&token=b9f07935-2c2a-4034-8776-47f34af43ee7
Description- Here you need to configure the open ID details

Title- Select the security provider
Timestamp- 03:56
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F3AReukxWxe5H4WRtG5cJ9U_doc.png?alt=media&token=ae3be009-84bf-4c8f-abf5-0abe66ea512e
Description- Select the security provider as Open ID from the drop down , this will give you options to configure the open ID provider.

Title- Identity provider information
Timestamp- 04:03
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FuPiQPVfvN7ynKPaVZaRxGs_doc.png?alt=media&token=83224395-60e2-4c97-9eef-b53701c8f38e
Description- After you select open ID as security provider , you can see Step 1 as Identity provider information .

Title- Fill "googlecustom"
Timestamp- 04:11
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F1b1jQfG4LQzNwoF12U4dbE_doc.png?alt=media&token=1b8a6134-b695-4c4c-aa5b-de0db7164b55
Description- Select provider ID as Custom from the drop down

Title- Select "Enter Provider ID"
Timestamp- 04:14
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fc11JbAdae8WvdmCd7e1cCh_doc.png?alt=media&token=6de7797d-4561-4f5a-a443-1875cf2094a4
Description- Fill the Provider ID field , you can give any name . Let us give okta.

Title- Fill "okta"
Timestamp- 04:19
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FgCtYifPPn5wP3gvgqA3E8B_doc.png?alt=media&token=513bac90-3dd0-455e-801c-157de49b41af
Description- Enter "okta" into the designated field.

Title- Click "Enter Authorization URL"
Timestamp- 04:22
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FuTPfLbbYrYe5WaFF2DxD6k_doc.png?alt=media&token=3d2bcd0a-8836-4e8a-8907-5c38daa36439
Description- You need to give the identity provider information, here comes a question. How to get identity provider information, oor from where we can get this information ? Lets see how we can find the identity provider information.

Title- Click "Getting started"
Timestamp- 04:36
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FhNX2QBYMUsx6mvz8vASDmy_doc.png?alt=media&token=45aad1d3-7995-4271-86b5-0f4e1035bde5
Description- Goto Okta website and login,

Title- select "Security"
Timestamp- 04:39
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F5YZ43WuDPQqvHGFL7TyJe1_doc.png?alt=media&token=86188c89-e495-43ac-8dec-c6d477aacd4f
Description- Navigate to the "Security" tab.

Title- select API
Timestamp- 04:41
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F27RyU3TmmWBHusr4YYQthY_doc.png?alt=media&token=2e9d6e56-b0ec-4ba1-854d-ce464d87059b
Description- Go to the "API" section.

Title- Select "Custom server"
Timestamp- 04:43
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F4357P6kYWqXxC42LMfEHUC_doc.png?alt=media&token=d3233fce-ad13-44ff-a368-8c3de6a56447
Description- Select the "Custom server" option, oor Default if you haven't configured any custom server.

Title- Open Metadata URL
Timestamp- 04:49
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F2cdxDsNjPWLxTY1gtSXHJP_doc.png?alt=media&token=3d82ad7a-5194-40a7-9813-885fd67198db
Description- open this metadata URL in new tab,

Title- Find the identity provider
Timestamp- 04:52
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FowWLLa4BsxPsrVtaRwFvEg_doc.png?alt=media&token=d663430c-7675-4836-b0d1-0262d92a3126
Description- Here you will find the identity provider information.

Title- Authorization url
Timestamp- 04:55
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FgjauWqWN6oMvekyHe7s5x1_doc.png?alt=media&token=51699942-7a6e-48e7-9075-2700d8e8f59e
Description- like authorization url,

Title- Token Url
Timestamp- 04:58
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F1A6yDsNkPk9qFSMSKUBd2D_doc.png?alt=media&token=86e1fcac-eca8-4b4d-81bf-cbb24434503d
Description- token Url and so on

Title- Select "Enter Logout Url"
Timestamp- 05:01
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fjr2mnzDPSfow6G8ysAxdY1_doc.png?alt=media&token=dfa471de-cca7-4cc0-b33a-a4e210ffb932
Description- Come back to wavemaker studio and give the required identity provider information. For now lets leave logout url empty.

Title- Create Application in Okta
Timestamp- 05:09
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FbKzpiprXWdcJf72PgJaMx3_doc.png?alt=media&token=813bd59c-6531-479e-96ca-cdd16a2d9600
Description- in step 2 , you need to create an application in okta

Title- Switch to Okta
Timestamp- 05:13
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FnF9Tayuzdngm5eUrMXTGYT_doc.png?alt=media&token=6d392c80-a6dc-4c4d-93ad-765b51aed6b7
Description- Navigate to okta

Title- Click "Applications"
Timestamp- 05:15
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FiGo57Ni9M3CPfmNb2dVKJj_doc.png?alt=media&token=c1081a37-af13-4cd9-8b2f-9106cc9a726f
Description- Goto Applications section , here you will see options to create, edit or delete applications.

Title- Select "Create App Integration"
Timestamp- 05:22
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FphCAwuLC1YARgpYeoJVmQp_doc.png?alt=media&token=75b7d775-fc85-4f38-8402-aedc8cd8a193
Description- Start creating a new app integration by clicking on the "Create App Integration" button.

Title- App Integration
Timestamp- 05:27
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FrxwrDMRoDYZpRjBLMFyvPd_doc.png?alt=media&token=4425ff87-6784-4d40-a7be-58a80266c3d1
Description- Select "OIDC - OpenID Connect" as the integration type for the app.

Title- Sign-in-method
Timestamp- 05:32
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fr8pmgn1sem2brDnU842F1D_doc.png?alt=media&token=02cae64c-bba6-4e04-b76e-f3609b757050
Description- Sign-in method selection step.

Title- Application type
Timestamp- 05:33
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FdqPAhmTygqzu72UPt7UnsX_doc.png?alt=media&token=9bb6f51d-e158-4bc0-a4cc-406e13d70048
Description- Choose "Web Application" as the application type from the provided options.

Title- Web application
Timestamp- 05:37
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F4QNu8is7oHycDHSAMmo9W4_doc.png?alt=media&token=8bdde658-f0e8-4e16-a627-57d2103571cd
Description- Web application type selected.

Title- Proceed further
Timestamp- 05:38
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FiNN5aZodoEY2vk2tQkjiqZ_doc.png?alt=media&token=b965687f-647b-4688-baeb-b66b06fdf9d6
Description- Proceed to the next step.

Title- New web app integration
Timestamp- 05:41
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F9FrFwinxADkuDRU4mFyhY8_doc.png?alt=media&token=cc47d158-490f-4f51-b017-364742f09ae2
Description- Select the specific web app from the list by clicking on its name.

Title- App Integration name
Timestamp- 05:49
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FsE4MTQtniBCdHEyj1P9idN_doc.png?alt=media&token=a4b17375-127e-4255-9ec2-91c86e3d72a8
Description- Enter the app integration name

Title- Sign-in redirect URIs
Timestamp- 05:51
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fx8ckcoixCsuDQZiK53YoTt_doc.png?alt=media&token=f1cc1fe6-8236-4c79-9612-2a9edaef0c8e
Description- Here you need to give sign-in URL , that will come from the wavemaker application

Title- Configuring in WaveMaker
Timestamp- 05:56
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Ft4wvwxeCziM5q7RmqBuVEt_doc.png?alt=media&token=9e964991-a824-48db-99b9-74329f279519
Description- switch back to the wavemaker studio

Title- Go to security
Timestamp- 05:59
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FdeUZ223thjUeTRq3zbhTrz_doc.png?alt=media&token=8d6033d7-face-4f4b-afe8-55cbac1ad74c
Description- here in step 2 you see an redirect URL , this has to given in okta. copy this url.

Title- Copy sign-in redirect URIs
Timestamp- 06:05
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FajWYWKuf8qN9QSds3AquND_doc.png?alt=media&token=1924235e-6ac4-4098-9fdc-1d15fd4cd912
Description- paste the copied URL here as sign-in URL.

Title- Next step
Timestamp- 06:13
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F22zSwEG77eAxSpqMnJPoXX_doc.png?alt=media&token=51d01137-3fb9-4d49-955e-b9fdf71a01da
Description- Proceed to the next step in Okta app integration.

Title- Assignments
Timestamp- 06:13
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F8rZ5m62Lr2xRxvPREi5UJ3_doc.png?alt=media&token=197e01aa-87f2-4999-baac-e9acdb984919
Description- In the Assignments, you can assign this integration to either few users or groups or you can assign this to everyone.

Title- Controlled access
Timestamp- 06:20
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F7LTZo1ewjryp2aLZarTSjn_doc.png?alt=media&token=df98af24-3099-4982-a296-09ef68a72521
Description- For this example, choose allow everyone, and hit Save.

Title- Client Credentials
Timestamp- 06:24
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FfjX6HFnrymdphVvNHzoRPM_doc.png?alt=media&token=a99b8ea3-395d-44b3-9729-11a1ac21cb73
Description- After saving the integration, from the General section, we will get the client ID and client secret.

Title- App Integration - Client ID
Timestamp- 06:31
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F2Mk9xhiMgJL82bk5UJJjHX_doc.png?alt=media&token=fc3b39e7-1219-4b1e-bba0-e9371b4b04f1
Description- Client ID is a public unique ID to identify the Relying Party application,

Title- Client Secrets
Timestamp- 06:36
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fpb44fj36iDyQ7R4euv4NYy_doc.png?alt=media&token=925918cb-b3f9-49b5-b4bd-7a8cdf8c670c
Description- and the Client Secret is the confidential Identifier which is used for requesting the ID token.

Title- Configuring in WaveMaker - client ID
Timestamp- 06:42
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FeECgWASKV8SbEdfkJUjrMG_doc.png?alt=media&token=59f98d34-9f59-44d1-a60d-1823cef01aa9
Description- in the Wavemaker application we need to give these information from okta.

Title- Client ID in okta
Timestamp- 06:47
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F1perhdsDUkusapL5zbdesn_doc.png?alt=media&token=eb2955b6-409f-4bc0-9366-f58e4a467383
Description- Copy the client ID

Title- Configuring in WaveMaker Provide Client ID
Timestamp- 06:49
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fq9jxD9sn7kf4ZaQgmVpdRM_doc.png?alt=media&token=cb1c0aa7-818e-48d1-b7af-d96cb5e0a436
Description- paste here in client ID field.

Title- Copy to clipboard
Timestamp- 06:52
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FdtZSf4QmCko9cN9QzW7nm6_doc.png?alt=media&token=b6d5764b-45b9-4923-9658-4a3380d69011
Description- Copy the client secret

Title- Configuring in WaveMaker - Client Secret
Timestamp- 06:54
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FsUtNK5FVUJuRuBaEcknRZb_doc.png?alt=media&token=aff13445-6bc6-45fb-99fc-56faeb37e91e
Description- paste here

Title- Configuring in WaveMaker - Scopes
Timestamp- 06:56
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fx5pGLXnZHhTeJKKUgudChH_doc.png?alt=media&token=74f0406f-1043-437e-8c05-a21f68998cbe
Description- A scope could be 'profile', which grants access to basic user information, or 'email', which allows access to the user's email address.

Title- Provide "email"
Timestamp- 07:05
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FvsRChmXcepHySSPBZXzwKQ_doc.png?alt=media&token=deb4358b-0716-4864-81ff-6f009690c072
Description- provide email.

Title- Fill "email"
Timestamp- 07:07
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F7bPL71hfxCVJr2w5BFMG11_doc.png?alt=media&token=24faf33c-ec49-4bc9-9e65-b1d23dc866c5
Description- User attributes are specific pieces of information associated with a user's account, such as name, email address, or role, which are utilized for personalization, authentication, and access control in applications. As we want to access user by their email , lets fill this with email.

Title- Role Mapping
Timestamp- 07:25
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FrSEiyHbSW4jzZpaaCPqucQ_doc.png?alt=media&token=11427ea7-3c66-463c-aeee-fef711522837
Description- Step 4, Role Mapping, you can configure roles here.

Title- Fill "Select ProviderOpenIdDatabase"
Timestamp- 07:29
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FfNgT7h665xGfyHnWBQUpEq_doc.png?alt=media&token=609de1fc-9dd4-47c8-b7e3-3a9bbfc21ab7
Description- after enabling select the role provider

Title- Select User Role Provider
Timestamp- 07:32
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fv3nzm8Q5dgbe3NGDfAbJvd_doc.png?alt=media&token=191ab4f9-bd2c-4abf-b6a9-22aa4dd99be3
Description- if you choose an option for role provider as openid , you have to specify the attribute key in which the roles would be returned. Suppose your OpenID Identity Provider sends user roles using the attribute key 'role'.

Title- Role Attribute
Timestamp- 07:46
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F5QjRuUNo9vEonJRVC53PLb_doc.png?alt=media&token=efbffd0a-4957-42ba-a806-c31db545c31a
Description- In this case, you should specify 'role' in the role provider configuration of your application. Now, WaveMaker knows that it should look for user roles under the 'role' attribute in the OpenID response." In the OpenID response, under the role attribute, you might find values like admin, user, or manager. WaveMaker will use these values to determine the roles assigned to the user within the application.

Title- Database as your role provider
Timestamp- 08:11
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FeD7PssUfYEuqr8uoC9jvNu_doc.png?alt=media&token=3629f7ce-36b9-4761-9649-f7a2513a0f77
Description- If you opt for a database as your role provider, it's essential to have a database within your application. This database must include a role table where both users and roles are defined. The users in this table should align with those in your Identity Provider (IDP). The role assignments can be managed directly within this database.

Title- Save your open ID configurations
Timestamp- 08:32
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FeDEA7qw3Ru8GxxSbiMec6a_doc.png?alt=media&token=44a88531-6403-40a0-a862-9a0df5ee63a6
Description- For now you can skip role mapping , and save your open ID configurations.

Title- Successfully save security changes
Timestamp- 08:37
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fcsk872oVocoeefa5wsxLRu_doc.png?alt=media&token=33ffd2f0-71e3-4876-af73-34e1e176e416
Description- Click the selected option

Title- Preview
Timestamp- 08:39
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F7Ub918tBqUfXS3bNqYcx3D_doc.png?alt=media&token=4ff231bc-60d7-48ab-9096-caa6ea297cb2
Description- preview the application.

Title- Switch to Okta Login page
Timestamp- 08:42
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F5V8bmxLqN77P6EVoe77YbU_doc.png?alt=media&token=249f8893-55b6-4000-97b2-f8fc82d69ea7
Description- you will redirect to the okta login page. Give your okta credintials.

Title- Click "Sign In"
Timestamp- 08:47
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FqQt4eXTgHyTYWJYcnLpGKt_doc.png?alt=media&token=268db55d-0690-4d97-857c-533aeb9b9e3d
Description- Click on sign in

Title- Successfully logged into your application
Timestamp- 08:49
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FiD5gZ1k4jiZ3sFzynmUk6y_doc.png?alt=media&token=2ff2c9b3-b163-4288-b06a-b76a5d775ad5
Description- Great ! you have successfully loged into your application. As a result you see main page here. with this you have learnt login to application with open ID. Lets see how to configure sign-out flow

Title- SLO - Single Logout
Timestamp- 09:04
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F1oFAaanFAYWu6zVjD3FSR6_doc.png?alt=media&token=fff01ea1-b3d8-487d-9128-8d1fb3884644
Description- Single Logout (S.L.O) is a feature that makes it easy for users to logout from applications. With just one action, they can log out from both their I D P session and a chosen app, ensuring a quick and convenient sign-out process. lets see how to configure for your application.

Title- Copy the application run url
Timestamp- 09:23
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F7aN3m7ueLeWKxTcRN2XVKr_doc.png?alt=media&token=390c71a5-733d-4560-b58f-3e7542363b26
Description- Copy the application run url till master

Title- Switch to Okta Admin
Timestamp- 09:26
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F8btk6PLzzrqoXQnMY78irj_doc.png?alt=media&token=e8c0f594-acef-4d07-bc41-7ecc77689baa
Description- goto okta

Title- Select "Applications"
Timestamp- 09:28
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FkWDPnshUZLZsYrBbEKZwBi_doc.png?alt=media&token=222c3e83-f9ee-4e22-8dec-23315b4caa9a
Description- Head to the applications section.

Title- Select "openid_demo"
Timestamp- 09:31
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F8vkRUkJ5Pmig9QesxCuBmv_doc.png?alt=media&token=b84f891e-f11c-4683-a25f-50e6608678bd
Description- Open the application you have created

Title- Edit general settings
Timestamp- 09:34
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FhdZDvbfWWdbzAGyJutK28k_doc.png?alt=media&token=e3238c5f-e510-4f68-a4ec-964c5ac6f9a8
Description- Edit the general settings.

Title- Add URI
Timestamp- 09:36
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F4JTsbDYKxHuiTfczSF8rEG_doc.png?alt=media&token=2ff1502c-8a02-41df-93f6-b28961e937c1
Description- you need to add sign out redirect url.

Title- Paste application run url
Timestamp- 09:39
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fbxe6yDQfTB8F5M7ynHHTd7_doc.png?alt=media&token=5315bf4c-eab9-4f3a-b5d5-ca4e5b827c93
Description- Paste the copied application run url here

Title- Save the changes
Timestamp- 09:42
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2F22qyXGxHZT3rYT2aZDYYqH_doc.png?alt=media&token=2ced0c73-6583-4e9f-abe3-06a96fc230ea
Description- Save the changes.

Title- Switch to WaveMaker Studio
Timestamp- 09:44
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fxvzj4sMudeiCKbYxsjUhkw_doc.png?alt=media&token=f65c3488-8b37-40b2-bed7-4f26ec2772d6
Description- Switch to wavemaker studio

Title- Go to Security
Timestamp- 09:47
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FgBBDzTJF7FgKF9Qa41uuYn_doc.png?alt=media&token=8b2a87ff-dd21-4571-a233-39ed143b4e0d
Description- Goto security tab

Title- Select "Authentication & Authorization"
Timestamp- 09:49
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fd5WsuswhTSppbPvbiURGpu_doc.png?alt=media&token=f2996f81-13a9-4d51-a779-f93278399662
Description- Navigate to "Authentication & Authorization" section.

Title- Enter Logout Url
Timestamp- 09:52
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FogmKqKs7upWygjke3pbfWH_doc.png?alt=media&token=89718590-d159-4d61-86a9-cb72a6c13937
Description- you need to provide logout url from the okta well-known url as like previously configured

Title- Logout URL
Timestamp- 09:58
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FhTFfKo4jSJP9PVCWNAqLMU_doc.png?alt=media&token=d2b4fa97-a361-454c-a29a-12b4c8a9f2e5
Description- copy this logout url

Title- Paste Logout URL
Timestamp- 10:01
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fds2TYB5wQvnESvUeoonNsR_doc.png?alt=media&token=e894ac7b-60e3-4a64-a021-2e487c945916
Description- paste here

Title- Save the security changes
Timestamp- 10:03
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FwkCNnRkpVvVi9ffobEk6qf_doc.png?alt=media&token=fadd0157-c86a-4946-a268-6ed97534be0a
Description- save the configuration

Title- Preview the app
Timestamp- 10:05
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2Fh6iZi9ngqX1Ms71jgp3icw_doc.png?alt=media&token=096cc63e-90ea-4d4d-a928-4fef28d9c3b3
Description- preview the application

Title- Land to main page
Timestamp- 10:07
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FeuUFGjHNiRPzKucRYpH8XP_doc.png?alt=media&token=e219e9d3-7c98-4e35-88c0-00749200d1fa
Description- After login you will land to main page.

Title- Sign out application
Timestamp- 10:10
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FrgTjf79dLTMgrQ8Khzh1xP_doc.png?alt=media&token=dd3bb90e-a6d7-4f51-97b4-917855295f53
Description- click on the logout , this will sign out application as well as IDP provider.

Title- Okta Login page
Timestamp- 10:16
Thumbnail- https://static.guidde.com/v0/qg%2FSaNn6SpiQ3PEKIPzYoYXcWnwu5J2%2F3qHVeAJa8RmUbvH9JAizPN%2FiVug6Y8cqUk9U8z8eYhzht_doc.png?alt=media&token=db997dbf-ec64-44b8-84d7-e6f003e63e23
Description- You will be taken to the Okta login page.
