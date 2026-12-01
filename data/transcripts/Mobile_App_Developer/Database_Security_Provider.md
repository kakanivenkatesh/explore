---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Mobile App Security" }
Chapter:  { Name: "Database Security Provider" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/mfihtkHFuYAxEEyV3GbdGG }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=99F3743196 }
---

Title- Database Security Provider
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FhoNDREoyDvUjdeQGEb66jX_cover.png?alt=media&token=e9652904-aa3a-4fad-b501-149c1f13b255
Description- In the previous video, we discussed about implementing demo security in Wavemaker applications along with role-based access control. In the continuation of this module, in this tutorial, we will discuss how to implement database security for Wavemaker mobile applications.

Title- Open the WaveMaker Application in Studio
Timestamp- 00:17
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FpKtYNp6wd4sDVDhBHNyU3Q_doc.png?alt=media&token=c05b85a9-d8b7-4e56-bde8-ea3ad3622408
Description- Open your wavemaker application in Wavemaker studio. For this tutorial we are using a wavemaker mobile application with no database imported initially. For an application to implement database security provider a database has to be present in that application. In Wavemaker you can directly import your custom database. As this application also did not have any database, thus a database need to be imported.

Title- Navigate to the Databases Section
Timestamp- 00:43
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FtJjBS5PYwxQfDBNhjwSzZm_doc.png?alt=media&token=1ae72d99-9992-4275-bf0d-f3e3ace8b80d
Description- To import database, Click on "Databases".

Title- Select the Import Database Option
Timestamp- 00:47
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FwXWG4zxMVmiRmn5S8u18X6_doc.png?alt=media&token=ee2cfef8-5830-4ec4-9127-4565c7ee5afc
Description- Navigate to "Import Database".

Title- Choose the Sample HR Database
Timestamp- 00:50
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FxhcuEdtPLZz5KwD6zAkfkH_doc.png?alt=media&token=b78e419b-4153-468f-a415-aa508e4fb9a2
Description- We are using the Sample HR Database, provided by Wavemaker.

Title- Proceed to the Next Step of Database Import
Timestamp- 00:55
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FcqNtnBEiMeDK8bRjs8cT26_doc.png?alt=media&token=a71d5f40-7969-43fe-a477-9be66b06df4b
Description- Select the "Next" option.

Title- Confirm Database Import by Clicking Proceed
Timestamp- 00:58
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FggMiMSSNJUc3NtFbSLpGeG_doc.png?alt=media&token=a3436d84-97d9-4933-89b1-2783acc0c2a9
Description- Click the "Proceed" button.

Title- Understand the Required USER Table Structure
Timestamp- 01:01
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FvLYz9Rv1LBb2EeDRYmgCF6_doc.png?alt=media&token=8271be66-46ef-46c3-845c-2051b8fe95b5
Description- To use a Database security in your application, your database must contain a USER table with ID, username, password as mandatory columns and role column can be optional, and depends on your requirements.

Title- Understand the User Registration and Login Validation Process
Timestamp- 01:14
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2Fc7NzajcUcYshohSqf3caGT_doc.png?alt=media&token=d853b3c0-6d1d-485a-8427-399953068495
Description- When a user registers in the application. The registration information has to be stored in a database table. Now when that registered user tries to login with username and password, this username or password will be validated against the values stored in the database table. So this is why, we need a USER table that registers a new user and validates user while login.

Title- Open the Application Settings Panel
Timestamp- 01:37
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2Fn5GqEdSjsgwP6tLbh59XNX_doc.png?alt=media&token=98338359-eef5-46a5-9699-e2e758184b16
Description- Now, to enable database security, click on the Settings.

Title- Navigate to Authentication & Authorization Settings
Timestamp- 01:42
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2F5G57HZNUWHc5nmHsnEtqqn_doc.png?alt=media&token=9f3ad35c-69cb-4f4b-9be7-a5f39275adad
Description- Navigate to the "Authentication & Authorization" section.

Title- Enable Authentication for the Application
Timestamp- 01:46
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2F14SKDzx3i5zkP3QkkeJw1G_doc.png?alt=media&token=0faafbf8-1893-47dd-af1d-6efd3d250cbe
Description- Enable the Authentication, this will give you options to configure security providers and its configurations.

Title- Select Database as the Security Provider
Timestamp- 01:53
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FexAq1aik1C52zVfRFpdtxv_doc.png?alt=media&token=116382c3-540b-48de-b1e4-29e4bc05d020
Description- From the Security Provider dropdown, select database.

Title- Choose the Imported Database (HRDB)
Timestamp- 01:57
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FwF2d9UvAQAT2bFvqNwvXBq_doc.png?alt=media&token=a2b21e15-ba60-49f3-b4ec-7903a808db6a
Description- Database field, drop down shows only the databases imported into your present application. Select database from the drop down. In this case it is HRDB.

Title- Select the USER Table for Authentication
Timestamp- 02:10
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2F61s1nL5ieScoKGsv3ryVL6_doc.png?alt=media&token=189e4d95-da1b-4a7a-bacc-d722664083bf
Description- After selecting your database, User Table drop down displays all the tables present in your selected database, from these select a table which has username, password and role as columns. In this case we will select USER table.

Title- Map User ID, Username, and Password Fields
Timestamp- 02:26
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2Fkyua4v2A5Rp6hMZ69dzcYu_doc.png?alt=media&token=e6908951-0d87-42c3-bff2-bbd9e3d58f17
Description- These field drop downs shows the columns present in the USER table. Fill these fields, like column which corresponds to user ID, username and password from USER table. These fields are used to validate the username and password entered by user during login, corresponding to the values in the user table.

Title- Understand Role Mapping Configuration
Timestamp- 02:50
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FdPzuKnxxBoRkasd8H1Nh2T_doc.png?alt=media&token=f65e3e09-604e-4df8-a12d-5630d0bfe5d2
Description- This Role Mapping section is used to retrieve the roles of the authenticated login user. These retrieved roles are used to define the access levels to resources present in the application. Giving access levels to resources in an application using Role-Based Access Control (RBAC) is discussed in the previous tutorial.

Title- Configure Basic Role Mapping Using the Role Column
Timestamp- 03:07
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FakkuMjzJun9gJLP2Y2Vez1_doc.png?alt=media&token=9bd8205c-7f7b-48dd-83b6-83131603e0d5
Description- To retrieve role of logdin user, there are two ways. One is selecting Role Configuration as Basic. When Basic Role Configuration is selected, field named Role Column will be displayed. For this Role Column select the column of USER table which holds the role of corresponding users. When basic role configuration is selected, Wavemaker will internally generate the query to retrieve roles.

Title- Save the Security Configuration
Timestamp- 03:32
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FgXviYSmD5kyjbwjYwBdeEN_doc.png?alt=media&token=e04ef380-fed8-4c20-b712-5017e6b70890
Description- Now click on the save button, to apply all the security configuration changes made till now to application.

Title- Switch to Custom Role Configuration (Optional)
Timestamp- 03:39
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FoDm6FNtbXuZinx8P3YnwKt_doc.png?alt=media&token=b7d2409b-dd60-45a5-a12b-3a9f82718814
Description- Other way to retrieve the roles is, switch to Custom in Role Configuration field. Custom Role Configuration allows to give our custom queries to retrieve the roles from database table. But in previous Basic Role Configuration there is just a field to select role column from USER table then Wavemaker will internally generate the query to retrieve roles.

Title- Enable Custom Query-Based Role Mapping
Timestamp- 04:02
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FteWTHCdqNiANaLTdu5vJ4G_doc.png?alt=media&token=183d8d33-114a-4579-9e48-5fe9b2bca9a5
Description- Other way to retrieve the roles is, switch to Custom in Role Configuration field. Custom Role Configuration allows to give our custom queries to retrieve the roles from database table.

Title- Write a Custom Query to Retrieve User Roles
Timestamp- 04:14
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2F7bReS3v5e4UZtX6yTDafAi_doc.png?alt=media&token=a4d9a983-1ce0-473b-89b0-04533b096974
Description- In this editor, you can write a custom query based on the query type you selected in the above field.

Title- Test the Custom Query with a Username
Timestamp- 04:20
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FibGV8B2u1LthTAw8HsM1Uw_doc.png?alt=media&token=f0697678-7e09-4a9c-8c9b-f3ac5507adc0
Description- After writing the custom query we have to test this query by giving username. If query gets executed successfully the roles associated with the username given, will be displayed.

Title- Save the Custom Role Mapping Configuration
Timestamp- 04:31
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2Fath7fFRduDLu3rcde88wGJ_doc.png?alt=media&token=5b1bab64-f9ab-4b4b-862e-0f34ea2d7d8a
Description- After Query tested successfully click Save. Note that if query is not executed successfully in testing, then you won't be able to save your security configuration changes.

Title- Preview the Application
Timestamp- 04:43
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FrsfT8Ek5kXzpW2ponZ4XFp_doc.png?alt=media&token=174c44bd-1e20-4d35-ae0b-4de5afc9eb92
Description- Click the Preview to run the application under development profile.

Title- View the Login Page After Enabling Authentication
Timestamp- 04:48
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FatgEEpAgjpQmrABxkj6PLn_doc.png?alt=media&token=b2c060c2-02ef-4d30-b101-9ad62cab0438
Description- When application is previewed it lands to login page as authentication is enabled.

Title- Review USER Table Records in the Database
Timestamp- 04:54
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FnPrgKhXnfphnbJvhQ8gmTQ_doc.png?alt=media&token=325454a6-8687-4d62-b17e-b986115cd49f
Description- Before logging into application for your reference this is the records present in USER table.

Title- Log in Using Database Credentials
Timestamp- 05:00
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FdjfhHXjUXuNNTZTbdAeWJF_doc.png?alt=media&token=47f38cef-8816-48b1-b100-6bf3d82cc8eb
Description- Fill the login details as username admin, password admin, this username and password will be validated against the records present in user table, if record is present then login will be successful otherwise login will fail.

Title- Access the Application After Successful Login
Timestamp- 05:15
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2Fubjues2voYS7E3tFVj273F_doc.png?alt=media&token=27c9f3df-e782-4578-b409-1b63ec6d3718
Description- After Successful login you will be redirected to application's Main page and you can access the resources in the application.

Title- Summary of Database Security Provider Implementation
Timestamp- 05:23
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FmfihtkHFuYAxEEyV3GbdGG%2FoJjUfXj4EDLEmvCxnBiszR_doc.png?alt=media&token=7ac7f58b-2b0c-4478-a262-9c13dcbb6283
Description- What we learnt? This tutorial covered how to enable database security in wavemaker mobile application. And how to extract roles from the database via the Role Mapping section in the Security tab. These retrieved roles enable assigning access levels to resources through RBAC. In further tutorials you will learn about enabling Open ID security in wavemaker mobile applications.
