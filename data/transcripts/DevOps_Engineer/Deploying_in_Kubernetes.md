---
Category: { Name: "DevOps Engineer" }
Module:  { Name: "External CI/CD in WaveMaker" }
Chapter:  { Name: "Deploying in Kubernetes" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/c4tYoPJ8PkoLqcoPcFHXLJ }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=B0B06E2B64 }
---

Title- Deploying in Kubernetes
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2F8tJrAiUE6k6oAxESdSp59U_cover.png?alt=media&token=fddcfccd-27ff-4500-b7b4-1126af26b6f8
Description- Hi there !, This guide offers an overview of deploying our Wavemaker Project using Kubernetes

Title- Understand the concept of a Kubernetes
Timestamp- 00:06
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2FhPa3qT9Kd6KTwsCLAdiDLG_doc.png?alt=media&token=da0e560b-9e12-46f9-b40e-3bdaa654159f
Description- Before delving into the overview, let's first understand the concept of a Kubernetes. What is Kubernetes ?

Title- What is Kubernetes ?
Timestamp- 00:13
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2FiG2XXGLKyBgYKRdUgxASB2_doc.png?alt=media&token=7927d3d6-b39d-4469-965d-fa10cd5ba506
Description- Kubernetes is an open-source container orchestration platform for automating the deployment, scaling, and management of containerized applications. In other words Kubernetes is a service that dynamically adjusts deployment architecture based on real-time requirements, optimizing resource allocation and scaling as needed.

Title- Why is Kubernetes important ?
Timestamp- 00:34
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2FtvYK9Mia6tpUD2MyEAWGLU_doc.png?alt=media&token=22acedf4-c39e-40e1-9237-712767720805
Description- Now that we have a foundational grasp of Kubernetes, let's delve into an example to comprehend its significance.

Title- Kubernetes ensures that an application can handle varying workloads
Timestamp- 00:41
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2FroUrFPuWBBUduGUt2QY1Rz_doc.png?alt=media&token=3d677146-8cad-417d-9027-408111caf478
Description- Imagine Kubernetes as a city security planner for your computer applications. Just like a security firm needs to adapt to different events, such as rush hours or quiet nights, Kubernetes ensures that your applications can handle varying workloads.

Title- Surge in demand
Timestamp- 00:56
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2FwotDRCKvqkbYwL6q4svYX2_doc.png?alt=media&token=2e5619e1-5b23-44e5-8a63-0467b28b7b26
Description- During a surge in demand, it's akin to a city planner promptly deploying more security cars and personnel.

Title- Kubernetes adds additional pods
Timestamp- 01:02
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2Fwm9wvg7Z5G5G5M1h8b7Gbh_doc.png?alt=media&token=84be4b4e-da9e-415a-9d18-be75861a6797
Description- Similarly, Kubernetes adds additional pods to the server where the code is deployed, facilitating the effective handling of increased user demand by the application. In the Kubernetes context, envision a pod as a fundamental unit containing one or more interconnected software applications, resembling a cohesive package of programs.

Title- Optimize resources
Timestamp- 01:24
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2FnWzAwN87QLZUg7oo3MegYp_doc.png?alt=media&token=9f67190c-5999-4bc8-af9d-e1da104f5e91
Description- On the flip side, during low activity periods, a savvy security event planner recalls security personnel and grants leave to optimize resources.

Title- Use resources effectively
Timestamp- 01:34
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2F4WyeSAVNcuXZFjZ2C3fsop_doc.png?alt=media&token=14ddd2cc-d5f4-44b0-966c-084b859a99c4
Description- Similarly, Kubernetes dynamically downsizes pods to use resources effectively. These dynamic adjustments enable applications to use resources efficiently and stay cost-effective. Having gained an understanding of Kubernetes and its significance, let's now explore an overview of the deployment process using Kubernetes.

Title- Kubernetes Deployment Prerequisites
Timestamp- 01:55
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2Fot2yphJZNNCe5ti3A8gm5u_doc.png?alt=media&token=b0ce078e-f568-4231-bc78-9431978abbdb
Description- Before proceeding, let's review the prerequisites: WaveMaker Studio, where the application is developed. A publicly hosted VCS like Github, for maintaining our application's codebase. AWS CodePipeline and AWS CodeBuild access, serving as our CICD tools. Kubernetes Cluster, serving as our infrastructure for deploying the application. Kubernetes Manifest files, which are configuration files facilitating cluster configuration and scalability as needed. The installation of all the prerequisites can be accomplished by referring to the tutorial links provided in the description.

Title- Kubernetes Deployment Workflow
Timestamp- 02:36
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2F8XZ9dqNbpqCfUTUAA5UYPn_doc.png?alt=media&token=40df4480-dfe0-4116-8165-4ff6a153a451
Description- Now that we've covered the prerequisites, let's dive into the workflow for executing the Kubernetes deployment. Initially, we develop our project in WaveMaker Studio.

Title- Kubernetes manifest files
Timestamp- 02:46
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2FmU8rSxQxQphsWpMo8ZByYC_doc.png?alt=media&token=7fda24ae-4510-4385-9087-25604353f768
Description- It's crucial to include Kubernetes manifest files in the WaveMaker Application so that we can utilize them in the later stages of the deployment.

Title- Development is complete
Timestamp- 02:55
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2FpdvoKSRiMfoohNEg5RXYSS_doc.png?alt=media&token=7e48ccd8-4f72-4eb7-8fa6-2ea1137664d0
Description- Once development is complete, we push the code to an external publicly hosted VCS, such as GitHub.

Title- Code is pushed to GitHub
Timestamp- 03:02
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2FrYFRxeJeS7MP79Ku5z4PEA_doc.png?alt=media&token=5497d0b0-c756-49d8-9f63-0cd02e2fcda7
Description- Now that the code is pushed to GitHub, we need to set up a hook to AWS CodePipeline. This hook is configured such that whenever there is a push operation in the GitHub repository, the pipeline is automatically triggered.

Title- AWS CodePipeline
Timestamp- 03:15
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2F5vHwwawKjwN6GW1jAJLyRe_doc.png?alt=media&token=749ec373-8529-461e-b03f-69b05f339411
Description- With the Git hook configured, each time new code is pushed into the GitHub repository, it will trigger AWS CodePipeline, subsequently initiating the AWS CodeBuild job.

Title- Code Build
Timestamp- 03:28
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2F24NEiJHFxhwiXCBSYgwyNB_doc.png?alt=media&token=4e465784-1088-468a-902c-a44bf264ec26
Description- This AWS Code Build Job configuration is designed to read the codebase from GitHub, build a Docker image, and then push this image into AWS ECR, an image registry.

Title- Docker image is pushed
Timestamp- 03:39
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2F5DRKUvJmmgP38LpG5NkorM_doc.png?alt=media&token=66e8df61-ab60-44a9-8837-b23383161369
Description- Once the Docker image is pushed, the job is set up to upload all necessary static content to AWS CloudFront, serving them from CloudFront rather than the application.

Title- Access the Kubernetes manifest files
Timestamp- 03:49
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2FuXs7UpHj2NvSBtKEAWeg9Q_doc.png?alt=media&token=3d533d4f-8242-4871-b436-d1ba3a2335cc
Description- Now, this job is accessing the Kubernetes manifest files that are present in the codebase.

Title- The application is deployed
Timestamp- 03:55
Thumbnail- https://static.guidde.com/v0/qg%2FWfx8VNJBNSbIGYl3gtTRklduBUI2%2Fc4tYoPJ8PkoLqcoPcFHXLJ%2Fb8oTFpTTFAebBn6Z28ZPak_doc.png?alt=media&token=a8f9665e-92ec-417c-b147-4a563d8a7d54
Description- Utilizing the configuration from these files, the application is deployed into the launched Kubernetes Cluster, which is now scalable based on user traffic, effectively providing a robust and well-deployed application.
