---
Category: { Name: "DevOps Engineer" }
Module:  { Name: "Build in Wavemaker" }
Chapter:  { Name: "Build WAR using studio" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/gvbivUYhkeAcS8jdTPRBCm?mode=videoOnly }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=F1B323D0D3 }
---

Title- Quick guidde
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2FauC36Phz2Z9ocMM69GTMq8_cover.png?alt=media&token=7e4ec2ab-4d17-4a85-8bc5-dbe61f75050a
Description- In this video, we'll learn how to build a WAR file using WaveMaker Studio by understanding the available build options and deployment profiles.We'll explore how WaveMaker supports different build strategies and how you can configure them based on your deployment needs.

Title- Understanding Profiles
Timestamp- 00:16
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2Fs3sGRVveorzYmafB6mgxw3_doc.png?alt=media&token=340d7332-023c-4a86-b8b2-ef163f894cde
Description- Let's begin by understanding profiles in WaveMaker. WaveMaker provides two profiles, Development, which is used with the Run option and Deployment, which is used with the Deploy option, else you can always create a new Custom environment. Each profile is designed for a specific stage of the application lifecycle and offers different build capabilities.

Title- Build Options in Development Profile
Timestamp- 00:38
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2Fk65W9fNBX6PnrtoX4qryaQ_doc.png?alt=media&token=5bba24fc-5a48-4000-af99-953479e9e511
Description- In the Development profile, the build option is fixed. WaveMaker uses the WaveMaker build, which is internally handled and optimized for rapid development and testing. These build options are read-only and cannot be modified for the development profile.

Title- Build Options in Deployment Profile
Timestamp- 00:56
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2Fc4CGWgiDV2kY6GHFYkBFpH_doc.png?alt=media&token=10dfa8d4-fce2-44aa-8e36-16e3c6e51930
Description- Coming to the build options in deployment Profile. The real flexibility comes with the Deployment profile. Here, WaveMaker allows you to choose between two build options that are Angular Build and WaveMaker Build. Based on your selection, the application is built differently and packaged accordingly for deployment.

Title- Angular Build Option
Timestamp- 01:15
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2Fx2ztgBb5hLbF1ZN1tqCxrU_doc.png?alt=media&token=6440f67e-0706-4b6e-9547-82a11096aab0
Description- Let's first look at the Angular build option. When Angular is selected, the application is built using the Angular CLI. This option supports two type as highlighted here.

Title- Development mode
Timestamp- 01:27
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2FhJzL2XBz45i9y5UqETwBQy_doc.png?alt=media&token=27084bb2-9c6a-4930-b715-676c2caa6d8f
Description- Development mode, which offers faster build times but fewer optimizations.

Title- Production mode
Timestamp- 01:32
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2FoQb8odDwzNaK2yKSB5f4DF_doc.png?alt=media&token=d3e175d0-0b82-4017-a4c9-149476bb5085
Description- Production mode, which applies optimizations like minification, uglification, and tree-shaking. As a result, production builds are smaller, faster, and better suited for live environments.

Title- Why Choose Angular Build
Timestamp- 01:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2Fs7kHY6CzE1u2k78CWQkvFx_doc.png?alt=media&token=0c9bceba-ba8e-4f3f-b7d7-0b0d2233ae36
Description- Now the question may arise is that Why Choose Angular Build? To answer this question, the angular build option offers several advantages. The first is reduced build output size. The second is optimized performance through dead-code elimination and tree-shaking. Third is faster application and page load times. Next is compatibility with standard Angular tooling and CICD pipelines. This makes Angular the recommended choice for modern deployments.

Title- WaveMaker Build (Deprecated)
Timestamp- 02:16
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2FvxDnP1Hf11UQr2zghvNcsL_doc.png?alt=media&token=05ec50a7-dad4-4b93-bcbd-06fc3712710b
Description- The WaveMaker build option follows the classic WaveMaker build process and uses Maven to generate the WAR file. However, this option is now deprecated and was primarily used in earlier versions of WaveMaker. While still available for backward compatibility, Angular build is preferred for new applications.

Title- Configuring Build Options in Studio
Timestamp- 02:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2F3VPxmbHgyixLXjLocT3CWd_doc.png?alt=media&token=355e1a46-f888-4920-8ea5-b0b41798f0d4
Description- Now let's see how to configure build options directly from WaveMaker Studio. Click on the Settings icon as highlighted here.

Title- Select Profile Configuration
Timestamp- 02:44
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2FkZvnAF1UDrsLLgBwRu3ijJ_doc.png?alt=media&token=6fb671e9-8d8a-46c4-ba7d-9f91e2025788
Description- and select Profile Configuration

Title- Choose Deployment Profile
Timestamp- 02:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2Foc9DSywSu8AURj5Spuv246_doc.png?alt=media&token=80f675e0-c866-47b3-8ca7-dcd19777f89d
Description- In the Profile Configuration window, choose the Deployment profile.

Title- Configure Build Options Tab
Timestamp- 02:52
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2FjN9wjfPDWq8iPTueM69DDM_doc.png?alt=media&token=953cff46-db40-4a23-8239-c94480eda0a5
Description- And navigate to the Build Options tab. Here, you can select, the build mode as Angular, the type as Production or Development. Once configured, click Save to apply the changes.

Title- Building the WAR File
Timestamp- 03:07
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FgvbivUYhkeAcS8jdTPRBCm%2FhK7Nqh62WbDVzThRNz3hJR_doc.png?alt=media&token=b3b33840-6204-4d59-a865-37ab120f6ef6
Description- With the deployment profile and build options set, you can now proceed to build your WAR file. Choose Project as WAR to directly generate the WAR file. WaveMaker will generate the application package based on the selected configuration, ready to be deployed to your application server. Alternatively, you can choose Project as ZIP to download your project as a ZIP file. You can use this ZIP to generate the WAR file using Maven or Docker, which we'll cover in an upcoming video. With this step we can conclude the video.
