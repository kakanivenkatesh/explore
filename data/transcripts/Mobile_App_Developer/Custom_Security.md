---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Mobile App Security" }
Chapter:  { Name: "Custom Security" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/uEmDpJGHhSSUfyjL19DBka }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=17153EA59D }
---

Title- Custom Security
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FqCxji753dJEHKnDaxj2D9m_cover.png?alt=media&token=95914968-5c3e-4dd2-bc22-fa078a67fc27
Description- In this tutorial, we will learn about the Custom Security in WaveMaker mobile app, which lets us implement our own authentication and authorization logic instead of using built-in providers like LDAP or a database.

Title- Introduction to Custom Security in WaveMaker
Timestamp- 00:13
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FtdqX3LfewRZWGza8FkErw6_doc.png?alt=media&token=6a03066e-5023-4b63-9a82-fe9429ad1c63
Description- So, why do we use this solution? It enables seamless authentication with legacy systems or third-party services. You can enforce detailed business rules to manage access securely and flexibly. And for advanced needs, it supports custom token-based flows like JWT, giving you full control over the login experience.

Title- When to Use Custom Security vs Built-in Security Providers
Timestamp- 00:35
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2Fs5sLaaKdbqbGovoM6JR9EM_doc.png?alt=media&token=a6086c66-6b35-42a4-94a3-430a1c9e4c3d
Description- Choosing between custom and third-party login comes down to control and speed. Use your own system when security is critical or your setup doesn't fit the standard mold. But if time-to-market matters and you're using well-known platforms like OAuth2 or LDAP, third-party providers help you integrate quickly and stay focused on your core business.

Title- Overview of Custom Authentication Using an External API
Timestamp- 00:56
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FryqDsiSu4X5MbDBzBx6vb9_doc.png?alt=media&token=f39ac24e-6c9d-4e63-bca7-c23df34b139c
Description- We will now see how to set up a basic custom security in wavemaker using a web service which is hosted on a server and returns a token on successfull authentication.

Title- Open WaveMaker Studio and Create a New Project
Timestamp- 01:07
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FjfrmpxLaFMjrUPvmtE7v52_doc.png?alt=media&token=e0f49ce3-f9d1-4905-bb9a-bede2cc1d2cf
Description- Let us begin by opening Wavemaker Studio and creating a new project.

Title- Create a Mobile Application Project
Timestamp- 01:12
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2F8Kw99xrB2n58HH9AKyHk4W_doc.png?alt=media&token=9b89eb22-4cce-4034-b56c-0574314f37ba
Description- We are creating a mobile project here that we will use to implement custom security.

Title- Enter the Application Name
Timestamp- 01:18
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FwPA3Pe369Lj5PTFdJiahsx_doc.png?alt=media&token=85223199-1c11-4e49-b142-dc6a133c1477
Description- To continue, enter a name for your custom security project.

Title- Create the Application
Timestamp- 01:22
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2F4WCBgBMgTWUWwFF6rAepnG_doc.png?alt=media&token=05f63c04-b1e9-4a73-87a3-dbfff20c88af
Description- Then continue to create the application.

Title- Understanding Built-in Security Features in WaveMaker
Timestamp- 01:26
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2Fu4v5V71aSmbTqp2y1QGryr_doc.png?alt=media&token=0c946888-8ae3-43d7-a521-5955292e3343
Description- Once the project loads, Wavemaker provides built-in security features. For this tutorial, we'll implement custom security by integrating an external API with a custom-written Java service to handle authentication.

Title- Navigate to the APIs Section in WaveMaker Studio
Timestamp- 01:40
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FpQsZqsWVVZW3AF47nHVxfK_doc.png?alt=media&token=1f9341a7-673e-4f1b-b302-6f79b6ba7d45
Description- Next, we'll navigate to the APIs section in Wavemaker Studio, where we'll import the external API needed for our custom security setup.

Title- Import a New API
Timestamp- 01:50
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2Fvu47XuS9EZyrBi3SQHW36U_doc.png?alt=media&token=781363ad-9d53-43be-8f9c-5344a624a106
Description- In the APIs section, click on Import API.

Title- Select REST as the API Type
Timestamp- 01:54
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FrDBdTACCEq22P6w5VAxF9z_doc.png?alt=media&token=6e1d3f49-28df-4a60-b057-cbf8cfb94004
Description- And choose REST as the type.

Title- Configure the External Authentication API Endpoint
Timestamp- 01:57
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2Fvg9uKtuCXs71Wrsizr7HdA_doc.png?alt=media&token=eb944d16-2826-40d2-bd11-c51fcade74e8
Description- Paste the URL of your external API, which is shared in the description. Give the API request type as POST.

Title- Provide Request Body Parameters
Timestamp- 02:05
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2F781vo4ZrMxDWS9d4AypHdd_doc.png?alt=media&token=b6496b5e-a56c-4728-b3b1-9fe8f9053e8b
Description- Switch to the body params tab and provide the data as shown here. You can copy the data from the description of the video.

Title- Test the Authentication API
Timestamp- 02:13
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2F5HBBGUqCrCQJQsvwtgNZVX_doc.png?alt=media&token=a4c493ce-f08a-416d-8cfc-429baf45cf9f
Description- We will now test the API.

Title- Provide Sample Credentials for Testing
Timestamp- 02:16
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FgrtE1DZQyZYacg2Rq5kHyw_doc.png?alt=media&token=d325318a-a9a8-4dba-95bf-f6887ed1ae3b
Description- And once the test is successful.

Title- Name and Import the API into WaveMaker Studio
Timestamp- 02:19
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FeqapQvTqpNMLhvNkF6WJvy_doc.png?alt=media&token=1bab7b8c-11ea-4d18-ba35-a20ae86ba4b8
Description- We will name the API and import it into the studio.

Title- Verify the Imported API in the Data Panel
Timestamp- 02:23
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FrtePDqEg8A5ioH9bJw2yoz_doc.png?alt=media&token=0661ee8c-ec9e-4d10-8936-7a7807508a3b
Description- Once imported, the API will appear in the Data panel, ready for use in services and custom logic.

Title- Navigate to the File Explorer
Timestamp- 02:31
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FfsKr4UG9FEXaS5tbC1epDC_doc.png?alt=media&token=71ff90ce-3ef5-4051-956e-cf2f37454adc
Description- On navigating to the file explorer.

Title- Locate the Generated Service Files
Timestamp- 02:34
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FimtLbEGpuRA2NhtAfPvDaU_doc.png?alt=media&token=063ab975-4f7a-4810-852e-d5bf5b29e6c2
Description- Search for the service you imported by typing its name into the search bar.

Title- Review the Auto-Generated Files for the Imported API
Timestamp- 02:39
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FnhsyBjejEi87cgKZbpqg1T_doc.png?alt=media&token=f80f0b71-b366-4ad2-9784-df10eca15ebc
Description- We see that all these files are generated by wavemaker itself on importing a service.

Title- Identify the Generated Method to Invoke the API
Timestamp- 02:45
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FuK7qyRzF432Jxjnv46uhGD_doc.png?alt=media&token=5b1689c4-bc0e-416f-816f-a1d08d5436f7
Description- A method to invoke the API has been auto-generated by Wavemaker in the Java service class. We will call this method from a custom class that we create to handle application authentication.

Title- Prepare to Implement Custom Security Logic
Timestamp- 02:57
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FeBL6zFv2k8idpkcNH1AKzw_doc.png?alt=media&token=e47731b7-62a8-4a9d-abe8-0ad308742706
Description- Let us move forward to implement custom security.

Title- Navigate to Security Settings in Application Settings
Timestamp- 03:01
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2F4nvQP4qEPJrLTQ2CkD5aUZ_doc.png?alt=media&token=415a1e01-4a2d-4969-8ae9-c459043afb37
Description- From the Settings section, navigate to the Security tab. Then, under the Authentication and Authorization section, enable authentication.

Title- Add a New Security Provider
Timestamp- 03:11
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2F15EaMunQWQPYZSEgiSuRVT_doc.png?alt=media&token=baeae4de-5d56-449d-94c0-61b03fffea9e
Description- Click the plus button next to Security Providers to add a new security option.

Title- Select Custom Security as the Security Provider
Timestamp- 03:17
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2Fxtigozk2Ak7Pmq423UaSvW_doc.png?alt=media&token=a1f28f9f-07d2-4620-9107-e3e2e61269a9
Description- From the dropdown under Security Provider, select Custom Security.

Title- Define the Custom Security Class Name and Namespace
Timestamp- 03:22
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2F2L5wbqLpXaZ1da7fH36vGu_doc.png?alt=media&token=79e976f0-50a0-4879-bfaa-1591c1239689
Description- Assign a meaningful name to the class. The namespace determines the path where the file will be generated.

Title- Save the Security Provider Configuration
Timestamp- 03:29
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2F57D8KrCzfbtysS3yZNKHGo_doc.png?alt=media&token=cfcb51c5-ad1e-4373-9c94-a9667d5dce15
Description- Once done, save your changes.

Title- Confirm the Custom Security Class Creation
Timestamp- 03:32
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FjN9gyy5UgD4yGNssTextym_doc.png?alt=media&token=53187681-064e-4064-9f97-fdb28526be81
Description- The class name is the final element in a sequence.

Title- Locate the Generated Custom Security Class
Timestamp- 03:36
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FgAPtkRCKkmWQqPAR6dKpCC_doc.png?alt=media&token=06e01713-d416-44fe-a6e7-133b238d127b
Description- The class is automatically created once the changes are saved.

Title- Search for the Custom Security Class in File Explorer
Timestamp- 03:40
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FckXj8NcRSiKux3Gjv83WFA_doc.png?alt=media&token=acbd6724-3c6c-49f8-97f1-2852e2889056
Description- Now, use the class name to search in the File Explorer.

Title- Open the Generated Custom Security Java Class
Timestamp- 03:45
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FcL7ouemB45qvcN5VEhMqNN_doc.png?alt=media&token=c52379db-6f5e-4284-9bff-cd38c74008a1
Description- Locate the generated Java class under the given package structure.

Title- Understand the Generated Authentication Class Structure
Timestamp- 03:50
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2F3YGvVLN3zZaGUoNFbJ1vhY_doc.png?alt=media&token=2453536e-dbca-4f81-9839-b1cecbbb9c10
Description- In the generated Java class, avoid modifying the existing class or method signatures. You can customize your code within the provided structure.

Title- Autowire the Imported API Service
Timestamp- 04:00
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2Fn33xnhofhiZtyJEGjGcPrU_doc.png?alt=media&token=424fb496-baed-4891-99df-96fc787f658e
Description- Autowire the service created during the external API import. This allows you to access methods generated from the external API.

Title- Identify the Method to Invoke the Authentication API
Timestamp- 04:09
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FpSJAwoDphc25yzWNkucK8y_doc.png?alt=media&token=122238b7-096e-4d02-8b99-e78652aea941
Description- This is the service method to invoke the authentication call, which is generated from the external API.

Title- Pass Username and Password to the Authentication Service
Timestamp- 04:16
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2F4gsPCDEvFCpcN22we3w41N_doc.png?alt=media&token=4da96182-8e63-478c-b25f-19d6efb22259
Description- Now, here we are setting the username, password fields as per the method signature and invoking the authentication call.

Title- Validate the API Response
Timestamp- 04:24
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FcBuWoHMrY9jUzP4FoW6wfC_doc.png?alt=media&token=d9c602d6-f363-4c62-9d45-74a0857425fd
Description- We validate the response and throw an error message if the response is null.

Title- Set the Authenticated User Object on Successful Login
Timestamp- 04:29
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2Ffzerw36VnQV6MV1cSjLUm1_doc.png?alt=media&token=fed80b2e-e413-4a77-bc82-0aa481903d3f
Description- On success validation, we are setting the user object, and the user is authenticated. The code is given in the description. All the methods are accessible when we export and open the project in an IDE.

Title- Save Changes and Preview the Application
Timestamp- 04:43
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FuAja9S1zF7CxGnmY2AbKyz_doc.png?alt=media&token=0a296748-c5ee-4949-8488-e7e6b66dd52e
Description- After the code changes are done, save and preview the application.

Title- View the Application Login Page
Timestamp- 04:48
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FpNe8QCHAZZ2JxxqBfPD6hE_doc.png?alt=media&token=1b8356bb-1785-4d77-bd79-578326f769e8
Description- You will be redirected to the login page.

Title- Successful Authentication and Token Generation
Timestamp- 04:51
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FtTiyZJ5dKYocNY9jpSLuWb_doc.png?alt=media&token=9ba7a329-d1f1-44dd-b9f8-df4eb492f8b3
Description- After successful authentication, the API status is success and it generates a token.

Title- Access the Application After Successful Login
Timestamp- 04:58
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FfH1CiDYLxqcXpMyNEvtLs5_doc.png?alt=media&token=56be0ad3-e3be-4114-8dd6-d47c49a4eed0
Description- The user will be able to access the application.

Title- Handle Authentication Failure Responses
Timestamp- 05:02
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FuEmDpJGHhSSUfyjL19DBka%2FmVHFA8uCMHJU7CRKMy34hb_doc.png?alt=media&token=1832db23-2da6-4a40-a5f1-10af016f49e7
Description- If authentication fails, the API returns an error, which can be customized and displayed as needed. By implementing the Custom Security feature, users gain enhanced protection for their applications, ensuring secure access and data integrity. This video guides you through implementing basic custom security, invoking the service, and processing the response to authenticate the application.
