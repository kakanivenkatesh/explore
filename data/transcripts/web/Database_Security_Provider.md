---
Category: { Name: "Web App Developer" }
Module:  { Name: "Security in Web Application" }
Chapter:  { Name: "Database Security Provider" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/euKvg1nMRmKJb6HXF32SDJ }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=021F93AF3B }
---

Title- Database Security Provider
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FsM7WaHprmEivUA63doQxLW_cover.png?alt=media&token=a07eaee5-8481-4095-940f-426d5657ff2d
Description- In previous video we discussed about implementing demo security in wavemaker applications along with role based access control. In the continuation of this module, In this tutorial we will discuss how to implement database security for wavemaker applications.

Title- Open your wavemaker application
Timestamp- 00:15
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FsKBgRVfpkD8V7ksRgzuUXQ_doc.png?alt=media&token=78a21bd9-b906-4afa-aba2-2a765b4a32d4
Description- Open your wavemaker application in Wavemaker studio. For this tutorial we are using a basic wavemaker web application with no database imported init. For an application to implement database security provider a database has to be present in that application. In Wavemaker you can directly import your custom database. As this application also did not have any database, thus a database need to be imported.

Title- Import database
Timestamp- 00:43
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2F95eERHm7Nu86EEvNymgpfg_doc.png?alt=media&token=127c915e-f1bf-45ad-8e46-bf56265bc278
Description- To import database, Click on "Databases"

Title- Select import database
Timestamp- 00:46
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FpASQ7p4CnCujqdzHWMLFbU_doc.png?alt=media&token=f3027056-8a4b-4d1c-bff7-4d951764fb63
Description- Navigate to "Import Database"

Title- Select default workspace
Timestamp- 00:48
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2Fo98J2GoMRg6aFUoezWXhzP_doc.png?alt=media&token=6ca1da6f-818b-480c-a7d7-08dfb891bd62
Description- We are using the Sample HR Database, provided by Wavemaker.

Title- Connect to database
Timestamp- 00:53
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2F4ah3HWnhdjztECQ5bRYTx3_doc.png?alt=media&token=fa235a0f-b2c0-4ef2-abd7-cc0d11550186
Description- Select the "Next" option

Title- Data base is ready to use
Timestamp- 00:55
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2Fb7nZWdipZnTVvpVHajR4R9_doc.png?alt=media&token=866f972c-b1f6-4c85-ba70-a7ef29024009
Description- Click the "Proceed" button

Title- Verify tables in database
Timestamp- 00:57
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FcihwWVoB8nD2T7shur6d8g_doc.png?alt=media&token=694b9509-a46a-4b74-948e-dfc433e2921d
Description- To use a Database security in your application, your database must contain a USER table with ID, username, password as mandatory columns and role column can be optional, and depends on your requirements.

Title- User Registration and Login Process
Timestamp- 01:10
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FvkW8wxDts69WHPfGM7RzNB_doc.png?alt=media&token=d5ef934f-5c7d-4da6-a46f-dd1b08340426
Description- When a user registers in the application. The registration information has to be stored in a database table. Now when that registered user tries to login with username and password, this username or password will be validated against the values stored in the database table. So this is why, we need a USER table that registers a new user and validates user while login.

Title- Enable security
Timestamp- 01:35
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2F2XAGENNnFC9VGZF7zuHKx1_doc.png?alt=media&token=3d596fbf-adbe-4560-a9ed-c168a318a327
Description- Now to enable database security, Click on the Security button

Title- Select Authentication & Authorization
Timestamp- 01:39
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2Fxv1t5ksdLyWPm8Ha7h1d17_doc.png?alt=media&token=679ac936-da8e-4fc6-9af3-fb8bb5d31dc2
Description- Navigate to the "Authentication & Authorization" section

Title- Enable authentication
Timestamp- 01:43
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FijxVLy7W2UovxMsyqqSP4F_doc.png?alt=media&token=1e3d4e59-3a14-4cc4-a12b-cc5ff3832012
Description- Enable the Authentication, this will give you options to configure security providers and its configurations.

Title- Security configuration
Timestamp- 01:50
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2Fvx8HZGEVmBLNRtXnE46wHc_doc.png?alt=media&token=d3e2628f-9042-4ee5-9acf-e0245a2609a6
Description- From the Security Provider dropdown, select database.

Title- Select security provider
Timestamp- 01:54
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FuRuWTjJyt2HEPQBk9jtenK_doc.png?alt=media&token=bf05e2cb-76fe-4cb7-a228-69e56311aeef
Description- Database field, drop down shows only the databases imported into your present application. Select database from the drop down. In this case it is HRDB.

Title- Select user table
Timestamp- 02:05
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FrVNJYdA7yZMsx1KK8Tn6QH_doc.png?alt=media&token=b5b45045-4a88-41f8-8aeb-eb7ca622976d
Description- After selecting your database, User Table drop down displays all the tables present in your selected database, from these select a table which has username, password and role as columns. In this case we will select USER table.

Title- Provide user information
Timestamp- 02:20
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2Fc4BGr7YDmdQ42721JJtysM_doc.png?alt=media&token=b32f74e6-f9cb-4d53-8b4a-1c4507e4855d
Description- These field drop downs shows the columns present in the USER table. Fill these fields, like column which corresponds to user ID, username and password from USER table. These fields are used to validate the username and password entered by user during login, corresponding to the values in the user table.

Title- Role mapping
Timestamp- 02:39
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2Fue1BvTTksGPr4tnfC5MxHX_doc.png?alt=media&token=0a6d221e-e057-4ac8-aa7a-fffbc441a361
Description- This Role Mapping section is used to retrieve roles of authenticated logdin user. This retrieved roles is used to define the access levels to resources present in application. Giving access levels to resources in application using Role Based Access Control (RBAC) is discussed in previous tutorial.

Title- Select role configuration
Timestamp- 02:59
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2F33ubTSA9YyXLqF5MQ3SEYK_doc.png?alt=media&token=42aef56b-2c37-4bcb-8a9b-e7c4d850c775
Description- To retrieve role of logdin user, there are two ways. One is selecting Role Configuration as Basic. When Basic Role Configuration is selected, field named Role Column will be displayed. For this Role Column select the column of USER table which holds the role of corresponding users. When basic role configuration is selected, Wavemaker will internally generate the query to retrieve roles.

Title- Apply security configuration
Timestamp- 03:24
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2F6DXceJy22zZZDAeqxjdZrq_doc.png?alt=media&token=20bc7730-2f5f-4e81-86e2-670e9212a755
Description- Now click on the save button, to apply all the security configuration changes made till now to application

Title- Select role configuration as Custom
Timestamp- 03:31
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FbxgZ3MNHebfnQxUs61nuis_doc.png?alt=media&token=29ad7686-dce3-4152-ae05-df3bcd847aa0
Description- Other way to retrieve the roles is, switch to Custom in Role Configuration field. Custom Role Configuration allows to give our custom queries to retrieve the roles from database table. But in previous Basic Role Configuration there is just a field to select role column from USER table then Wavemaker will internally generate the query to retrieve roles.

Title- Query type
Timestamp- 03:53
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2F3XzeJNcMHnUtWezZmoZHhi_doc.png?alt=media&token=409e4b29-34d6-4959-b54a-bf045c355e78
Description- Other way to retrieve the roles is, switch to Custom in Role Configuration field. Custom Role Configuration allows to give our custom queries to retrieve the roles from database table.

Title- Enter query
Timestamp- 04:05
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2Fixk1dtT84rvP6dBZeR8bRz_doc.png?alt=media&token=f5b34265-d513-4883-928b-9efe8a6f8490
Description- In this editor, you can write a custom query based on the query type you selected in the above field.

Title- Test query
Timestamp- 04:11
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2F6vrRTacTgrn7zxQbhSN6ni_doc.png?alt=media&token=214e345c-ce7e-4211-81c2-3f057ee64e67
Description- After writing the custom query we have to test this query by giving username. If query gets executed successfully the roles associated with the username given, will be displayed.

Title- save the information
Timestamp- 04:22
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2F6AVciWBNNVhdFE8qRpEU4n_doc.png?alt=media&token=5055a146-2435-4219-9171-19f5f1bee100
Description- After Query tested successfully click Save. Note that if query is not executed successfully in testing, then you won't be able to save your security configuration changes.

Title- Preview the app
Timestamp- 04:33
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FmRy11tGaeLNCJoigZcZyeT_doc.png?alt=media&token=02ddc47f-245c-45b7-9843-61cb54fcf4ec
Description- Click the Preview to run the application under development profile.

Title- Enter login details
Timestamp- 04:37
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2F8yUURzcuaaLzsGN1nheMBx_doc.png?alt=media&token=322f8b08-41ad-44b1-9357-6a116ec80343
Description- When application is previewed it lands to login page as authentication is enabled.

Title- HRDB USER table Records
Timestamp- 04:43
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2FsZM9bCupxxwGtx1eNAY6a9_doc.png?alt=media&token=2a2626ce-b716-4a9c-aaf3-470e8b6e6ca2
Description- Before logging into application for your reference this is the records present in USER table.

Title- Login with credentials
Timestamp- 04:48
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2Fng6CNMDdvnGsKPjQJatqHQ_doc.png?alt=media&token=63b85f31-4408-4d0f-8226-44f0d93b85a5
Description- Fill the login details as username admin, password admin, this username and password will be validated against the records present in user table, if record is present then login will be successful other wise login will fail.

Title- Application main page
Timestamp- 05:03
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FeuKvg1nMRmKJb6HXF32SDJ%2F9thVEW6Jtmyx5JKUWCdbqt_doc.png?alt=media&token=01947fb7-6358-413a-a185-e0f0329884b4
Description- After Successful login you will be redirected to application's Main page and you can access the resources in the application.
