---
Category: { Name: "Walkthrough" }
Module: { Name: "Workspace" }
Chapter: { Name: "Security Configurator" }
GuiddeUrl: https://embed.app.guidde.com/playbooks/fuAUQXoo4xSoZ8Nuo5VbD2
AcademyUrl: https://academy.wavemaker.ai/Walkthrough?wm=4D1920DAA4
---

Title- Security Workspace Walkthrough
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FcTURj6dAwGA4797p6BUn7L_doc.png?alt=media&token=05f3ac4a-3c59-41a9-9ea5-9ad8ca503598
Description- In this video we are walking you through the Security Configuration Workspace. We will go through each and every security configuration in details and where and how it is done.

Title- Select Security Section
Timestamp- 00:10
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FbVfwY8dw7QBQuF7JZTurn6_doc.png?alt=media&token=87ead487-3841-4851-ad53-e5739703f71d
Description- You will learn how to configure key security settings to ensure proper access control and system safeguards. To access the main security configuration workspace click on the settings icon in the left nav.

Title- Access Security Panel
Timestamp- 00:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2Fp3KJePS7mnEpa5JBS1HoUB_doc.png?alt=media&token=55b49b5f-9dde-4c86-a276-3c2503999988
Description- Click the Security tab to open the security configuration options available in the workspace. There are two tabs here, General and Authentication and Authorisation. In general are present the configuration of SSL, Safeguards and Trust store.

Title- Turn on SSL
Timestamp- 00:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FegMxEigHE2fe1AvUsewh4n_doc.png?alt=media&token=79c4070e-259d-4741-ab05-c698e2b1b2b9
Description- You can turn on Secure Socket Layer (SSL) here and provide your port number to enable secure communications.

Title- The Safeguard Tab
Timestamp- 00:46
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FazFpmWLCHYMJ9i2rcCSL96_doc.png?alt=media&token=529279ff-1ee5-44ac-b267-6b8e3893fb94
Description- Now let's visit the Safeguard tab. Here you can configure XSS, X-Frame, CORS, and Allowed Hosts settings.

Title- XSS Strategy Options
Timestamp- 00:55
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FdmiUFMJJu7iZT4nyui3P1b_doc.png?alt=media&token=f910a0db-db03-4f15-89ed-a6396c6ccce2
Description- XSS or Cross Site Scripting, is a web security vulnerability where an attacker manages to inject malicious JavaScript into a website, and that script runs in the victim's browser as if it were trusted site code. In XSS settings you will find three options, None, Encode, and Whitelist. You can choose based on your requirement and fill in the required details.

Title- XSS Encode Strategy
Timestamp- 01:19
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FjesYFmLss9RgxqLMU4NtA3_doc.png?alt=media&token=f784b94f-bab7-4657-a23b-68ab4492aa02
Description- When you select Encode strategy for XSS, you have three options — Input, Output, or Both — in the Sanitisation layer. Encoding neutralises dangerous special characters into encoded string so that the browser treats them as HTML code, which otherwise could have been part of malicious scripting code.

Title- Select Whitelist Options
Timestamp- 01:38
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F7Hdv4Cddv3KmDGWpVNriYh_doc.png?alt=media&token=1afb0231-aaae-4693-917c-58b521d42a1a
Description- Whitelist validation is allowing only known good-input, and rejecting everything else. When the strategy is selected as whitelist, you can choose the policy to be manual or imported. And then you have all the Tag rules options to choose from.

Title- x-Frame Options
Timestamp- 01:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FgrR6v8Faq3YVPh3kmy5RaF_doc.png?alt=media&token=7efbb4a1-f424-4e1f-b782-b722f317413b
Description- X-Frame-Options tells a browser whether your webpage is allowed to be embedded inside an iframe on another site. Its main purpose is to prevent clickjacking attacks. X-Frame configuration options are Deny, Same-Origin, or Allow From. If you choose Same Origin, only URLs from your domain will be allowed. And if you choose Allow From, it'll let you enter the domains that you want to allow from.

Title- CORS Settings
Timestamp- 02:24
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FqLjpbqF1RJBmiz34E8VoXs_doc.png?alt=media&token=186813d7-dc3b-40aa-a116-f6e14d880583
Description- Let's move on to the Cross Origin Resource Sharing (CORS) configuration. If we turn on the Allow Credentials toggle, it allows users to include credentials like cookies and auth data to be sent with requests. We can also configure and set path entries.

Title- Allowed Host Names
Timestamp- 02:40
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F7LqyXC7eA1X3btZ4WNPPbU_doc.png?alt=media&token=4cd03214-d8d8-41fe-b4e4-3c0accb4ddfd
Description- This takes comma separated domains and allows them. The default is to allow any hostname.

Title- Truststore Tab
Timestamp- 02:46
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FfvnHyvCx8Ltw4yf66MxYoV_doc.png?alt=media&token=40ee083e-fb24-4d05-a50c-5f252a6c4be6
Description- Now, let's navigate to Trust store configurations. This is where we configure trusted certificates used to validate server certificates for external API calls.

Title- Configure Truststore Type
Timestamp- 02:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FcByC42U3z3VZxWkAjBK44i_doc.png?alt=media&token=0c923ced-ec92-4a01-b933-45e5d993d59f
Description- The first thing to do here is set the type — 4 options: Disable, System Trust store, Custom Trust store, and Both. System trust store uses the default Java trust store, the custom trust store uses the provided custom trust store, and the fourth option is Both.

Title- System Truststore
Timestamp- 03:17
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FurPPEeVmxpngbXSHLJ9V7S_doc.png?alt=media&token=0b5d8588-1f17-48b7-b1c7-d8303a3fc36f
Description- When we select "System Trust store", we need to choose the App Trust store file type. And based on what we select, we have to upload the respective file and provide the Trust store password.

Title- Trust Store File Types
Timestamp- 03:29
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FmzPJaMBTPtpcAJaZsvCszT_doc.png?alt=media&token=e1d54890-e887-41a6-a043-1574e44b03ff
Description- The file types allowed for upload are JKS, PKCS-12, and JC-E-K-S.

Title- mTLS Configuration
Timestamp- 03:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F8EreAC734qrKy2B1o93yue_doc.png?alt=media&token=739deff4-b198-4a70-9f08-3c85ad17c0af
Description- Mutual TLS configuration is a setup where both sides of a connection authenticate each other using TLS certificates. The server validates the client and the client validates the server. So let us see what we have in store here in Mutual TLS.

Title- Turn on mTLS
Timestamp- 03:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FqaecBpN2iZ5LkGEMzvpHrS_doc.png?alt=media&token=4bb29d0f-d512-4446-bae3-e0eafa31412c
Description- When mTLS is turned on, we have a bunch of keystore values configuration similar to Trust store configuration. We first chose the keystore file type and then upload the respective file and then provide the password. And here as well, the file types are JKS, PKCS-12, and JC-E-K-S.

Title- Truststore Hostname Verification
Timestamp- 04:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F1rLiD25av9rxRJep42V9oG_doc.png?alt=media&token=d2b89e0a-591f-47e2-a698-c92a5ce5d29c
Description- Truststore hostname verification is a TLS security check that ensures the server you connected to is actually the server you intended to connect to, not just any server with a valid certificate. In this last section of the Trust store configuration tab, we enable or disable just that. With this, we have visited all the possible configuration of the General tab.

Title- Authentication and Authorisation Tab
Timestamp- 04:37
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2Ff9JtThARjYWsDyYfJS1fcb_doc.png?alt=media&token=8d0f5ddb-b799-4450-b671-ce38b165a273
Description- Let us move to the next tab, that is, Authentication and Authorisation. By default we see that Authentication is turned off. A warning message makes it abundantly clear. This also means that our application needs no sign in and anybody can just hit the URL and use the application.

Title- Enabling Authentication
Timestamp- 04:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2Fb6vFPbmdXVdm3buLRjY4oQ_doc.png?alt=media&token=0d65b994-ffff-4778-a915-226fe8537a0f
Description- Let us enable authentication. As soon as we do that, we see a host of configuration settings open up. This enablement also means that any user who tried to access the application needs to authenticate himself with some sort of credentials like username and password.

Title- Settings of Authentication and Authorisation
Timestamp- 05:17
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F7ok19nj6ytUeFcDr3p84iC_doc.png?alt=media&token=dc9b147c-0b95-40a4-bd2b-aaa9321a5da9
Description- Among the settings that were exposed we see settings for Authentication and Authorisation. And there is a message that says, "No Security Providers Available. Click here to add".

Title- Security Providers
Timestamp- 05:29
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FvcuTMVMppxvHBm2uhKCYbg_doc.png?alt=media&token=43e3a6e1-92d2-4659-a77f-195647389e8c
Description- We can either use that message or click the blue plus button besides the Security providers tab. This action introduces the select dropdown that has the list of Security providers to choose from.

Title- Select Security Provider
Timestamp- 05:42
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F1BZF8ZykNy5LQVsk317QmT_doc.png?alt=media&token=82cacb5d-2a83-40cc-a24d-6fdcc805dea9
Description- The options provided in the dropdown are Demo, Database, LDAP, Active Directory, CAS, SAML, Open-ID, Custom, JWS, and Opaque. Let us select each of them one by one and explore the settings provided.

Title- Demo Security Provider
Timestamp- 05:59
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FeWm9T6TkDsHzJGrRQVmndt_doc.png?alt=media&token=56ab2b28-b58d-4fa1-a160-b6da02d74df7
Description- The first option was Demo, and on selecting it, we can see that WaveMaker has created 2 dummy roles — Admin and User — and has provided dummy credentials for the two users to authenticate themselves. This demo provider is just to give a simulation of how Authentication and Authorisation feels like.

Title- Database Security Provider
Timestamp- 06:20
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FimnJQTatRbM4a5a1p8sPy2_doc.png?alt=media&token=49571d98-fa1a-4b93-8919-d28e70bc6ce3
Description- Let us choose Database now. On choosing database as the security provider we see settings that ask for selecting the database that will provide authentications, selecting the user table that holds the authentication credentials for all users, then various columns for the user and the role mapping.

Title- LDAP as Provider
Timestamp- 06:38
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FmZSsJr6rbJ52ix5zPeN277_doc.png?alt=media&token=acf75a01-d891-4d78-89cf-12140f9dca92
Description- Now let us select LDAP. It asks for the LDAP server URL, then Manager Distinguished Name and password. And it also asks for various LDAP specific user fields and role mapping fields, if enabled.

Title- Active Directory
Timestamp- 06:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FhMaGarvxZnRzyd94Mi51Wa_doc.png?alt=media&token=4709ec9e-e881-4f05-879b-cf5e6495dd13
Description- Next, let us go to Active Directory as security provider. We see settings similar to LDAP here — it asks for Active Directory domain and root distinguished name.

Title- AD User and Role Mapping
Timestamp- 07:04
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F2nhbFGrLRPstJRL1aiVdju_doc.png?alt=media&token=a877452b-07a9-4607-90c0-df930e6e1fe4
Description- And in User and Role mapping sections we see Active Directory specific fields.

Title- CAS Configuration
Timestamp- 07:09
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FgFHhWkjVXBtNFKMRjNKGJo_doc.png?alt=media&token=8cc421ec-4424-48c8-9d6a-5130bc0c1056
Description- Now, let us move on to the next provider CAS. It stands for Central Authentication Service, which is a Single Sign-On protocol. The first field is the Server URL, which represents the context path of the CAS server. Next is the Login URL — the login path relative to the server URL. The third field is the Logout URL, which defines where the logout action needs to be invoked. Following that is the Validation URL, where service ticket validation takes place. The Service parameter name configures the request parameter to look for when sending a request to CAS. Finally, the Ticket parameter name configures the request parameter checked when determining whether a CAS ticket has been sent. After all configurations are put in place we can test it with the Test Connection button.

Title- Role Mapping for CAS
Timestamp- 08:27
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F9buEKaJL7hZ9LtcWUSLq2y_doc.png?alt=media&token=e464e405-12ca-4451-a121-2d2aa29eb018
Description- Next is the Role mapping which can be provided either by the CAS server or by a database table.

Title- SAML
Timestamp- 08:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2Fh7pAJmf7NquUYF89MEuZCE_doc.png?alt=media&token=7650626e-7ca1-4a8b-9ccc-d33a89231c86
Description- Next we move on to SAML. SAML is an XML-based open standard used for Single Sign-On and stands for Security Assertion Markup Language. The Metadata URL exposes the Service Provider's SAML metadata which the Identity Provider uses to retrieve configuration details. The Audience URL uniquely identifies the Service Provider and is used by the Identity Provider to ensure the SAML assertion is issued for the intended application. The Single Sign-On URL is the endpoint where the Identity Provider sends the SAML response after successful user authentication. The Single Sign-Out URL is the endpoint the Identity Provider calls to initiate logout and terminate the user's session across systems.

Title- SAML Identity Provider Settings
Timestamp- 09:38
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F2GxxRqTNCW1WV3y4rdY3kT_doc.png?alt=media&token=3ae19fea-bd5a-42dc-83d5-5a5de892d30a
Description- Next section is the Identity Provider settings. This is a toggle between the Identity Provider metadata URL or to upload the metadata file.

Title- Login Configuration
Timestamp- 09:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F1ytETuspMfSoEDUgTr4oHA_doc.png?alt=media&token=ca8d7b96-95ca-42ca-988f-5fab473bc874
Description- Let us now visit the Login Configuration section. We can configure the app's login behavior by choosing Page or Dialog. Select Page to handle login on a dedicated page, where users are always redirected on app load. Select Dialog to prompt login through a dialog.

Title- Session Timeout Login
Timestamp- 10:04
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F8xMF2GbH2bmwsycdPWYta5_doc.png?alt=media&token=84b657b5-3f3f-4ac3-9a02-a38a2ab12379
Description- The same configuration applies for the case when session times out.

Title- Session Timeout Time
Timestamp- 10:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2Fn3URY2tEWkrmoDsBp5gg5n_doc.png?alt=media&token=0c608679-b3eb-470d-a09e-5fef6939d325
Description- The next field is the session timeout, where it takes a number in minutes.

Title- Cookie Max Age
Timestamp- 10:13
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2Fvusx8eXiSGQiR9AcZNXATe_doc.png?alt=media&token=ac8e648a-cf44-4403-92aa-e5e43f2373de
Description- The following field is Cookie Max Age. This field also takes a number in minutes. A positive value is the time in minutes till when the cookie persists after browser closes. A negative value means cookie is removed on browser close.

Title- Max Concurrent Sessions
Timestamp- 10:28
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FfbicN4UKnmd2jx34qhSf4S_doc.png?alt=media&token=d285eb9b-79c5-4c46-9ac1-f5b9302c5b9d
Description- The next field is for Maximum Concurrent Sessions by a user. When the maximum session limit is reached, the least recently used session is expired. Setting the value to -1 makes it no limit for number of sessions, or to a positive integer to limit them.

Title- Session Persistence
Timestamp- 10:44
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F183nwnDjA18tQhPTpx76mY_doc.png?alt=media&token=93bacc43-80d5-4268-8db0-a0b1c2a3ab56
Description- The next configuration section is Session Persistence. The types allowed are In Memory, and various database types and their credentials.

Title- CSRF Settings
Timestamp- 10:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FprdhqVsFwd7zUxo8syBp2C_doc.png?alt=media&token=17bc9bc3-8330-4e0f-bbfb-aa1e06cf3757
Description- The last tab under Authentication is CSRF or Cross-Site Request Forgery. CSRF is a security attack where a malicious website tricks a logged-in user's browser into sending an unauthorized request to a trusted website. Here the form asks for the token name.

Title- Authorisation Settings
Timestamp- 11:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FeP7Wt6bNi5EF3tr9o6M66Z_doc.png?alt=media&token=eed37b68-a57d-4e66-a93e-6d50b52adb03
Description- The first tab we encounter in Authorisation is App Roles. The UI provides means to add new app roles here and which pages they have access to. The roles that are already there in the service providers are listed here. Based on the roles we can also configure the respective landing page.

Title- Pages Authorisation
Timestamp- 11:30
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F4kWYKTp7FS4DuPJnKe2QAP_doc.png?alt=media&token=361f93b5-babd-49f1-9403-4dd408362797
Description- In Authorisation, the second tab is Pages. This is a list of all the pages in the application, and against each of them is the configurable access level.

Title- Access Level
Timestamp- 11:41
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FtxHDTVDeweJ6X3R8k31vmG_doc.png?alt=media&token=8e3b3f08-226d-445d-8113-a7c307fde594
Description- For example, for the dashboard page, access can be given to either everyone or to only authenticated users. If Authenticated, then we can do multi-selection of user roles.

Title- Services Tab
Timestamp- 11:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F1DZYzGFR9hmZJ9WqSZemiZ_doc.png?alt=media&token=1aa0369f-5490-444c-b7aa-84cc772526de
Description- The Services tab under Authorisation lists all the service providers along with the services, in this case mostly REST endpoints. Each of these endpoints' access level can be configured just like the pages access level that we just saw.

Title- Prefab Authorisations
Timestamp- 12:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2FitQi7zN7ig5XK85jfRizxp_doc.png?alt=media&token=f7cf9878-489f-41dd-8c31-3d830e58bf07
Description- Last but not the least is the Prefab tab. This tab lists all prefabs used in an application. Here also we can configure the access level of each prefab based on the user role if Authenticated.

Title- Summary
Timestamp- 12:22
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FfuAUQXoo4xSoZ8Nuo5VbD2%2F8j7KkRfFKpbn3HJeGtno12_doc.png?alt=media&token=b10280d5-01da-4c26-b474-a94b61009cf3
Description- With this, we conclude this walkthrough video. We hope you are now familiar with the Security Configuration Workspace and can confidently configure application security based on your app's specific security requirements.
