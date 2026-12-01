---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Mobile App Security" }
Chapter:  { Name: "Cross Site & SQL Injection" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/1ApR4nB8PfA9pTrvTQaP1Z }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=86126436B2 }
---

Title- Cross Site & SQL Injection
Timestamp- 00:00
Thumbnail- https://storage.app.guidde.com/v0/b/guidde-production.appspot.com/o/gif%2F1ApR4nB8PfA9pTrvTQaP1Z.gif?alt=media&token=ba2c36e7-76a0-4383-b58e-90a38b5d35ce
Description- This Module discusses about how to enable and use safeguards in your Wavemaker application. And this chapter deals with the first two topics called Cross Site Scripting and SQL Injection.

Title- Understanding the Importance of Safeguards in Mobile Applications
Timestamp- 00:12
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FvwWqg66NX4CWeKQvzEjMbT_doc.png?alt=media&token=d767d2f6-9d4c-4a76-8d86-be0752344859
Description- Web and Mobile applications are hosted on the internet where they are exposed to vulnerabilities and attacks, So these application has to be developed in such a way to defend against these vulnerabilities and attacks. SafeGuards allow you to achieve this.

Title- What Are Safeguards?
Timestamp- 00:27
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FfFbhCfbwSsEUAgJGfFBbqX_doc.png?alt=media&token=e1906e89-bec1-4054-9edb-297e158ff6b1
Description- What is Safeguards? Safeguards are protective measures, precautions, or security mechanisms implemented to prevent or reduce the risk of harm, damage, loss, or security breaches. They are designed to ensure the safety, security, and integrity of systems, processes, assets, or information. Safeguards can encompass a wide range of measures, including physical, procedural, technical, or administrative controls, depending on the context and the specific risks that need to be addressed.

Title- Overview of Safeguards Available in WaveMaker
Timestamp- 01:01
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FtCG1o2mPUKBnKTY6Qu5ZRd_doc.png?alt=media&token=e24d7851-3ab3-4bca-bced-4fd4b3b8a15a
Description- Safeguards in Wavemaker, let us check some of them, XSS, SQL injection, X-Frame Options, CORS and, CSRF. Let us see these safeguards in detail, and how to configure them in a WaveMaker application.

Title- Introduction to Cross-Site Scripting (XSS)
Timestamp- 01:18
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2F8avtf6HtorwNRXMxn9yAGq_doc.png?alt=media&token=35ee514d-7603-4366-b3a7-bc66d0f831bc
Description- XSS cross site scripting, is a security vulnerability. In this attack, attacker sends a malicious script to applications. Now each time a legitimate user opens application, attacker's malicious script executes in user's browser and can steal active logged in session or cookies. Malicious script may not only steal cookie information it can also change the application's html view context.

Title- Understanding How XSS Attacks Work
Timestamp- 01:45
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FmPFqCPDgt7J1dLiZ3Btias_doc.png?alt=media&token=0865adc4-d14a-469f-9dfb-c14258b9bb79
Description- To defend this xss vulnerability, application must enable XSS protection. XSS protection refers validating all the input data that is coming from users and encode the html tags if present in that user data. By this, the browser displays the encoded script as part of the text content in web page, but the browser doesn't run the script as the html tag is encoded.

Title- Example of XSS Script Injection
Timestamp- 02:12
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2F7RW8pFcFWa7JR8kuws8Qwq_doc.png?alt=media&token=955a7d32-3d10-49fd-8da8-7f06500a8752
Description- To understand XSS protection in application, assume attacker sends this script into the application. Now the application then encodes this script tag as shown below.

Title- Understanding How XSS Encoding Prevents Script Execution
Timestamp- 02:23
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2F38bagAdDnuwmj9aF5BKqLv_doc.png?alt=media&token=a0c7a715-cbd1-499e-99d0-19e2d67d2a7b
Description- This encoded data won't get executed in browser. Because this encoded html tag won't be recognised by browser. Now let us see how to configure the XSS protection in wavemaker application.

Title- Open the WaveMaker Application in Studio
Timestamp- 02:38
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FcwhBMiqFx6vUEWrk1JiCMd_doc.png?alt=media&token=122b0ed0-d632-4224-9d29-d6e0a8262159
Description- Open your wavemaker application, in wavemaker studio.

Title- Navigate to the Security Settings
Timestamp- 02:42
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FwAf4tQPxGDAgaXaL6gz8d9_doc.png?alt=media&token=47af26a9-5094-4ca1-8719-610027322d1a
Description- From the resources panel, click on settings and go to the security section to open the configuration settings of XSS.

Title- Open the Safeguards Configuration Section
Timestamp- 02:50
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2F3sKmQRFCpJNbEfQGxkaks5_doc.png?alt=media&token=a7216a07-2f3e-4b04-81ac-ce29cf634a5d
Description- Now navigate to safeguards section.

Title- View XSS Configuration Settings
Timestamp- 02:53
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FmxWGndK9S5F9Umayh4hLxw_doc.png?alt=media&token=0297446b-a52e-485c-9bb2-10b28199881b
Description- In safeguards section, this is the XSS configuration settings.

Title- Select the XSS Protection Strategy
Timestamp- 02:59
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2F1th1tENTcvfqaURaniH4Mx_doc.png?alt=media&token=5c8e5a5a-3c19-43d0-89f1-c144d16794a3
Description- This strategy field specifies, what kind of strategy should be used by application for XSS protection. If none strategy is selected then, XSS protection will be disabled in your application.

Title- Enable the Encode Strategy for XSS Protection
Timestamp- 03:13
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2Fgd3pwtwsL8cWwXzjgR96m4_doc.png?alt=media&token=24640dba-4f7d-4ae9-8a79-0d9e32d4e4b0
Description- If strategy is selected as "encode". Then html tags will be encoded, so that browser cannot execute that html tags.

Title- Configure the Sanitization Layer (Input, Output, or Both)
Timestamp- 03:24
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2Fhmt4x1mxnyVdy3tZ3C8HgP_doc.png?alt=media&token=fd0f0d4e-53bb-4e70-9e12-ea148bf72ab3
Description- After selecting strategy, you can specify where the selected XSS strategy can be applied. For that this "sanitization layer" field can be used. Sanitization layer field has three options. If "input" is selected, then above selected XSS strategy will be applied to only input's that are coming into applications as input's. If "output" is selected, then XSS strategy will be applied only on output responses coming out from application's database. If "both" is selected then XSS strategy is applied at both input and output. Based on your requirement, you can select the sanitization layer.

Title- Save the XSS Configuration Settings
Timestamp- 04:05
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2F3Z1KY4sV82bcBUPtV7bAAu_doc.png?alt=media&token=6ef44514-77f6-44c0-824b-92f438c1a882
Description- After selecting sanitization layer, click on save button. To save the changes made in the XSS configuration.

Title- Understand the White List XSS Strategy
Timestamp- 04:14
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FgN7NE123xpE9Dj4mbDf1dz_doc.png?alt=media&token=6c368842-4ac7-4aaf-b157-b46fd3974061
Description- Another XSS strategy available in wavemaker is "White List". This strategy allows us to customise, like what are the html tags that can be allowed to execute in application and what are the html tags that need to be removed or validated.

Title- Configure the XSS Policy Settings
Timestamp- 04:31
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2Fjd7PUUT5wcErWWtJj7dJW8_doc.png?alt=media&token=4331a518-ae1a-4108-ae31-9cf59ce1d2a2
Description- Here in the context of XSS, policy holds the information about, for what html tag what action need to be performed like removing or validating. This "policy" field is used to specify, how xss policy is created in your application.

Title- Add Allowed HTML Tags Manually
Timestamp- 04:49
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FdudeFki9tsiF9Jzeob3YrT_doc.png?alt=media&token=672aab4a-b995-4e5a-82a0-946f1b661d88
Description- If policy field is selected as "manual". You need to manually add the tags in the required actions row.

Title- Configure Handling of Unknown HTML Tags
Timestamp- 04:57
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FnW5kJHML7BUwUUR4h9Sttb_doc.png?alt=media&token=4e6314c2-5f5d-4ec1-b123-a8b743ca1137
Description- The "Unknown Tags" field is used to, remove or encode the remaining HTML tags other than above specified HTML tags.

Title- Import an XSS Policy File (Optional)
Timestamp- 05:07
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FsacGojZrcKmAezx7ZQ9KnH_doc.png?alt=media&token=543fa9d4-300f-42b2-b7d5-a0b12c64f035
Description- Now if policy field is selected as import, then we can directly upload the XSS policy xml file here.

Title- Save the White List XSS Configuration
Timestamp- 05:16
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FkAFKT2W7AzZZUs7RxG5w54_doc.png?alt=media&token=cf73dc79-733a-42d7-90b8-ed06ec1c1539
Description- And now click on the save button, to save the XSS configuration changes. By this steps, you can configure XSS in wavemaker application.

Title- Introduction to SQL Injection Vulnerability
Timestamp- 05:28
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2F9758R36ja4c7a5gfLGWSJq_doc.png?alt=media&token=434c0efd-4643-4ca3-8cf9-b63cbc84f029
Description- The next security vulnerability we will discuss is SQL injection. To understand SQL injection, let's say a application filters the data from database using the inputs from user and displays. In this case if a attacker writes some SQL code in the input label used for filtering of data, then along with the filter query the attacker query is also executed, which lead to gain delete or alter the tables access to attacker.

Title- Understanding SQL Injection Prevention in WaveMaker
Timestamp- 05:56
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FwhnEBtAa5AwXxe7j7NR8Pe_doc.png?alt=media&token=11c622ea-cb77-4086-a69b-fd8edd21f696
Description- Among various methods to prevent SQL injection, Wavemaker implements a strategy that involves validating and parsing SQL queries within the API prior to their execution. This approach ensures that only legitimate and safe queries are processed, significantly reducing the risk of SQL injection attacks.

Title- Summary of Safeguards: XSS and SQL Injection
Timestamp- 06:15
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2F1ApR4nB8PfA9pTrvTQaP1Z%2FiazeugeP6xXQEVWK86kDXE_doc.png?alt=media&token=5ed4e13a-5d00-4a32-982d-9b48917b08d1
Description- In this tutorial we have learnt about safeguards and what are safeguards present in wavemaker. And from the types of safeguards, we discussed XSS and SQL Injection. The remaining safeguards will be covered in further videos.
