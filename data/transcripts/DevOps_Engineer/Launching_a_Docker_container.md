---
Category: { Name: "DevOps Engineer" }
Module:  { Name: "External CI/CD in WaveMaker" }
Chapter:  { Name: "Launching a Docker container" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/uGfhgoGHqk3wkGMPKAkkFR }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=95C3EB9B02 }
---

Title- Launching a Docker container from Docker Image: Jenkins Job Tutorial
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F4nBEbTb9vUq4F7UH9heJhw_doc.png?alt=media&token=e0a20593-ba8d-479c-9b1c-a2a783d164f4
Description- Hi there !, In this guide we will walk you through the step-by-step process of creating a Docker Container from Docker image using a Jenkins Job

Title- What is a Docker Container?
Timestamp- 00:09
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F9oVyxgyBPCfNHEnQqAJNpC_doc.png?alt=media&token=4a311f88-01d6-403a-9700-867941ced6b5
Description- Before we delve into the tutorial, let's first understand what a Docker container is.

Title- A Docker container is a portable
Timestamp- 00:15
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FhpWgGkbrfQDc9iMT93Bvdc_doc.png?alt=media&token=b2197156-9d9d-4870-9b52-d0a300658dbc
Description- What is a Docker Container ?, A Docker container is a portable and self-sufficient software package, built from a Docker image, that can run applications consistently across different environments.

Title- The distinction between a Docker container and an image
Timestamp- 00:27
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F4L5iz3E7eoTasHs8WU5eg4_doc.png?alt=media&token=8967d186-32ae-4a41-8078-c71e28033302
Description- Now that we've grasped the concept of a Docker container, let's dive into understanding the distinction between a Docker container and an image. A Docker image is like a ready-to-go software package that contains everything an application needs to run. A Docker container, on the other hand, is like a live, running copy of that image. It holds the application and its required parts, all neatly separated from the host computer it's running on.

Title- Docker Container Vs Docker Image
Timestamp- 00:54
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F9dxjV6QpALWMrWgjMd4SFg_doc.png?alt=media&token=05613057-85ce-451b-9be8-76ce15008be4
Description- To put it in simpler terms, first, you build a Docker image using a file called Dockerfile. This image acts as a packaged set of instructions and software. Then, with this image, you create a Docker container. This container is like a closed box that runs independently.

Title- Navigate to the Jenkins Website
Timestamp- 01:12
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FehJhmTYoieUAysABsi9QwB_doc.png?alt=media&token=f06f0737-206f-448a-8c67-4d94d7a00ea1
Description- Now that we have a grasp of what a Docker container is, let's transition over to the Jenkins website to begin the tutorial.

Title- Select "New Item"
Timestamp- 01:19
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FcE1oQwF6s8v4hCD55tS2QJ_doc.png?alt=media&token=37b31ead-e326-40fd-9e69-7dbdc74b3560
Description- To create a new Jenkins job, simply click on "New Item."

Title- Provide "Deploy_WaveMaker_Docker_Image"
Timestamp- 01:23
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FosJTV15Hj5MeYmzgMwf7p1_doc.png?alt=media&token=4e50fa04-aad9-4c81-aea3-e82381b21948
Description- Name the Jenkins Job as per your preferance

Title- Select "Freestyle project"
Timestamp- 01:26
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FqsbAewp4J9G7ee5M9RdCTW_doc.png?alt=media&token=31eb5075-ae73-49c5-a5dc-f8e80c0fe064
Description- Choose the "Freestyle project" option

Title- Select "OK"
Timestamp- 01:29
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FvyuqmyudYcmw6nMWDjHNMa_doc.png?alt=media&token=4c4ec8e4-d10d-4f96-b00f-2f76ff9b9e33
Description- Click on the "OK" to proceed

Title- The project is parameterized
Timestamp- 01:31
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FpHi3g4cRShjcqXJumQxWai_doc.png?alt=media&token=4b9c8fd0-4d64-43c3-bf94-cf09fde713d5
Description- Now you will be directed to the job's configuration page. Here, choose the option "This project is parameterized" to add parameters for the job.

Title- Select "String Parameter"
Timestamp- 01:41
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F8SuYexS7QcGsVggQJVHPVa_doc.png?alt=media&token=9b398606-c9ea-4a9e-a471-38492d2a39c9
Description- Now, let's add a string parameter

Title- Name the variable "ContainerName"
Timestamp- 01:44
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FoEB976gPVM1jMpAK8wKSER_doc.png?alt=media&token=3836dc47-9ecb-4b73-9702-7c72dd0a9ca2
Description- Name the variable "ContainerName," which will serve as the identifier for your Docker container.

Title- Add Choice Parameter
Timestamp- 01:50
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2Fq56cc2W33bs7W3kaUnkqYi_doc.png?alt=media&token=9cb7c14c-fdcc-40b0-bfd8-c8460450918e
Description- Now, let's add another new choice parameter

Title- Provide "ImageName"
Timestamp- 01:53
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2Fe96n3JirqqrmAisnvHKBDE_doc.png?alt=media&token=e547ebb2-c508-4dd2-87c7-d7b280aa0b71
Description- Utilize the variable name "ImageName" to store the name of the Docker image that was created in the previous steps.

Title- Add new string parameter
Timestamp- 02:00
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F1SKRh96qTZ5P4BZo7CSxT6_doc.png?alt=media&token=8869e8df-8e98-4796-a084-dd993f55dac9
Description- Now, let's add another new string parameter

Title- Name the variable "TagVersion"
Timestamp- 02:03
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FsXCK5d7wVgFwCzhaFih7WX_doc.png?alt=media&token=b5e6f70e-8b58-42c1-9c68-f2da4462f0c8
Description- Name the variable "TagVersion", to hold the value of the tag for a Docker image that you've created in earlier steps.

Title- Add another string parameter
Timestamp- 02:10
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F9Ku7U47EDXEQtwkuVz2jsW_doc.png?alt=media&token=b33628a5-7a80-451a-ae0b-1ea4327411a7
Description- Now, let's add one more new string parameter

Title- Set the variable name "projectServerPort"
Timestamp- 02:13
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FuMSSHMKnrFUsaBmPUqr4Q3_doc.png?alt=media&token=76927fb1-116e-46ee-88b7-e7b970623b95
Description- Set the variable name to "projectServerPort," and this will represent the port where your WaveMaker Project will be deployed.

Title- Add parameter
Timestamp- 02:20
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2Fk1ff8JAafNeR44qoC4J8L1_doc.png?alt=media&token=1d5ba148-c3c6-425d-8cab-f9c815e0d02c
Description- Alright, let's add our final parameter, but this time, it's a choice parameter.

Title- Name the variable "Registry URL"
Timestamp- 02:25
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F7jvWDdQ6PGr1UfspKi87BG_doc.png?alt=media&token=b89007ae-f1c1-4fec-abd6-27ff6ac98168
Description- Name the variable as "Registry URL", this holds the various Docker registries that have been set up. These registries are the sources from which the images will be pulled. Make sure same registry was used while building the image. With this we have configured all our variables required for the Job.

Title- Add build step
Timestamp- 02:45
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2Fixtj8ibXiSGyZ1KQuYf1MF_doc.png?alt=media&token=ce780c1c-6d0d-40e2-bbbb-9a69bea05d53
Description- Now, move your cursor down the page and then click on "Add build step."

Title- Execute shell
Timestamp- 02:50
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2Fcymym77V8v7JQBaHiyt1hL_doc.png?alt=media&token=d71ad50e-07ad-48ac-bd32-d67cb2abbef0
Description- Now, choose the "Execute shell" option to run your custom shell commands in the job.

Title- Examine the custom shell commands
Timestamp- 02:55
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FgV2hv3yMTXutrAeWsnJXTJ_doc.png?alt=media&token=71ecfd75-4c23-42d5-843a-75f31f4576e7
Description- Before we move on to the next steps, let's take a moment to examine the custom shell commands outlined here. We'll break down the prepared script and make sure we understand it thoroughly before proceeding further.

Title- Obtain the Docker image
Timestamp- 03:07
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F6zjsJkVWZGHyELZaYGB118_doc.png?alt=media&token=ca290912-3846-4ef2-8f3a-9ea7bb86530b
Description- In this section of the script, we're obtaining the Docker image from the specified Docker Registry.

Title- Execute the docker run command
Timestamp- 03:13
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FkHfbE8bhdPbEKGrmXxjZgL_doc.png?alt=media&token=7fcd72e7-9db6-49ba-975b-77cabaa59290
Description- In this next of the script, we execute the 'docker run' command to start the container. The server port specified in the parameters is linked to the Tomcat server running inside the Docker container.

Title- Retrieve the war file
Timestamp- 03:24
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FeXpaNcw4tKY5N8FCHqp1s8_doc.png?alt=media&token=d3dfffc5-0210-48bb-96b2-c9d0349d370b
Description- In this last part of the code, we retrieve the war file from the container and then construct the URL of the application. Finally, we print this URL in the Console Output.

Title- Place the custom code
Timestamp- 03:36
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FfJMHs2fYPPZs9XWN8EY6vc_doc.png?alt=media&token=51f5d209-9b87-456f-8b84-a949f2a9fd23
Description- Now, Place the entire custom code into the designated section.

Title- Apply the changes
Timestamp- 03:41
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FeiruLyRvCFAG9HAhWJXqSZ_doc.png?alt=media&token=c3714c42-f51a-418f-98ea-12369650a756
Description- Now, click the "Apply" button to implement all the changes you've made.

Title- Store the job
Timestamp- 03:45
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FwRiPY986oWffHuyFzZJFbh_doc.png?alt=media&token=d25fc2f8-af98-4c86-8ad0-550f0895db6b
Description- And then click on 'Save' to store the job.

Title- Select "Build with Parameters"
Timestamp- 03:48
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FhUrLrgMb4mm2eLsVJXRdQX_doc.png?alt=media&token=ae8c04c3-35a5-4895-a8ea-9fb601b2dd62
Description- Now, Initiate the build process by selecting the "Build with Parameters" option.

Title- Fill out the variables
Timestamp- 03:54
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FtUWRyZY8pokmfMr8xbZP61_doc.png?alt=media&token=a3e016cc-5f08-45d5-a8eb-40879bcbc8cc
Description- Then, Fill out the variables according to your needs for this Jenkins job.

Title- Trigger the build process
Timestamp- 03:58
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F5NyvGLemrurNWdURk8AX2o_doc.png?alt=media&token=5020db24-9038-4dca-aa63-941941469438
Description- Finally, To trigger the build process, simply click on the "Build" button.

Title- Navigate to Build History
Timestamp- 04:03
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2F53b9G7kk3yr1jUDDdgQrmk_doc.png?alt=media&token=3fc326ff-070d-479c-a0fc-eb0fce53ae29
Description- After a successful build, you can navigate to the build history and click on the build number that just ran.

Title- Console Output
Timestamp- 04:10
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FciVaEKkNSfxvDGSVgHVTGj_doc.png?alt=media&token=a8df2307-f76e-4fd3-a388-c4d0fa2b46ed
Description- Now, Click "Console Output"

Title- View Shell Command Output
Timestamp- 04:13
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FwEyS9tnA9CtsMoXUJ72RxF_doc.png?alt=media&token=71bc3b52-cca4-4fa1-936e-e72a80a8af9c
Description- In Here, you can see the Output of all the custom-shell comands that are written

Title- Access the WaveMaker Project URL
Timestamp- 04:18
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FjDQ4HdMigd53hWAiwn7krW_doc.png?alt=media&token=878d11ca-302b-4c04-9746-ac2ce892b405
Description- In the same Console output, you'll find the project URL where it's deployed. Simply click on this URL to access the WaveMaker Project

Title- Verify the deployed app
Timestamp- 04:27
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FugEAG1FnnD9aTUWKnCoi7S_doc.png?alt=media&token=2cbdce61-f2d3-4894-92e6-099a3a2ca694
Description- Now, you can verify the deployed WaveMaker Application here. Just a quick heads-up, this deployment is currently set up on localhost for the demo. However, you can also do this on any cloud instance. By running the provided script on those instances, users can deploy their applications with domain mapping, you need to make few minor tweaks in the script to customize your configuration.

Title- Summary
Timestamp- 04:52
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2FuGfhgoGHqk3wkGMPKAkkFR%2FvwU3YAGkDsbiFWDAbkx2Vb_doc.png?alt=media&token=25902cff-eeeb-4f2a-b255-61a167a09e1c
Description- With this, we have successfully learned how to build a Docker Image from WaveMaker ZIP file, deploy the application by creating a Docker container. By following these steps, you can now efficiently package your projects into Docker Containers.
