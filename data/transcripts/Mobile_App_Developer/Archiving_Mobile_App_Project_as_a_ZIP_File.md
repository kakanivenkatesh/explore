---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Getting Started - Mobile" }
Chapter:  { Name: "Archiving Mobile App Project as a ZIP File" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/emUXYA3VZ9JVspLvhqvKLx }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=1E6AE788CE }
---

Title- Archiving Mobile App Project as a ZIP File
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FemUXYA3VZ9JVspLvhqvKLx%2FwicfGWDDJjwCaLpLb4xhRq_cover.png?alt=media&token=751c9ead-5de5-4d44-a492-37f3e55cbfa5
Description- In this chapter, we will explore the process of exporting a Mobile App project as a zip file, a crucial step in creating platform-specific installers. WaveMaker provides support for generating Mobile App installers designed for Android and iOS devices.

Title- Export Mobile App Project as React Native ZIP
Timestamp- 00:16
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FemUXYA3VZ9JVspLvhqvKLx%2Ff1jFYtEzBakuZRREXUZxFr_doc.png?alt=media&token=6d142841-0cce-4399-8074-742482754249
Description- There are two methods for generating a zip file from a Mobile App project. We can do this from the export option within Mobile App Studio or by using the maven command. Open IT Management mobile app. We will export project as zip. Great! Lets begin. Click o Project as React Native ZIP

Title- Confirm Export Job Submission
Timestamp- 00:38
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FemUXYA3VZ9JVspLvhqvKLx%2FgjocVmcaPtaUC7mK6GeQic_doc.png?alt=media&token=06352009-1efb-47e5-a965-432738a0399d
Description- The job status dialog will appear, conveying that the request is successfully added to the queue. Please check the progress in the Job section. Click on OK.

Title- Download the Generated ZIP from Jobs
Timestamp- 00:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FemUXYA3VZ9JVspLvhqvKLx%2Fu7BZdp4tjNk7CKvWv2A3pb_doc.png?alt=media&token=9ee55caa-16be-4067-a48f-da830029763d
Description- This action will starts a job. When the job is completed, you can download the zip by clicking on the Download icon, as shown here. Another way to Export the Zip is by using Maven Command. This would be useful if you are working outside Mobile app Studio. Get the mobile app project into your machine by following any of the methods. That is either by exporting the mobile app project zip and extract the zip. Or you can also execute git clone command to get the project from a git repository which is commonly used across the development team.

Title- Clone the Mobile App Project Repository
Timestamp- 01:27
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FemUXYA3VZ9JVspLvhqvKLx%2FvR94gMa73etAkmyRss48GH_doc.png?alt=media&token=c27a851c-9d9b-4764-8be9-a735fed42d8c
Description- The git clone repo_URL command is a widely used Git command for cloning a repository from a remote Git server, such as GitHub, GitLab, or Bitbucket. It allows developers to obtain a copy of the entire project, including its version history and source code. To clone a Git repository, you would typically run the command highlighted here in your terminal or command prompt. repo_URL should be replaced with the actual URL of the Git repository to be cloned. Please install the highlighted prerequisites to support maven build.

Title- Install Maven and Required Prerequisites
Timestamp- 02:01
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FemUXYA3VZ9JVspLvhqvKLx%2FwZDyJ7o5zc2Y7pLVLCRtKS_doc.png?alt=media&token=2302f69c-05e8-4e4b-90fb-d4616050ea86
Description- Certainly, setting up Maven for a build involves Maven Installation. Please download and install Maven on your system. Maven relies on Java, so make sure you have the Java Development Kit (JDK) installed. Set the JAVA_HOME environment variable accordingly. Maven build involves fetching dependencies from a Git repository. Please also install Git and you may also install IDE, preferably IntelliJ IDEA Add Java and Maven to 'Path' environment variables.

Title- Run Maven Command to Generate ZIP
Timestamp- 02:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FemUXYA3VZ9JVspLvhqvKLx%2F9MqApLM6edpTUwn788b4Q9_doc.png?alt=media&token=1d644597-0bbc-4e50-8bd1-e25be19f2039
Description- Execute the command shown here. Here URL is the application server URL. The mobile installer that is to be generated, will make backend calls to the URL specified.

Title- Locate the Generated Mobile App ZIP File
Timestamp- 02:46
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FemUXYA3VZ9JVspLvhqvKLx%2FjQrpXF4MHVAPwA88hhb7gT_doc.png?alt=media&token=1db90c7c-fe19-4a30-b246-b22bb8351120
Description- After executing the command highlighted here, the mobile app project zip can be found at the shown location. With this step we conclude this video. We learnt to create a zip from a mobile app project which can be done in multiple ways. We learnt to initiate the export process. Mobile app Studio will bundle the project into a zip file, which contains the necessary files and resources to build platform-specific installers. The zip file can be used to generate Android and iOS installers separately. We will see how to Build mobile app installers using AppChef in the next chapter.
