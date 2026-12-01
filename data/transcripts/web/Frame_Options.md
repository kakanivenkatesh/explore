---
Category: { Name: "Web App Developer" }
Module:  { Name: "Security in Web Application" }
Chapter:  { Name: "Frame Options" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/mSqzWX1ZJDCHrS3oNt5VEN }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=5FF13CA01D }
---

Title- Frame Options
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FiEZfh6yQ5zMvng2Jr5ETm6_cover.png?alt=media&token=8c640703-4495-48a8-af4c-db9582dc9ec7
Description- In previous tutorial, we started discussing about safeguards, in that we have learnt two types of safeguards, XSS and SQL Injection. In the continuation of safeguards, this tutorial will discuss about Frame Options. And steps to configure Frame Options in wavemaker.

Title- Introduction to Frame Options
Timestamp- 00:18
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2Fudwnv1mqHjF4HpMFV8Seut_doc.png?alt=media&token=5857970f-ea2c-44c4-a0a6-e17461dcf591
Description- Frame options in the context of web security typically refers to the HTTP response header known as "X-Frame-Options". This header allows an application to control the embedding of its content into other applications.

Title- Click jacking Scenario Explained
Timestamp- 00:32
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2F7eNjpCf2i3ABGsgHfgDyue_doc.png?alt=media&token=2c3e9e93-c9f1-486d-9224-4a7f3ae76799
Description- Consider two Applications: Application 1 (a legitimate site like a bank) and Application 2 (controlled by a hacker). The hacker aims to display Application 1's content inside a frame on Application 2 to trick users (a technique known as clickjacking). Without the X-Frame-Options header in Application 1, Application 2 can easily frame its content and facilitate this attack.

Title- How Frame Options Prevent Attacks
Timestamp- 00:57
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2F24DWGwu8oPgYFnhXx5d3xe_doc.png?alt=media&token=3a7f05e8-3b5d-457f-9fa3-12e3930050b4
Description- Now, if Application 1 sets up the X-Frame-Options header, it can control who is allowed to frame its pages. For example, it can block all framing attempts or only allow certain trusted sites. If now Application 2 tries to frame content from Application 1, it will be blocked. This way, Application 1 protects itself from being misused in clickjacking attacks. Next, we'll see how to set up X-Frame-Options in Wavemaker applications to safeguard them from such vulnerabilities.

Title- Demo Setup with Two Applications
Timestamp- 01:30
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FsQTc3ob77otzABM8Nzx4tE_doc.png?alt=media&token=a8878fee-1fb9-4989-9fd8-811878dc0cc0
Description- To understand frame options concept in wavemaker, we're employing two applications for demonstration.

Title- Overview of Application 1
Timestamp- 01:36
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2F4ycatRHSE7PLt3Zx9ELjLn_doc.png?alt=media&token=afeb8eb5-98de-4f6c-8ec8-15098c415a89
Description- This is application 1, containing a simple label widget.

Title- Overview of Application 2 (Iframe Setup)
Timestamp- 01:40
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FdSnW1DRMpT3dSSb8odaSnw_doc.png?alt=media&token=72fe69ef-62d1-449d-a9c1-812138521d1d
Description- This is application 2, containing iframe widget.

Title- Configuring Iframe Source URL
Timestamp- 01:44
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2F9mUcq6A11oYTPh9dNnSofy_doc.png?alt=media&token=f863ebcc-2706-4f6f-bdad-c3eb64502a4f
Description- In application 2, for iframe source, we will give application 1's, runURL.

Title- Setup Complete – Ready for Configuration
Timestamp- 01:50
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FhZhLX6rRvnmfrJNYetePEi_doc.png?alt=media&token=d2749114-37e2-46d9-8fcd-835ffbfdc284
Description- Application setup is complete; now, we can proceed with configuring frame options.

Title- Why Frame Options Matter for Security
Timestamp- 01:55
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FpF36hBC566CbxuiAy9myQB_doc.png?alt=media&token=e16cb860-8bb8-46a3-9b0b-4d8e4a010025
Description- For example, If you're creating a bank application and wish to prevent it from being loaded inside other applications as an iframe, you need to configure frame options in your bank application. The same principle applies here; since Application 2 includes an iframe loading Application 1, frame options must be configured in Application 1. Lets see how to configure frame options in application 1.

Title- Navigate to Security Settings
Timestamp- 02:22
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2F3J3LKFzZuP1EcM8wd48g3b_doc.png?alt=media&token=943211f9-c8e6-451c-9af8-25a0296b31d1
Description- Head to security tab.

Title- Open Safeguards Section
Timestamp- 02:24
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FeBptZAAx6oWgsc4MhEbU4Y_doc.png?alt=media&token=d6b7c3b4-b1bf-4b03-97a1-e70d47c1a5e0
Description- Goto safeguards section.

Title- X-Frame-Options Configuration Overview
Timestamp- 02:26
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2F3PrqoXPayEHmDYuxW6yuDZ_doc.png?alt=media&token=9d598f33-3bf2-41e2-a98a-ab10817cda0b
Description- The X-Frame Configuration is utilized to set up frame options. Once frame options are enabled, the subsequent step involves selecting the policy type, with choices such as Deny, Same Origin, and Allow From

Title- Select Frame Options Policy (Deny / Same Origin / Allow From)
Timestamp- 02:40
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FhDTbKYheUs8ZRE5C4sBpkw_doc.png?alt=media&token=29e38528-4761-4db4-8b90-7413bac4c2a4
Description- If the Policy type is configured as 'Deny', it prohibits any external applications from embedding this application as an iframe.

Title- Save Frame Options Configuration
Timestamp- 02:49
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FvtY7JkUd5ppVkkWvQdgHQh_doc.png?alt=media&token=f93fd5b8-0218-418f-9fc1-bd23f5d1967f
Description- To confirm your frame option configuration settings, simply click the 'Save' button

Title- Preview Application 1
Timestamp- 02:55
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2F7TNPmXzoq1iHvW29VfHKT8_doc.png?alt=media&token=b127d8fd-2073-464c-8865-630c723516db
Description- Click the preview button, to launch application 1.

Title- Preview Application 2
Timestamp- 02:58
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FeqbyYSF2Nna5nphx87RF3M_doc.png?alt=media&token=95b4d356-05ca-4d94-be7a-1f560488a712
Description- Open Application 2 in WaveMaker Studio, and then click the 'Preview' button to launch Application 2.

Title- Deny Policy Result – Connection Blocked
Timestamp- 03:05
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FkxjrgEt9HyQk79X5gswJDD_doc.png?alt=media&token=d6dd8780-3826-4c5e-a1df-610eab351827
Description- This is Application 2. Since Application 1 has a frame options policy type set to 'Deny', it results in a refusal to connect when attempting to embed Application 1 within an iframe in Application 2

Title- Change Policy to Same Origin
Timestamp- 03:18
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2Ff7G18XANuckHaJRYJEBnhQ_doc.png?alt=media&token=95bf9504-97ef-40e9-a229-390ce59d2d62
Description- Now let's set the policy type to 'Same Origin' in Application 1's frame options configuration.

Title- Save Updated Policy
Timestamp- 03:24
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FvJyRiHbYD9fAw6YjBqy6Fd_doc.png?alt=media&token=e4641078-60be-4c48-a60e-f8667ce88d3d
Description- And click on Save button.

Title- Same Origin Behavior
Timestamp- 03:26
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FvrRL9QdgbMzJErk9JGnQrS_doc.png?alt=media&token=8d70a6ba-f7a0-4af3-b9dc-1d4082c9373e
Description- Since Application 1's frame options policy type is set to 'Same Origin', it allows Application 1 to be loaded in an iframe of another application hosted on the same domain. Here, both Application 1 and 2 are previewed under the same domain, wavemakeronline.com, enabling Application 2's iframe to load and display Application 1.

Title- Same Domain Iframe Access
Timestamp- 03:49
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2Fr3yKjhqqQUNKQTsRUmn5VJ_doc.png?alt=media&token=977855f4-053e-4835-ad72-e94ce862c914
Description- If the frame options policy type for Application 1 is set to "Allow From",

Title- Designate domain
Timestamp- 03:54
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FsWvyHsfZfX8qm4kTkwZrmj_doc.png?alt=media&token=4f63e8ec-fa82-4d88-9d7e-bb5890705ad1
Description- Designate the specific domain permitted by Application 1's frame options to enable its loading in an iframe of an application hosted in the above mentioned domain.

Title- Save Policy type
Timestamp- 04:03
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FkAjSPqGRXpfyfCMJQ7dkTY_doc.png?alt=media&token=b46fe299-82bd-422f-88bd-4abb65cf4add
Description- Click on the save button, to save the changes made on policy type of frame options.

Title- Verify Domain-Specific Access
Timestamp- 04:09
Thumbnail- https://static.guidde.com/v0/qg%2Fkp3CH9tFf2bUug5S6f15FTGsq3s1%2FmSqzWX1ZJDCHrS3oNt5VEN%2FoJS6BciBdDzN538twwAJGX_doc.png?alt=media&token=8ca89956-41ee-4a2c-8e0f-10f445904740
Description- This is Application 2, which is designed to interpret the 'Allow From' policy type. Application 2 is hosted on the domain cloud.wavemaker.com. Meanwhile, Application 1 has been configured to permit frame options exclusively from cloud.wavemaker.com. As a result, Application 2 can successfully load Application 1 within its iframe. However, any applications not hosted on cloud.wavemaker.com will be unable to load Application 1 due to this domain-specific restriction.
