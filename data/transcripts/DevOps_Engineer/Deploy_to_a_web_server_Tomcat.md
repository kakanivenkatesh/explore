---
Category: { Name: "DevOps Engineer" }
Module:  { Name: "Deployment" }
Chapter:  { Name: "Deploy to a web server- Tomcat" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/teA2LUHMm9LzUMhAx8HNGA }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=6711D33F23 }
---

Title- Deploy to a web server- Tomcat
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2FwyhsiJcyqaV5amFDgtsEEG_cover.png?alt=media&token=0d062454-6233-44d9-b447-a00fc6162623
Description- In this video, we'll learn how to deploy a WaveMaker application as a single WAR file on an Apache Tomcat server. We'll walk through the different ways to deploy the WAR file using Tomcat.

Title- Understanding WAR Deployment in WaveMaker
Timestamp- 00:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2FatK9TVw6FR8ZC6c5LVWHBt_doc.png?alt=media&token=976d8e41-cf9f-44e0-bffe-ae2e379b07e8
Description- WaveMaker applications can be exported as a WAR file, which can be deployed on any standard Java web server such as Apache Tomcat. This approach is ideal for enterprise deployments where applications need to run outside WaveMaker Studio on custom infrastructure.

Title- Prerequisites
Timestamp- 00:30
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2F2H1FcWaEes7F4RjAkY4eA2_doc.png?alt=media&token=92c1e3b1-3823-4875-969d-c00e893d0d45
Description- Before deploying the application, ensure the following prerequisites are met. First, Apache Tomcat is installed and running. Second a tomcat user exists with the manager role.

Title- WaveMaker application WAR file
Timestamp- 00:43
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2FtvX38gLPpLyzP9DY4hgWSt_doc.png?alt=media&token=0fff11ad-9417-4da3-b811-73935bf61137
Description- And the WaveMaker application WAR file is already generated and available for deployment as shown here.

Title- Deployment Options Overview
Timestamp- 00:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2F3KRy1mwqXDEQ4eCUQGRoz5_doc.png?alt=media&token=aa94d8b3-ffd0-44cb-bc40-5bb8a0b0d68b
Description- There are two common ways to deploy a WaveMaker WAR file on Tomcat. The first is by deploying it through the webapps folder, and the second is by using the Tomcat Manager application. In this video, we'll focus only on the first approach that is deploying the WAR file via the webapps folder.

Title- Navigate to the Tomcat webapps
Timestamp- 01:09
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2F45q1DDe6kqT49z3WfUBZg5_doc.png?alt=media&token=517cd126-f27b-43e4-ad86-77091a004de7
Description- Open your terminal and run the highlighted command to navigate to the Tomcat webapps folder.

Title- Confirm that you're in the correct directory
Timestamp- 01:14
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2F9UooiMeFx3Hc5boPHPuxA3_doc.png?alt=media&token=ce33139f-d6ee-491a-a24c-ab73759ea65e
Description- Confirm that you're in the correct directory by running the pwd command. You should see the full path to the Tomcat webapps folder.

Title- Copy the WAR file
Timestamp- 01:22
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2FiTEBg7cHyDPoi5k1WX3rpB_doc.png?alt=media&token=ae7871c0-81b3-40c5-b393-5cccd702bd48
Description- Next, copy the WAR file into the webapps folder. The dot at the end of the command represents the current directory.

Title- Confirm the WAR file was copied successfully
Timestamp- 01:29
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2Fvv1ByUBDJSboSe1d6nJpVX_doc.png?alt=media&token=687fe01a-b468-4118-a06c-de62831e13db
Description- To confirm the WAR file was copied successfully, list the contents of the directory using the ls command.

Title- Verify the WAR file
Timestamp- 01:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2F4R4GK2wmdTVnWqdEku8G9N_doc.png?alt=media&token=fb335f1e-615f-4fea-9e3f-ffe9156cce99
Description- Verify that the WAR file has been copied successfully. You should now see LeaveManagement.war along with folders like docs, manager, and ROOT.

Title- Navigate to the tomcat bin directory
Timestamp- 01:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2FqxDhMCvbDUBtPVr8KNeEre_doc.png?alt=media&token=89031ba6-ef4c-4498-8033-27ac0c5b61fa
Description- Next, navigate to the Tomcat bin directory. This is where you can start or restart the Tomcat server.

Title- Start Tomcat server
Timestamp- 01:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2F3jWAiWmFM1DD9cE5jo9Mde_doc.png?alt=media&token=89380aa2-fcd8-469a-8927-d46ebfeca7df
Description- Start the Tomcat server by executing the startup.sh script from the bin directory.

Title- Tomcat will start running in the background
Timestamp- 02:02
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2FfVYmWXpvwNEbf58BpWCsVQ_doc.png?alt=media&token=04cb5825-06b7-4aeb-9856-63288a2edf5b
Description- Once the command executes successfully, Tomcat will start running in the background.

Title- Auto-Deployment Verification
Timestamp- 02:07
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2FrFTwoFRwFGizAvgMVAb6GF_doc.png?alt=media&token=d05b007f-d18c-4770-ba8f-b4790280e69a
Description- Now wait for about 10 to 20 seconds to allow Tomcat to complete the auto-deployment process. Once the server has started, run the highlighted command to list the contents of the webapps directory. You should now see a new folder named LeaveManagement. This confirms that the application has been successfully deployed on Tomcat.

Title- Deployment is complete
Timestamp- 02:30
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FteA2LUHMm9LzUMhAx8HNGA%2F2TeChfQ2vBs4xua1D9zBNj_doc.png?alt=media&token=34f5237b-3586-4800-8b37-4113465c97d6
Description- Once the deployment is complete, open your browser and navigate to the URL as highlighted here. In the address bar, enter localhost on port 8080, followed by the application name LeaveManagement. You should now see the application login screen, confirming that the application is running successfully.
