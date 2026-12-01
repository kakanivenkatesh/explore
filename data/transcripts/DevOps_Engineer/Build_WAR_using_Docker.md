---
Category: { Name: "DevOps Engineer" }
Module:  { Name: "Build in Wavemaker" }
Chapter:  { Name: "Build WAR using Docker" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/gRTEAqJLpiCesQCYJY95eP }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=49BD97DDB1 }
---

Title- Build WAR using Docker
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2FbsfYUszQ6dLan56aoxVCG8_cover.png?alt=media&token=c02c8064-f6f7-4f7b-82d0-3fa7b1b50277
Description- In this video, we will learn how to build a WaveMaker application using Docker to generate a WAR file. This approach helps us create consistent, isolated builds without worrying about local environment dependencies. We'll walk through the prerequisites, understand the Docker command, and finally generate the WAR file for deployment.

Title- Understanding the Prerequisites
Timestamp- 00:21
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2F52mKdUmaK1QYhrR5TCiBBs_doc.png?alt=media&token=e472ca92-7c9c-4dde-836e-2b79afbc7a81
Description- Before we begin, let's look at the system prerequisites required to build a WaveMaker project using Docker. First, make sure Docker is installed and running on your machine. You can download Docker from Docker's official website based on your operating system. Next, ensure that you already have a WaveMaker application project available locally. In our case, the project is located as highlighted here.

Title- Why use docker
Timestamp- 00:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2FghyKt5p2waKtxmdfkjUHad_doc.png?alt=media&token=8f03c930-f3fa-4266-a3ca-2bf80c32569c
Description- Using Docker to build the WAR file provides a containerized and isolated environment. This ensures consistent builds across different systems and avoids issues related to local Maven, Node, or Java versions. WaveMaker provides a preconfigured Docker image called app-builder, which includes all the required tools to build the application.

Title- Build the WAR file
Timestamp- 01:10
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2FmiAx1krzyGShXC4Uhc3Azr_doc.png?alt=media&token=eddc74f9-19b1-42da-95c3-10ac9ef00e1b
Description- Open a terminal or command prompt and navigate to the extracted project directory using the cd command. This ensures that all Maven commands are executed from the correct project root.

Title- Basic Docker Command for Building WAR
Timestamp- 01:21
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2Fg5QQuXhHVMwB5Qre4moQqH_doc.png?alt=media&token=b8db900a-d3e2-4a23-acc8-f885616c6090
Description- This command mounts your local WaveMaker project directory into the Docker container, runs the build process, and generates the WAR file.

Title- Deployment Profile Option
Timestamp- 01:30
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2FuphCsrVSRieoPfHojmVmLn_doc.png?alt=media&token=d72e1ba9-67e7-4e1a-be1d-960f88587972
Description- The -e profile=deployment option tells Docker to use the deployment profile

Title- Map your local project directory
Timestamp- 01:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2FqVNfik8WZSjwJg1VdpgkqM_doc.png?alt=media&token=9955090b-4666-47cb-9652-f9b662f9c922
Description- The -v option maps your local project directory to the container

Title- Perform the build
Timestamp- 01:40
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2F1fFt3oH5zANCcmRiJBxnju_doc.png?alt=media&token=c5a30442-7f46-4366-a7e7-0f13d0f91052
Description- The wavemakerapp/app-builder image performs the build

Title- Use correct absolute path
Timestamp- 01:44
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2FnGDGDxAVMA4gGCLoa4Bovb_doc.png?alt=media&token=bd5ea27d-7e12-4c59-95ba-32c9858a73c1
Description- For our example, the project path is highlighted here. It is Recommended to use correct absolute path.

Title- Docker command completes
Timestamp- 01:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2FmXeb7NPmuucTu65Bsorm5e_doc.png?alt=media&token=d3cb6fc3-b1da-4dbd-b972-3d3b329b5e76
Description- Once the Docker command completes successfully,

Title- WAR file is generated
Timestamp- 01:55
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2Fayd2pBUAYWnGHEXCe5pKGC_doc.png?alt=media&token=eb07c805-2198-4966-875b-8aa87f50fe70
Description- the WAR file is generated inside the project directory.

Title- Locate the WAR file
Timestamp- 01:59
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgRTEAqJLpiCesQCYJY95eP%2FrkjLoAANxqdJTAeuFnmeHR_doc.png?alt=media&token=93299226-253d-4291-8bc8-a7ab43702895
Description- You can also navigate to your project folder and locate the WAR file, which is now ready for deployment on an application server such as Tomcat.
