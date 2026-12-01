---
Category: { Name: "Web App Developer" }
Module:  { Name: "Security in Web Application" }
Chapter:  { Name: "XSS & SQL Injection" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/2wJ23dVusz7emksJp4atvn }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=2B17FA4B3D }
---

Title- Quick guidde
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FuguEtjyssqz3Cf78quARzz_cover.png?alt=media&token=24082d47-5254-4026-964a-0c8e00ae5ea5
Description- This Module discusses about how to enable and use safeguards in your Wavemaker application. And this chapter deals with the first two topics called Cross Site Scripting and SQL Injection

Title- Safeguards in Web Applications
Timestamp- 00:12
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FgTUFpQj2ZYTMT31c9b9iGh_doc.png?alt=media&token=281a4654-419a-4e90-b700-31e57bea239c
Description- Web applications are hosted on the internet where they are exposed to vulnerabilities and attacks, So a web application has to be developed in such a way to defend against these vulnerabilities and attacks. SafeGuards allow you to achieve this.

Title- What is Safeguards
Timestamp- 00:26
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2F9EsGK8PgRxmY212KnDAhFV_doc.png?alt=media&token=e5d8970a-8573-4944-a7ba-fda3987c7236
Description- What is Safeguards ? Safeguards are protective measures, precautions, or security mechanisms implemented to prevent or reduce the risk of harm, damage, loss, or security breaches. They are designed to ensure the safety, security, and integrity of systems, processes, assets, or information. Safeguards can encompass a wide range of measures, including physical, procedural, technical, or administrative controls, depending on the context and the specific risks that need to be addressed.

Title- Safeguards in Wavemaker
Timestamp- 00:59
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FcKiPh6yGXvdgXMFvugESss_doc.png?alt=media&token=858e9cc7-ef84-4a23-b5e7-7ec2f57d1d19
Description- Safeguards in Wavemaker, let us check some of them, XSS, SQL injection, X-Frame Options, CORS and, CSRF let us see these safeguards in detail, and how to configure them in a WaveMaker application.

Title- Understanding Cross Site Scripting (XSS)
Timestamp- 01:13
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2F1nafmBKSDGQzxTJXsTSWRq_doc.png?alt=media&token=0e5f7059-8f6f-47e5-9a7b-538e6530e3a2
Description- XSS cross site scripting, is a security vulnerability. In this attack, attacker sends a malicious script to applications. Now each time a legitimate user opens application, attacker's malicious script executes in user's browser and can steal active logged in session or cookies. Malicious script may not only steal cookie information it can also change the application's html view context.

Title- XSS Protection Concept
Timestamp- 01:39
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2F4T2EdwLmBzfbnvtZUE4Ut1_doc.png?alt=media&token=f2ef6626-faf5-4c93-840d-ec6647bca78d
Description- To defend this xss vulnerability, application must enable XSS protection. Xss protection refers validating all the input data that is coming from users and encode the html tags if present in that user data. By this, the browser displays the encoded script as part of the text content in web page, but the browser doesn't run the script as the html tag is encoded.

Title- Example of Malicious Script
Timestamp- 02:05
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FfGnoJstfW3Xt6BZZUujg1H_doc.png?alt=media&token=75572014-6a88-4993-9d4a-05c996c46642
Description- To understand XSS protection in application, assume attacker sends this script into the application. Now the application then encodes this script tag as shown below.

Title- Encoded Script Behavior
Timestamp- 02:17
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FkzZbii3vm9w2ALt1S6xc3L_doc.png?alt=media&token=d8dff228-e731-4c7c-b43b-d42e0431b0cb
Description- This encoded data won't get executed in browser. Because this encoded html tag won't be recognised by browser. Now let us see how to configure the XSS protection in wavemaker application.

Title- Open the WaveMaker Application
Timestamp- 02:30
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FeS7wR8rkevrStZR8JqZTSG_doc.png?alt=media&token=c34a6fc7-3e24-4eb4-b262-8c89bcf92bc5
Description- Open your wavemaker application, in wavemaker studio.

Title- Navigate to Security Settings
Timestamp- 02:34
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FkEp6E42g3WyFoaJvzPAsQD_doc.png?alt=media&token=93e94a22-aae5-4ef0-be1d-04f06b76bc10
Description- And click on security button, to open configuration settings of XSS.

Title- Go to Safeguards Section
Timestamp- 02:39
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2F1BV2opkJN95djUw6eqRJ3Q_doc.png?alt=media&token=58f6ade9-2992-41a9-9764-ef7c45b090e0
Description- Now navigate to safeguards section.

Title- View XSS Configuration
Timestamp- 02:42
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FjNNKA91HMvgT5MEQPrk6PF_doc.png?alt=media&token=82392048-e043-41d2-8b82-f5e540e07dc8
Description- In safeguards section, this is the XSS configuration settings.

Title- Select XSS Strategy
Timestamp- 02:47
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FdQ1TGHtaeatbzxY3UbVj1P_doc.png?alt=media&token=17dd92e9-a3cf-4322-9bcc-ba7c101d1b7d
Description- This strategy field specifies, what kind of strategy should be used by application for XSS protection. If none strategy is selected then, XSS protection will be disabled in your application.

Title- Use Encode Strategy
Timestamp- 03:00
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2F2Azoy87WgfsMnu7TAcvXra_doc.png?alt=media&token=ff85f7dd-fa26-4772-86d3-b42f75d01d8f
Description- If strategy is selected as "encode". Then html tags will be encoded, so that browser cannot execute that html tags.

Title- Configure Sanitization Layer
Timestamp- 03:08
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2F3sXUNETmzaFE4tssVQRv8a_doc.png?alt=media&token=d6a672cd-b6c2-4731-859e-2694f0c02d4d
Description- After selecting strategy, you can specify where the selected XSS strategy can be applied. For that this "sanitization layer" field can be used. Sanitization layer field has three options. If "input" is selected, then above selected XSS strategy will be applied to only input's that are coming into applications as input's. If "output" is selected, then XSS strategy will be applied only on output responses coming out from application's database. If "both" is selected then XSS strategy is applied at both input and output. Based on your requirement, you can select the sanitization layer.

Title- Save XSS Settings
Timestamp- 03:49
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FtPDeTBPXqYJdL4pjbLAhV6_doc.png?alt=media&token=88033f16-ac4a-413a-baaa-321b90cedbe6
Description- After selecting sanitization layer, click on save button. To save the changes made in the XSS configuration.

Title- White List Strategy
Timestamp- 03:57
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2F6nQLxS4YgvPFikDjbCwzxw_doc.png?alt=media&token=42dd59ac-613f-4170-99d8-83919037bd25
Description- Another XSS strategy available in wavemaker is "White List". This strategy allows us to customise, like what are the html tags that can be allowed to execute in application and what are the html tags that need to be removed or validated.

Title- XSS Policy Concept
Timestamp- 04:12
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FfzErFgTVvmwftTGEEEueh7_doc.png?alt=media&token=2acfd869-3c4d-4fe5-9981-2f8a0b68eb89
Description- Here in the context of XSS, policy holds the information about, for what html tag what action need to be performed like removing or validating. This "policy" field is used to specify, how xss policy is created in your application.

Title- Manual Policy Configuration
Timestamp- 04:28
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FaGC7ZWAQ3LWwNRke4t8J6o_doc.png?alt=media&token=d68ed70d-820f-4b03-b2bd-020403f209da
Description- If policy field is selected as "manual". You need to manually add the tags in the required actions row.

Title- Unknown Tags Handling
Timestamp- 04:35
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FeryRyST6H7NA97SqK6xAkL_doc.png?alt=media&token=bbc65e70-d353-4182-8e93-e23ab3763da9
Description- The "Unknown Tags" field is used to, remove or encode the remaining HTML tags other than above specified HTML tags.

Title- Import Policy File
Timestamp- 04:43
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FmQYQ7vG6eaECjeLKYiqsK9_doc.png?alt=media&token=592579a5-3d06-4f19-92fd-40ac5f5a0b17
Description- Now if policy field is selected as import, then we can directly upload the XSS policy xml file here.

Title- Save White List Settings
Timestamp- 04:50
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FxaGE4p1cVBM288Hb1CHQM4_doc.png?alt=media&token=1071c735-1449-4427-b125-443e872cbb23
Description- And now click on the save button, to save the XSS configuration changes.

Title- XSS Configuration Complete
Timestamp- 04:55
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2Fvp6HPXhR2KtWax5d1iH42L_doc.png?alt=media&token=2644a14c-81ac-480a-8fdf-bb892a998a46
Description- By this steps, you can configure XSS in wavemaker application.

Title- Understanding SQL Injection
Timestamp- 05:00
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2FdySTdSn59PTJaUvfKWYepg_doc.png?alt=media&token=5b03dbac-3216-4b6a-8a7e-aea172def4f4
Description- The next security vulnerability we will discuss is SQL injection. To understand SQL injection, let's say a application filters the data from database using the inputs from user and displays. In this case if a attacker writes some SQL code in the input label used for filtering of data, then along with the filter query the attacker query is also executed, which lead to gain delete or alter the tables access to attacker.

Title- SQL Injection Protection in WaveMaker
Timestamp- 05:29
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2F2wJ23dVusz7emksJp4atvn%2Ffd6rXehsjUMptfTqZcqVGb_doc.png?alt=media&token=73d69df4-8beb-463b-a36f-d8ea3a04dbec
Description- Among various methods to prevent SQL injection, Wavemaker implements a strategy that involves validating and parsing SQL queries within the API prior to their execution. This approach ensures that only legitimate and safe queries are processed, significantly reducing the risk of SQL injection attacks. In this tutorial we have learnt about safeguards and what are safeguards present in wavemaker. And from the types of safeguards, we discussed XSS and SQL Injection. The remaining safeguards will be covered in further videos.
