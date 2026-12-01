---
Category: { Name: "DevOps Engineer" }
Module:  { Name: "Build in Wavemaker" }
Chapter:  { Name: "Maven Build" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/6xnaPU78dt88y8AtsMUH2r }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=07E5BE8F68 }
---

Title- Maven Build
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2Fixruu2LcptLZALVooPLMbz_cover.png?alt=media&token=24a26e1c-06bc-4914-9b82-d3b25420b8fd
Description- In this video, we will learn how to build a WaveMaker application using Maven. This approach is commonly used in CICD pipelines and local environments to generate deployable artifacts such as WAR files and frontend assets. We'll walk through the prerequisites, project setup, profile selection and Maven commands.

Title- Maven based builds
Timestamp- 00:20
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2Fe9ZCAY7tJ9zABTFrjfPft1_doc.png?alt=media&token=3b341e89-fcd9-4fb4-973d-22f75ec16213
Description- WaveMaker allows you to build applications using Maven to generate deployable artifacts outside the Studio. This is especially useful when you want to integrate WaveMaker applications with external CICD tools or deploy them on custom servers like Apache Tomcat. WaveMaker provides Maven-based builds to support flexible and enterprise-ready deployments.

Title- Generating a WAR file
Timestamp- 00:42
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2FxhhkzcrZmTbz9j7AHhwkVz_doc.png?alt=media&token=a3e8c69e-dccc-474a-af72-228297f873e5
Description- Using Maven, you can generate a WAR file, build both frontend and backend artifacts, and also deploy frontend content separately using a CDN. In this chapter, we'll focus on generating a WAR file and building the frontend and backend artifacts. Deploying frontend content separately through a CDN will be covered in the next chapter. A link to that video is available in the description box

Title- Prerequisites
Timestamp- 01:09
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2FkgiD5AxYpM4e3YLkTsXSkt_doc.png?alt=media&token=a5dd24f4-f8f9-41bd-a474-8204536cb9fe
Description- Before starting the Maven build, ensure that your system meets the required prerequisites. Please refer to the release docs for versions. WaveMaker applications use Angular for web app and React Native for mobile apps.

Title- Fetch source code
Timestamp- 01:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2FaMiukANnzaZEEk9WGuLSai_doc.png?alt=media&token=60825a96-4afe-4dec-af44-df83f8bcd34d
Description- To build a WaveMaker project with Maven, you first need access to the project source. To fetch the source code, download the project as a ZIP file from WaveMaker Studio.

Title- Export project
Timestamp- 01:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2FjbP1E3KGNLmg5TWVZxmUfF_doc.png?alt=media&token=fbb050ce-96f2-44f6-b952-e7de08e2cfe2
Description- Next click on Download Now to download the project.

Title- Extract the zip
Timestamp- 01:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2FrJP2qBPiTS9pExnc31kk8Y_doc.png?alt=media&token=c1db6238-3f16-4383-944c-abfe5438fe55
Description- And extract the ZIP file on your local machine.

Title- Note the project's folder location
Timestamp- 01:42
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2FtUmfmmUXRjD6fjzDgKcZrc_doc.png?alt=media&token=51f11718-11fa-46b6-8815-3888e68ed3e2
Description- Once extracted, note the project's folder location. This will be used to run Maven commands.

Title- Generate a WAR file
Timestamp- 01:49
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2F4fUYr1dF7bF11fy6jpmCSz_doc.png?alt=media&token=57d1807f-9c82-4641-8879-3d432d0512a1
Description- Open a terminal or command prompt and navigate to the extracted project directory using the cd command. This ensures that all Maven commands are executed from the correct project root.

Title- Development profile is selected by default
Timestamp- 02:01
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2FcqHPdBQzzPzRKN5JnjMhAQ_doc.png?alt=media&token=3964d26a-e90b-4c80-be06-37ec041d3169
Description- Assuming as we already know in the previous video that WaveMaker projects come with two default profiles, development and deployment. If no profile is specified during the build, the development profile is selected by default.

Title- Define custom profiles
Timestamp- 02:17
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2FquzKLTBySLVRfURgYQp9He_doc.png?alt=media&token=cd7cd88f-a649-46f2-a842-c49d4b01e109
Description- You can also define custom profiles in the project settings. During the Maven build, the profile name must be prefixed with hyphen P

Title- This WAR file contains both frontend and backend components
Timestamp- 02:26
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2F3gzQKsnFcXBbLfqQMaFzqt_doc.png?alt=media&token=dcf75724-165c-4598-b1ce-cf9bc5444341
Description- This command cleans previous build artifacts, compiles the backend Java code, builds the frontend Angular application and generates a project dot war file inside the target directory. This WAR file contains both frontend and backend components and can be deployed on servers like Apache Tomcat.

Title- Building the WAR File
Timestamp- 02:45
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2F1EVZA6VEnZBBjt8JuaaVkb_doc.png?alt=media&token=4211d058-d90a-4893-9fea-61cd150aa2f7
Description- To build the application using Maven, run the highlighted command. you can also copy the same from the description link of the video.

Title- The WAR file is generated inside the project directory
Timestamp- 02:53
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F6xnaPU78dt88y8AtsMUH2r%2Fhx4yhwAfFWx3jnqCoqiVBG_doc.png?alt=media&token=ce315eef-0314-4bfb-85e2-fb67771db913
Description- Once the command completes successfully, the WAR file is generated inside the project directory. WaveMaker supports building the frontend and backend as separate artifacts. When the profile property build dot UI dot mode is set to Angular, the Maven build generates two outputs, project dot war, which contains the backend services, and UI artifacts dot zip, which includes the frontend static content. Both of these artifacts are essential for the application to function correctly. In the upcoming video we will see how to deploy these assets separately. With this step we conclude this video.
