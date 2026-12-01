---
Category: { Name: "DevOps Engineer" }
Module:  { Name: "External CI/CD in WaveMaker" }
Chapter:  { Name: "Creating a Docker Image" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/cd5Zh9cVE4nH9p8LAkjyTX }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=A70B721ABA }
---

Title- Creating a Docker Image
Timestamp- 00:00
Thumbnail- https://storage.app.guidde.com/v0/b/guidde-production.appspot.com/o/gif%2Fcd5Zh9cVE4nH9p8LAkjyTX.gif?alt=media&token=505037ea-1a59-42d3-87ef-5835f1c6972d
Description- This guide provides a detailed step-by-step tutorial on how to create a Docker Image from a Wavemaker Project zip file using a Jenkins Job.

Title- What is Docker image ?
Timestamp- 00:09
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F2scQkU3zdQCCVjhaT6Tdu3_doc.png?alt=media&token=2fea573e-e5c4-474c-aef0-2c4eec5bc810
Description- Before delving into the tutorial, let's first understand the concept of a Docker Image. What is a Docker Image ?

Title- Docker Image is a ready-to-go image
Timestamp- 00:17
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FqVtNicEBrwu3jpLxZJe2a7_doc.png?alt=media&token=f5075c3a-7a8b-4001-883c-b4c5743f12c9
Description- To put in simple terms, Docker Image is a ready-to-go image that holds all the ingredients your computer needs to run a program, making it easy to share and use software applications

Title- Why is Docker important ?
Timestamp- 00:28
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F9ADX2HNqfefcUPncngpUeq_doc.png?alt=media&token=9bd8157c-653f-4191-8e64-f5bfa60e0122
Description- Now that we've grasped the basic concept of a Docker image, let us try and understand the importance of it. To understand the importance of Docker let us take Lunchbox example

Title- Basic concepts
Timestamp- 00:39
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F7nYrWVSuWo3DWFcBHyxuv4_doc.png?alt=media&token=85f075c9-9b07-4ccc-a25c-fa3eeb3ad29c
Description- In order to make a meal, it's essential to prepare all the ingredients, cook them at the correct temperature, and allow the dish to cool down before plating it.

Title- Set up all necessary prerequisites
Timestamp- 00:49
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FbRLgzvXHQLuR7FcZr6Zfz2_doc.png?alt=media&token=5f5c297f-3337-4ef4-90d3-099d6f150fbd
Description- In the same manner, for any software application, we gather and set up all necessary prerequisites, install them, tune them as per our requirements, and deploy our code.

Title- Portability
Timestamp- 01:00
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F2K2CT6ABrkuCp57wVNPGCH_doc.png?alt=media&token=0afa1cbd-2d63-41af-aed9-bac96af97be7
Description- The issue with food consumption arises from the inability to cook the food everywhere we go.

Title- Solutions
Timestamp- 01:06
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FsKkJ67a3LLY1sYuz1vtDvb_doc.png?alt=media&token=b5e65ba8-6e4c-47ab-8555-610026e77391
Description- In order to tackle this issue, we depend on preparing fully cooked meals and storing them in portable lunchboxes. These containers ensure consistent taste and improve the efficiency of consumption.

Title- Application cannot be setup everywhere
Timestamp- 01:19
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FqRSGZf9HjQeuaaDXFZx9Vo_doc.png?alt=media&token=15b9a903-63f8-4bda-b707-243974e6335a
Description- Similarly, in the world of software development, we face a similar challenge. We can't set up our applications everywhere, but we need them to run consistently across different environments.

Title- Encapsulate everything needed to run the software
Timestamp- 01:31
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FkxyJPTZNWqgG2P4CGiB2CN_doc.png?alt=media&token=d70e3f9c-85cc-4c12-89a5-bd635f737578
Description- That's where Docker Images come in. Just like lunchboxes ensure consistency in taste and portability for our meals, Docker Images guarantee a consistent and portable environment for our software applications. They encapsulate everything needed to run the software, making it easy to deploy and maintain applications across various platforms.

Title- Jenkins Job Tutorial
Timestamp- 01:52
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FmjWzFf89n5AaBFy9w2wfS4_doc.png?alt=media&token=e9159e7e-f622-43a2-b990-59393e20d21c
Description- Now that we've grasped the significance of Docker, let's dive straight into our Tutorial.

Title- Jenkins Job Tutorial Prerequisites
Timestamp- 01:57
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FjeS7yXdfscEqrptGqLFJi9_doc.png?alt=media&token=f8696bf5-ffc1-4972-978d-631480c1db6e
Description- Before we move forward, let's first go over the prerequisites. Jenkins software, this acts as our CICD tool. WaveMaker Project Zip file, this is the file we have extracted in previous video. Dockerfile, this is a file needed to build a Docker Image. Docker registry, to store the built docker images. Setting up a Docker registry is optional; you can also utilize Docker Hub if you prefer. The installation of all the software can be completed by referring to the tutorial links provided in the description.

Title- Locate the docker file
Timestamp- 02:31
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FfFtqEbZshvmJV8tCXvAgQQ_doc.png?alt=media&token=35f54067-806e-4fc0-b025-aeb30da489e7
Description- To locate the Dockerfile after setting up all required softwares, you should perform a search within the Wavemaker Docs. The link is provided in the video description.

Title- Search for dockerfile
Timestamp- 02:41
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FfivHH9A6AW2m1982XVpZYr_doc.png?alt=media&token=0f63d6d5-945c-486b-8fe3-2323cba387d2
Description- Search for "Dockerfile"

Title- Build docker image
Timestamp- 02:43
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F7xhJ9hQ47gm2sz6E2Gg8Js_doc.png?alt=media&token=fd8d5a93-6c0f-427c-ab57-5c0c6a9a178c
Description- In the displayed results, choose "Build Docker Image."

Title- Copy the Dockerfile
Timestamp- 02:46
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fd3tvqYhirmYdLTYsWpLmgQ_doc.png?alt=media&token=a5e22b3a-299f-4398-bdb5-e840fc4fc2b7
Description- This will take you to the Dockerfile location, after identifying the appropriate dockerfile which we need to use. Click here to copy the Dockerfile that has appeared in the document website.

Title- Go to Jenkins location /var/lib/jenkins/
Timestamp- 02:58
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FgdqhpW1UgCuRswJytSYt68_doc.png?alt=media&token=06cb021e-3278-47cb-bda7-01ff790c415d
Description- Now, log in to the Jenkins instance, and navigate to the Jenkins home directory by opening the terminal and typing "cd /var/lib/jenkins/". Once you're there, create a new folder called "default_docker". Inside this folder, create a file named Dockerfile using vim as shown.

Title- Paste the content
Timestamp- 03:21
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F9i9sV5cBMtLLHidfUzEX4T_doc.png?alt=media&token=93e94f27-f810-4720-bae0-593c4e51e8ce
Description- After you open the file, paste the content of the Dockerfile that you copied from the WaveMaker documentation website.

Title- Switch to Jenkins
Timestamp- 03:28
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FgBAceTNnXGGdTcC3GBzNNA_doc.png?alt=media&token=a65c871a-a49b-438d-96bb-54ac66b512ca
Description- Once the Dockerfile is successfully placed at the desired location, now switch to Jenkins website.

Title- Click "New Item" to create a new Jenkins Job
Timestamp- 03:34
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FfJLfC7He8d1EJQTh1Fxeqr_doc.png?alt=media&token=245d09c6-048e-4c8d-9e4c-2eca5862e239
Description- To create a new Jenkins Job, click on the "New Item" option.

Title- Name the jenkins job
Timestamp- 03:38
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FsRhCfcaTdryoXvqAxV61pU_doc.png?alt=media&token=07e33ce1-32d6-46c5-8517-c64a68c6c267
Description- Now, Name the Jenkins Job as per your preferance.

Title- Choose the Freestyle project option
Timestamp- 03:41
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fci7zh5dXtfDVDpuF7hNtJQ_doc.png?alt=media&token=07e5292c-f172-4b77-a7d0-173a656fa9be
Description- Choose the "Freestyle project" option.

Title- Click OK to proceed
Timestamp- 03:44
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FuFjD6eyqSCT7ont3zaRUop_doc.png?alt=media&token=22304482-c72a-4ebe-a298-d50e9d9f5158
Description- Click "OK" to proceed.

Title- Job's configuration
Timestamp- 03:47
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fi3ejRRpB99acXy8vPU3pv2_doc.png?alt=media&token=986b3059-1df2-4b4a-83b2-9c1dc783ab37
Description- Now you will be directed to the job's configuration page. Here, choose the option "This project is parameterized" to add parameters for the job.

Title- Click "Add Parameter"
Timestamp- 03:57
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F7tF7PFeEWcQtmAxoFG5tBU_doc.png?alt=media&token=eec4661f-f762-46bf-8bee-f0963099180d
Description- Now, select "Add Parameter," and you'll see a dropdown menu with various types of parameters to choose from.

Title- Select "File Parameter"
Timestamp- 04:04
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F6oqUg48NMuNJ1Y3ZTu4Hpv_doc.png?alt=media&token=15bca3b2-fbf3-4b2c-962b-8fab5bd59783
Description- Select file parameter. This will act as a parameter that holds the WaveMaker zip file.

Title- Fill "WaveMakerZipFile"
Timestamp- 04:10
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fg2bNU4taVHyjLFhBJQTNrc_doc.png?alt=media&token=4e8ad9fd-4b4c-4e0e-8158-8dbfb3ee0724
Description- Name the variable "WaveMakerZipFile."

Title- Select "String Parameter"
Timestamp- 04:13
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fjrs2FDHmkJk9wf59X8PoRv_doc.png?alt=media&token=5caa3009-f1f1-443b-ad1c-7d92ed84594b
Description- Now, let's add another new parameter, but this time, it's a string parameter.

Title- Fill "buildProfile"
Timestamp- 04:18
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F7x41vPoUxFyyCwxdBqFDm4_doc.png?alt=media&token=1a9e58e8-d37d-4857-b211-2539f3686611
Description- Name the variable "buildProfile." This variable is used to store the particular build profile needed for running the 'maven build' command.

Title- Select "Choice Parameter"
Timestamp- 04:26
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F32dJqh5zJEHwsrYbmaLL8m_doc.png?alt=media&token=20851ebd-0221-4a2a-bf4d-afa02b20f503
Description- Now, let's add another new choice parameter.

Title- Enter "RegistryUrl"
Timestamp- 04:29
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FdZi9CKYfu55kD5dZ77DvLS_doc.png?alt=media&token=14bf5e48-a14e-49e3-aa88-69699c863a65
Description- Name the variable "Registry URL", which stores the various Docker registries that have been set up.

Title- Provide the list of available registries
Timestamp- 04:35
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fnwbtty7zH9C4bBgS7Kbc4u_doc.png?alt=media&token=c8070631-f90e-4948-8365-fd6b2fa91bca
Description- Provide the list of available registries in the designated field. With this we have configured all our variables.

Title- Select "Add build step"
Timestamp- 04:43
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fpq2pWi6KLnxmDtfuKuUFT1_doc.png?alt=media&token=5a4d7ce6-9d6f-4dcb-bb14-3058c73c1f65
Description- Now, scroll down to the Build Steps section and click on the option that says "Add Build Step."

Title- Select "Execute shell"
Timestamp- 04:49
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F1VbC2uyQcBWeJxVqiHEd8x_doc.png?alt=media&token=c381a3cb-fc64-475e-9781-25631051f12f
Description- Here, choose the "Execute shell" option to run your custom shell commands in the job.

Title- Provide custom shell commands
Timestamp- 04:55
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fd7H3yexmPh48hUPd9haE1z_doc.png?alt=media&token=f42b2b09-68b3-476a-b574-eed8e6ae0eba
Description- Here, we have to provide our custom shell commands to perform desired operations.

Title- Examine the custom shell commands
Timestamp- 05:00
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fkvq71Kk6adTAjtMW7x71U5_doc.png?alt=media&token=9836e70f-7086-4cf5-9f65-f6f699aa1417
Description- Before we move on to the next steps, let's take a moment to examine the custom shell commands outlined here. We'll break down the prepared script and make sure we understand it thoroughly before proceeding further.

Title- Unzip the file
Timestamp- 05:12
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FndV159iHWWcZjMhLb7eRAV_doc.png?alt=media&token=f9e4372a-4faf-482a-afd5-717ea2f6a0d6
Description- In this section of the script, we'll be unzipping the file and placing it in the necessary location. After that, we'll be copying our predefined Dockerfile from its original location in the system.

Title- Create a Docker image
Timestamp- 05:24
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F6MEquTqWNtvrcoZ7CiB6Vp_doc.png?alt=media&token=10a63aaa-e2e6-44f2-8adb-7fed4d14007a
Description- In this section, we create a Docker image using specific commands. The image is named after the lowercase version of the zip file, as Docker only supports lowercase names. Additionally, it is tagged with the Jenkins build number. This tagging method simplifies the process of identifying the correct Docker image version when it's running.

Title- Label the image with registry URL
Timestamp- 05:45
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FqDBJYXjJarny22q2hC95dj_doc.png?alt=media&token=c5d505b8-ee01-4a48-84df-014f50fa3347
Description- In the next part of the code, we label the image with our registry URL and then upload it. Note that this step is optional. If you have direct access to Docker Hub, you can simply build the image with the desired name and push it there.

Title- Place the custom code
Timestamp- 06:00
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fbym6pfoEBXGmvsx3TtQtWq_doc.png?alt=media&token=fdb55e1c-a737-4d71-b305-5493a3154ce9
Description- Now, place the entire custom code into the designated section.

Title- Save the changes that have been made
Timestamp- 06:04
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F8ps4XETcUwecnNVBYpmY9j_doc.png?alt=media&token=1e1b6cba-191a-4ec4-afcf-f77e5a6014e9
Description- Click the "Apply" button to implement all the changes you've made.

Title- Store the job
Timestamp- 06:08
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FckwphZAvfAxWj6ZpF87Qaj_doc.png?alt=media&token=2bc8d9a5-3d80-4762-8578-51b5aee4f8d0
Description- And then click on 'Save' to store the job.

Title- Build with Parameters
Timestamp- 06:11
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FovgZv6n7gHaGEh2cNiewWf_doc.png?alt=media&token=988bb220-0d2e-4aff-9562-a8f3f152b8bf
Description- Now, please initiate the build process by selecting the "Build with Parameters" option.

Title- Provide the WaveMaker zip file
Timestamp- 06:16
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fkx3rzw6GJhXQzGsZicRQ4A_doc.png?alt=media&token=92ad4c45-f31a-4641-a605-24969426cee4
Description- Here, please provide the zip file extracted from WaveMaker in the designated field.

Title- Provide the Maven build profile
Timestamp- 06:22
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fsh5SGsNKVyW5UWJtz4Uho1_doc.png?alt=media&token=19f6729f-7ebc-4f58-87b2-44b547a34695
Description- Provide the necessary Maven build profile for "buildProfile."

Title- Choose the Registry URL
Timestamp- 06:26
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FvG2VjHGj38z8RF3QihUb2h_doc.png?alt=media&token=7972add9-1d3c-49e6-81fd-76e0e4c8cbd8
Description- Please choose the necessary Registry URL.

Title- Select "Build"
Timestamp- 06:29
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FgYDgE5SeW7Y1gzrENy6nSE_doc.png?alt=media&token=10dbf1c0-5fa3-4a8a-89fe-2dff0f416a1a
Description- To trigger the build process, simply click on the "Build" button.

Title- Navigate to build history
Timestamp- 06:33
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FmHwtWq8PPnPK8NYSt6v6te_doc.png?alt=media&token=f318182b-a4ea-4cd0-b645-7fbbfe20d542
Description- After a successful build, you can navigate to the build history and click on the build number that just ran.

Title- Click on Console Output
Timestamp- 06:40
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2F5SeZidsNtrm2XNwmNbMFN3_doc.png?alt=media&token=e5b2d920-f0e9-4409-aef2-2c039ec6679b
Description- Now, click on "Console Output."

Title- View the output
Timestamp- 06:43
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2FusNxxpkWyPiuWBfweo1272_doc.png?alt=media&token=d61da1cd-0312-4b52-8a05-fbfd70898fb0
Description- Here, you can view the output of all the shell commands that were executed in the console output.

Title- Summary
Timestamp- 06:49
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fcd5Zh9cVE4nH9p8LAkjyTX%2Fw3AyibC9YeSrkaeJiCPMiG_doc.png?alt=media&token=b39209a1-bd17-4ffa-830d-e8f08c904f9e
Description- In this chapter, we have learnt how to build a Docker Image from a Wavemaker Project Zip File using Jenkins Job. By following these steps, you can now efficiently package your projects into Docker Images, enhancing portability and consistency.
