---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Mobile App Security" }
Chapter:  { Name: "Cross-Origin Resource Sharing(CORS)" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/nBNkMAKatJxkFLbceGC4yw }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=3A1E57C456 }
---

Title- Cross-Origin Resource Sharing(CORS)
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FhiB7PdKtbASS4Ywx6WYyzw_cover.png?alt=media&token=6dcce726-3f7d-4814-8ea2-8874147ebac2
Description- This tutorial is a continuation of the topic of safeguards, and in previous tutorials, we covered XSS and SQL injection. In this, we will discuss about CORS.

Title- Introduction to Cross-Origin Resource Sharing (CORS)
Timestamp- 00:11
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FdYu4VzpC3gmKcQtXK1qZ5e_doc.png?alt=media&token=f4ab3e7f-47b0-4f82-9787-1ec1b3b997b1
Description- CORS, an acronym for Cross-Origin Resource Sharing, represents a critical security measure implemented by web browsers. It prohibits applications hosted on one domain from accessing resources of applications hosted on a different domain, a restriction enforced by default. This preventative action is commonly referred to as CORS blocking.

Title- Understanding Why CORS Configuration Is Required
Timestamp- 00:34
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FnoZFY3K6tzGc5dv6ybiQja_doc.png?alt=media&token=de7c3520-8b5f-45c9-99a2-e2f562cedb7e
Description- However, if your application needs to share its resources with another application on a different domain, you must configure CORS initially. This configuration allows your application to inform the browser that a specific domain is permitted to access certain designated resources of your application. Next, we will explore how to set up CORS in a WaveMaker mobile application.

Title- Example Scenario: Cross-Domain Access Between Two Applications
Timestamp- 00:57
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FgZiGowzHQ3c7XPsdjLfSYi_doc.png?alt=media&token=d934d7af-1193-4cfb-b192-1d2d517c177a
Description- To clearly understand CORS, consider two WaveMaker applications: Application 1, hosted on 'cloud.wavemakeronline.com', and Application 2 on 'wavemakeronline.com'. Application 1 needs to access Department data from Application 2. Due to their hosting on different domains, CORS must be configured on Application 2 to allow this data access by Application 1.

Title- Accessing Department Data Using a REST API
Timestamp- 01:23
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2Fr7bnvcjneEACfEqKmBRBWG_doc.png?alt=media&token=9a892aa8-4087-4d75-959d-0e6c27f8f76a
Description- Application 1 requires access to the department data provided by Application 2. To achieve this, the REST API used in Application 1 has been copied from the department endpoint of Application 2.

Title- Host Application 1 Using AppChef
Timestamp- 01:36
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F32ejaxupKfbvsiYKsTUC4w_doc.png?alt=media&token=071a16f2-d805-4494-8d86-6bc378813405
Description- To host application 1 on the cloud, open AppChef. AppChef builds app installers, including APK and IPA, using a ReactNative zip of the application, which can be exported from the WaveMaker Studio. The generated APK or IPA can be uploaded to the Play Store and App Store for distribution. Install APK or IPA on your device.

Title- Open Application 2 in WaveMaker Studio
Timestamp- 02:03
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F21a45r7QZzMGiu7X7i3tqW_doc.png?alt=media&token=297a0c7f-2edf-4236-8ae8-24beb689e0ed
Description- Open Application 2, which is hosted on 'wavemakeronline.com', in WaveMaker Studio to configure CORS settings for this application.

Title- Navigate to the APIs Section
Timestamp- 02:12
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FuvczLCmAev33ephFG4yJTp_doc.png?alt=media&token=b555291a-295c-4b93-affc-b0db5a80954a
Description- And navigate to API's tab.

Title- Select the HR Database API
Timestamp- 02:15
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FrPKHjBGJTMeFfzZjF9JfVS_doc.png?alt=media&token=ad72e798-e713-476d-8eee-17a2cff0afd8
Description- In API's tab, here we select hrdb because Departments data is present in HR database.

Title- Select the Department Entity API
Timestamp- 02:23
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FwEYr13wjPdVEGkKJbvnKne_doc.png?alt=media&token=04f64ec0-273f-47a1-800f-12a88c3bc569
Description- Here select Department Entity.

Title- View the Departments Data API Endpoint
Timestamp- 02:26
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F4tbBma3TKJndT1grwtbZGH_doc.png?alt=media&token=25339ec5-7543-48b9-98e5-c92f710a4a28
Description- This is the Departments data API where the other application hosting on cloud dot wavemakeronline dot com is requesting for.

Title- Note the API Endpoint Used by Application 1
Timestamp- 02:34
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FhiQcEtpw9fbSJZiqgb8jVV_doc.png?alt=media&token=4afea95b-d895-40a3-bb9d-6567ea7d32bd
Description- Now, note the endpoint of this department's API. This is the same API that is being utilised in application 1.

Title- Open the Application Settings Panel
Timestamp- 02:44
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F3RdYsd7rUhD1GYtt987MvG_doc.png?alt=media&token=03c0acf5-110e-40b8-af10-ae44e4fdb840
Description- After that, go to settings to configure security.

Title- Navigate to the Safeguards Section
Timestamp- 02:48
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F82hFWTUSvKpr8FwHopDpjF_doc.png?alt=media&token=117a6df1-3b6e-4399-8ce7-ed97f59ad454
Description- Now navigate to the "Safeguards" section.

Title- View the CORS Configuration Settings
Timestamp- 02:52
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FurPBNrGhWVQebVXNA4gM1T_doc.png?alt=media&token=5aacbc32-5746-4e92-8536-31f1fcb393dd
Description- In safeguards section, this is the CORS configuration settings.

Title- Enable CORS for the Application
Timestamp- 02:56
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F16rPzNhMZ92H3WvJZj33Jc_doc.png?alt=media&token=ab1f2667-a1e1-4e23-a7d5-012478dd45d5
Description- Enable this toggle button, to enable the CORS in your application.

Title- View the Additional CORS Configuration Fields
Timestamp- 03:02
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F91Dte3j3FQ9bqTEdZzib83_doc.png?alt=media&token=ffc50825-faee-4b8e-a918-69ddc95f148e
Description- Once the CORS is enabled, we will get some fields that need to be configured.

Title- Configure the Allow Credentials Option
Timestamp- 03:07
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F4Sd4gKt1jDysjx913wxeqQ_doc.png?alt=media&token=f64bb6d7-af54-4270-a7ea-f862fd467946
Description- If allow credentials is enabled, then it means cookies can be included on requests between applications hosted on different domains. Enable or disable this allow credentials based on your requirement in your application.

Title- Configure the Max Age (Cache Duration) Setting
Timestamp- 03:21
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F5D2SJQYf75QQ9gFGfGTQbF_doc.png?alt=media&token=43f001ac-2cc0-4778-9f0f-f26bac86c7f4
Description- This field specifies, how much time the result of the request made to other application has to be cached. After this time completes the result of request will be removed from cache.

Title- Understand Default Path Entries for CORS
Timestamp- 03:33
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FryAHW8n3tdfTcLnjH1j8dV_doc.png?alt=media&token=aeb9550d-6599-46ba-8c08-afe63a0dbaef
Description- In this path Entries field, there will be a default record with name as "root" and path as "slash star star", allowed origins as "star". This represents all the API's or resources in your application can be accessed by all the domains. But if you want to make only specified API's or resources be accessible to only specified domain, we can edit this path and allowed origins.

Title- Add the Specific API Endpoint Path
Timestamp- 03:56
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FjxHP6DU4B7M9HGW95xrjy1_doc.png?alt=media&token=be14e11a-772b-4b77-aab6-64e857ad87cc
Description- In our case we will paste the API end point of Departments data which we noted earlier.

Title- Configure the Allowed Origin Domain
Timestamp- 04:02
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F8ZFYmqYmKGAk1HXga8fJyg_doc.png?alt=media&token=3ec3ef0a-c81c-4c63-84c1-5672b8e20d41
Description- And in the allowed origin field, we fill in the cloud dot wavemakeronline dot com domain, as the application 1, which requests Departments data, is hosted on cloud dot wavemakeronline dot com.

Title- Add Additional Path Entries if Required
Timestamp- 04:16
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FaGTZwmFEEEyD3CfPpVL8gf_doc.png?alt=media&token=03919a56-7ad7-4b9b-8958-e960007676b5
Description- If you want to add another domain who want to access other resource in this application, then we can add that other API endpoint and domain here and name can be anything, and now click the plus icon to add this new record in path Entries filed. Like this you can add as many records you want to the path Entries field.

Title- Review the Configured CORS Path Entries
Timestamp- 04:35
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F72c8SLoxYTCh4XvNaVf6YE_doc.png?alt=media&token=f64d484e-a421-4425-9c50-c8aba82b1f32
Description- Review the configured CORS path entries to ensure all the required API endpoints and allowed origin domains are correctly set.

Title- Save the CORS Configuration Settings
Timestamp- 04:38
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F7VgFw7dozSFzAWdqWFbhdZ_doc.png?alt=media&token=157c6b70-bd17-487d-b1f1-405efde074b3
Description- After your CORS configuration changes are done, Click on the "Save" button.

Title- Open Application 1 Hosted on the Cloud
Timestamp- 04:43
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F6WaCKDdq7XBcxnjKZCDL2y_doc.png?alt=media&token=0bd0895d-c51e-407e-8f3d-b42e06cb67d6
Description- In Wavemaker, API's are hosted when the Wavemaker application is running. So, click on the "Preview" button to run the application, thus Department API will be hosted. Navigate to application 1 which is hosting on "cloud dot wavemakeronline dot com".

Title- Verify Data Access from the External Application
Timestamp- 04:50
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2F7Eesjitx917pjTg2mry7Vi_doc.png?alt=media&token=8248a137-b31a-4cd3-a899-5fe053ea4d1a
Description- Now, try to access the app that is installed on your device. As you can see, the Department's data is received. Because we configured CORS in the application that hosts this department's data API.

Title- Summary of CORS Configuration in WaveMaker
Timestamp- 05:04
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FnBNkMAKatJxkFLbceGC4yw%2FbGyyhdeF79zXygoWkKHGxa_doc.png?alt=media&token=21399379-e5ec-4fcb-8a18-48b4566145bd
Description- In this tutorial, we discussed about CORS and about steps to configure CORS in a Wavemaker mobile application.
