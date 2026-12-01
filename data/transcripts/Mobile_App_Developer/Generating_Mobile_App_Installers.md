---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Getting Started - Mobile" }
Chapter:  { Name: "Generating Mobile App Installers" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/uCuqBmaxKXVbGtfUSXLrvG }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=C747A8409A }
---

Title- Generating Mobile App Installers
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2Fv4pwP9x4CTLWXtD3a4ihB6_cover.png?alt=media&token=9f4707a0-1418-439e-befe-d4e0eb5e6bba
Description- In the preceding chapter, we explored the creation of a zip file from a Mobile app project. We also delved into initiating the export process. In this process, mobile app Studio compiles the project into a zip file, which encapsulates all the essential files and resources required for building platform-specific installers. The resulting zip file can be employed to generate Android and iOS installers. Now, let's move on to the next step and learn how to build mobile app installers using AppChef.

Title- Open AppChef from Project Actions
Timestamp- 00:33
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2FoMxZRm3XR4gJY3H1MsUE47_doc.png?alt=media&token=d7015568-c394-4744-baaa-7da2d134c001
Description- AppChef builds app installers including APK and IPA from a zip that can be exported from the mobile app Studio. Thus, generated APK or IPA, can be used for testing or can be uploaded to the Play Store and App Store for distribution. To perform a Build using AppChef, click on build from project actions and open appchef.

Title- Start a React Native Build
Timestamp- 00:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2FhebMvtnmk1m55HjYomBvR9_doc.png?alt=media&token=643c8228-e9e0-45a7-ade8-41c5698c031d
Description- Click the option Create React Native build.

Title- Upload the React Native Project ZIP
Timestamp- 01:01
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2FeZV38VFxt223ja3UB3Y7JU_doc.png?alt=media&token=165232a0-f363-4e7b-8b20-72298aac49ed
Description- Click on the Create React Native build option will trigger the get started dialog to appear. Drag and drop or browse the IT management zip files to upload.

Title- Review and Edit App Information
Timestamp- 01:11
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2Fu9BC53nuXccBttiPJoJs6T_doc.png?alt=media&token=a56e8fe2-2360-434a-b3a7-dc4f1bd47763
Description- After successfully uploading, App Info pre-populates from the uploaded React Native zip. We can modify them as needed. Click Next to configure the Build options.

Title- Configure Build Type and Distribution Profile
Timestamp- 01:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2FtBreinTnayNs2s5kEKZvun_doc.png?alt=media&token=0d874fae-2945-437a-bffd-b447e37b2386
Description- In this step, you can provide a distribution profile and choose certificates of the profile respectively. For build type, there are two options, Development and Production. Choose 'Development' to create a debuggable app, typically for testing. We will choose 'Production' only when we want to create an apk or ipa to distribute on the Play Store or App Store. Our focus as of now is to choose development as build type to test the app on Android and IOS devices.

Title- Upload and Configure iOS Certificates
Timestamp- 01:55
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2Fp9fS6fd21F8RQawWoVgjWR_doc.png?alt=media&token=cd2d91c8-b54a-4985-b661-5ff66f0522b8
Description- Configuring distribution profiles and certificates is an important step in preparing your application for deployment. In IOS certificate option, you can upload certificates for iOS by clicking on the add icon as highlighted here. For iOS app development, you need to upload iOS certificates. These are used to sign and verify the authenticity of the app during installation. Once uploaded, the certificate will appear in the IOS certificate drop down and can proceed further by click on save and build.

Title- Add iOS Certificate and Provisioning Profile
Timestamp- 02:28
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2F9h1qDri2aKDGCeBBxZmiGN_doc.png?alt=media&token=cb3a19b0-3da3-4018-80a8-e55f8fc098ba
Description- These are the options that are shown when you want to add an IOS certificate. The certificate and profile can be uploaded by one step upload button click. To secure the uploaded certificates, passwords will be saved in encrypted format. A Certificate with password is in unlocked state and builds can only be triggered with unlocked certificates. Certificates will get automatically locked after 24 hours of unlocking, To unlock the certificate you have to provide password again. Please provide the certificates and click on upload if you wish to create an IPA for iOS devices.

Title- Generate iOS Certificate from Apple Developer Portal
Timestamp- 03:06
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2FvsomAZhnffgnG1iZZuvLuB_doc.png?alt=media&token=cad122e7-5e2c-4c4e-b729-73a6ea54a063
Description- To acquire an iOS certificate, access the Apple Developer portal. Log in to your Apple Developer account, go to the "Certificates, Identifiers & Profiles" section, and proceed to generate a Certificate Signing Request (CSR). Create a new certificate, upload the CSR, and download the resulting certificate. Install the downloaded certificate on your local machine by double-clicking the file, and then export it as a P12 file.

Title- Configure Android Certificate Options
Timestamp- 03:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2FjTNm54eJXSKH1CPzVEGmnw_doc.png?alt=media&token=dfc7e71e-fed5-4e75-97dc-69fbadbbc091
Description- Moving further for Android certificates, a default _DEBUG certificate is available to generate an android application. _DEBUG certificate can only support 'Development' build type. You can either choose already uploaded certificates or you can upload a new one. There is an Add icon to upload certificates for Android as well. Click on add icon.

Title- Upload Android Certificate
Timestamp- 03:59
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2Fa45Njuky9uysaA9VkDjSS4_doc.png?alt=media&token=287b1d10-27bf-493c-b73f-7e30eb2628f5
Description- Dialog will be shown specific to store android certificates. These are the options that are shown when you want to add an Android certificate. To secure the uploaded certificates, passwords will be saved in encrypted format. A Certificate with password is in unlocked state and builds can only be triggered with unlocked certificates. Certificates will get automatically locked after 24 hours of unlocking, To unlock the certificate you have to provide password again. Click on cancel as we will proceed with already uploaded default certificate for android.

Title- Select Android Certificate and Start Build
Timestamp- 04:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2F7JGvBzKytHssqA3vpGBFzS_doc.png?alt=media&token=4cf90e20-48bf-4195-96ca-6b042e5e0b83
Description- Select default _DEBUG certificate to generate an android application. Android package option will be visible only if Android certificate is selected. This dropdown has only two options aab and apk. If the build type is development, then Android package is set as apk. If the build type is production, then Android package is set as aab. Users can override the default behavior with their choice. Click Save and Build to start building the application.

Title- View Build in MyApps Section
Timestamp- 05:10
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2Fsg4LmhbAbuP6Pj39BucVWg_doc.png?alt=media&token=b5c8387e-23bb-4492-b324-caa3cb9965bc
Description- Once you click on save and build for an application, the build will be available in MyApps section. Open the application card and check the build info and status related to it. You can also delete the application card if it is not required from here. Only a maximum of 25 applications can be built using AppChef. You can delete the applications that are not necessary.

Title- Monitor Build Status
Timestamp- 05:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2Fb3XgZbRHfVFHtqyTDry5mU_doc.png?alt=media&token=6d9816ce-ed2b-4ee6-acfa-b2c5a2ff772e
Description- These are the details that are shown for the submitted application. Application build has Queued, Processing, Success, Failed, Timed-out and Cancelled status. The initial status is Queued that is when server is waiting for the worker to pick up the job. Once a worker picks the job, status will be changed to processing as shown here.

Title- Download Build Logs or Artifacts
Timestamp- 05:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2Fqkt2SzywE9JPstJKcybiAs_doc.png?alt=media&token=a9889261-16af-4e5b-9403-3e5598bd71da
Description- If build is successful from the server, status will be changed to success. Every build has actions as highlighted here. First is download the build log where build log is available for a failed and as well as for a successful job. Download artifact has APK/IPA file, this option is available only for successful jobs. In Queue the build action you can rebuild the application. This option is available for a successful or a failed job. Delete the build option is available in all the stages of the build.

Title- Install the App Using QR Code
Timestamp- 06:33
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2FdJ1TXdozvJE6zEuMGQk7ND_doc.png?alt=media&token=4e2a7ebb-bd1e-44ba-bfad-cfe320c5b271
Description- After we can see the status as successful for the build, the application is ready to be installed in Android devices by scanning the QR code which is located at the right corner. Please ensure that your Android device is ready for installation. On your Android device, open the camera app or a QR code scanner app. Use the camera on your Android device to scan the QR code displayed on your computer screen. The device's camera should recognize the QR code and prompt you to take action.

Title- Install and Test the App on Device
Timestamp- 07:03
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2F85RowgeZ7XBHote122FKW9_doc.png?alt=media&token=6153a303-d9d8-4a10-975b-857271330eae
Description- After scanning the QR code, you will typically receive a prompt to install the mobile app on your Android device. Follow the on-screen instructions to complete the installation. Once the app is installed, launch it on your Android device and you can test the app's functionality and features that works as expected.

Title- Deploy the App to App Stores
Timestamp- 07:21
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FuCuqBmaxKXVbGtfUSXLrvG%2F5DmchmRYyaJLM52rGZKoWh_doc.png?alt=media&token=e004b7e6-3576-421e-835b-2cc811d1a951
Description- When you're satisfied with the app's performance and stability, you can proceed with deployment to the app stores or distribution platforms as needed. We have acquired knowledge about how AppChef constructs app installers, including APK and IPA files, from a zip archive that can be exported from the mobile app Studio. As a result, the generated APK or IPA files can be employed for testing on Android and iOS devices or submitted to the Play Store and App Store for distribution. With this, we conclude our journey through the mobile application development process. We wish you the best of luck in your future app-building endeavors.
