---
Category: { Name: "DevOps Engineer" }
Module:  { Name: "Deployment" }
Chapter:  { Name: "Static UI Deployment with CDN" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/cWTkj6Nur1uW3Vew2YwwuV }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=49E878DE75 }
---

Title- Static UI Deployment with CDN
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2FbvAjvZrNnowsgfUxCG1mfo_cover.png?alt=media&token=84b10f30-72dc-4702-8911-cb67e155f3d3
Description- In this video, we will learn how to deploy the frontend and backend of a WaveMaker application separately. Deploying these components independently is a recommended approach for enterprise deployments, as it improves scalability, performance, and flexibility.

Title- Why Deploy UI and Backend Separately?
Timestamp- 00:16
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2Fvw2CSXkFHKsHqadAmtJ9jQ_doc.png?alt=media&token=872f4ed4-10ef-40ce-80cd-814189eeba6e
Description- By deploying the frontend and backend separately, you can host the User Interface on a static content server or a CDN, while deploying the backend on an application server like Apache Tomcat. This approach allows faster User Interface load times, better caching using CDN, and independent scaling of frontend and backend services.

Title- Deploy WM frontend to AWS
Timestamp- 00:38
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2F4CWE4j6SVEjtdXb2HZqq2P_doc.png?alt=media&token=87839c91-0d03-4e9d-9273-948d85a33526
Description- In this video, we will walk through how to deploy WaveMaker frontend artifacts to AWS using Amazon S3 and CloudFront. Deploying static content to a CDN significantly improves user experience. AWS CloudFront serves content from edge locations closest to the end user, reducing latency and improving load times. It also offloads traffic from your backend server, making your application more scalable and reliable. In this tutorial, we will use Amazon S3 as the origin and CloudFront as the CDN.

Title- Create an Amazon S3 Bucket
Timestamp- 01:15
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2FkBwb5PmfmnF96thRJpDnmj_doc.png?alt=media&token=f2a62280-687b-465b-a13f-588d626ccc6b
Description- Let's start by creating an Amazon S3 bucket. Sign in to the AWS Management Console and open the Amazon S3 service. Click on Create bucket, provide a unique bucket name, and select the region where you want to host your static content. In the bucket settings, configure Block Public Access according to your security needs. Next, go to Bucket Properties and enable Static Website Hosting. Set index dot html as the index document and optionally configure an error document. This bucket will act as the origin for your CDN.

Title- Configure CORS for S3 (If Required)
Timestamp- 01:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2FiUKebmQeBfepbgWLTJJJsC_doc.png?alt=media&token=cc3619e1-6464-44c7-a377-fe59ef6a8edc
Description- If your frontend is served from a CDN domain and your backend runs on a different domain, CORS configuration is required. In the S3 bucket permissions section, add CORS rules to allow access from your application domain. This ensures that browser requests from the frontend to backend APIs work without cross-origin issues.

Title- Configure Origin Access Identity (OAI)
Timestamp- 02:13
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2FdJj4BxPyqbw9SR4fGTiveQ_doc.png?alt=media&token=00b4ccd5-c724-432f-9dd0-dbe09c4124bf
Description- To secure your S3 content, we configure an Origin Access Identity, or OAI. An OAI allows CloudFront to access private content in your S3 bucket while preventing direct public access to S3 objects. Open the CloudFront console, go to the security section, and create a new Origin Access Identity. This identity will later be associated with the CloudFront distribution.

Title- Create an Amazon CloudFront Distribution
Timestamp- 02:41
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2FrxkqyMJrcZ7QGWHYLV9GBb_doc.png?alt=media&token=ef6a8b57-bdd3-43b6-bd13-d894af95daa4
Description- Now let's create the CloudFront distribution. In the AWS CloudFront console, click Create Distribution and choose Web as the delivery method. For the Origin Domain Name, select the previously created S3 bucket. Enable Restrict Bucket Access and choose the existing Origin Access Identity. Allow CloudFront to update the bucket policy so it can read objects securely from S3.

Title- Configure Cache Behavior Settings
Timestamp- 03:09
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2F7HVh87mQgtKy1a42uw2fWQ_doc.png?alt=media&token=ae4b25af-89b1-4a87-91cd-f79f34ef5d06
Description- Next, configure the default cache behavior. Set the viewer protocol policy to redirect HTTP to HTTPS for better security. Allow HTTP methods such as GET and HEAD, and if required, OPTIONS. Choose a managed cache policy like CachingOptimized for better performance. These settings ensure that static assets are cached efficiently at edge locations.

Title- Distribution Settings and Creation
Timestamp- 03:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2Fk539Vt9Bbj6KK1jXMomyMC_doc.png?alt=media&token=84d92ad5-64f6-4577-9224-5b6bc8047a29
Description- In the distribution settings, select the appropriate price class based on your performance requirements. You can use the default CloudFront certificate or upload a custom SSL certificate if needed. Once all settings are configured, click Create Distribution. CloudFront will take a few minutes to deploy the distribution globally.

Title- Build and Deploy Static Content from WaveMaker
Timestamp- 03:55
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2FffSGzLp8sc5WNwB5wxMX3J_doc.png?alt=media&token=46ae310d-297a-4e9f-bf9f-b171bb1e0cf5
Description- Now let's generate the frontend artifacts from the WaveMaker application. To know more about how to build the application and generates the deployable artifacts, please refer to the videos provided in the description link. The two artifacts generated in the target folder are ui-artifacts dot zip for frontend static content and project dot war for backend services.

Title- Upload UI Artifacts to S3
Timestamp- 04:19
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2FbcvoQ9t6wCCtJTM5eT3zh8_doc.png?alt=media&token=da79019b-549c-4932-b071-09699abdbfd7
Description- Extract the ui-artifacts.zip file. Upload the extracted files and folders to the root of your S3 bucket. These files will be served to users via CloudFront.

Title- Configure CDN URL in WaveMaker
Timestamp- 04:31
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2Fu3ZGWqcpsctLXitft1HBXj_doc.png?alt=media&token=4028d46f-aba3-4585-9f4d-3c17125fad71
Description- Next, configure the CDN URL in your WaveMaker application. Set the app.cdnUrl property using one of the supported methods: As a Maven build parameter, As an environment or system property, Or directly in the deployment profile. This tells the application to load frontend assets from the CDN instead of the backend server.

Title- Deploying the Backend WAR File
Timestamp- 04:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2FajWbBBYu9au68Gh4B4Z22h_doc.png?alt=media&token=a837c81b-35b8-4cbf-bcda-fa656be60eff
Description- Finally, deploy the project.war file to your application server. Copy the generated WAR file from the target folder and place it inside the webapps directory of your Apache Tomcat server. Once copied, start or restart Tomcat. Tomcat automatically deploys the WAR file and makes the backend services available. To know more about the process, please refer to the video in the description link.

Title- Access the application
Timestamp- 05:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FcWTkj6Nur1uW3Vew2YwwuV%2FfWm1ijZhsjxhWKC4J5Qa6j_doc.png?alt=media&token=a881b475-e411-42c3-a0f5-8895e9e2b7f3
Description- Once deployment is complete, access the application in your browser. Verify that static assets like JavaScript, CSS, and images are loading from the CloudFront domain, while API calls are handled by the backend server. This confirms that your frontend and backend are successfully deployed separately.
