---
Category: { Name: "Walkthrough" }
Module: { Name: "Workspace" }
Chapter: { Name: "VCS Manager" }
GuiddeUrl: https://embed.app.guidde.com/playbooks/9W5WHiWsENAqc4AzErVkmS
AcademyUrl: https://academy.wavemaker.ai/Walkthrough?wm=A469BCA143
---

Title- VCS Manager
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FtTbFhrhA99kkkjBomvmiBr_doc.png?alt=media&token=e3b6b18d-57b1-42c4-8cbf-bd78e134d3aa
Description- Hi, and welcome!. In this video, we'll take a guided walk through of the VCS Manage in WaveMaker. Along the way, you'll see how this space helps you manage and maintain your code repository—bringing together contributions from multiple developers working in parallel, while keeping versions clean and manageable. Let's get started.

Title- Project Setup Overview
Timestamp- 00:20
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FnaMiz9zZTzzHpXH6ACG3xz_doc.png?alt=media&token=e39d514d-b585-4ad5-a759-6e27900272e7
Description- For this video, we have set up a project. We have a single page called dashboard. And an imported database. So, this actions have created code, which are organised in the project structure as folders and files. This will help us set up the context and view the source code and it's evolution.

Title- Accessing VCS Workspace
Timestamp- 00:40
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FnVDNkTArbgaxjG5yqEsra6_doc.png?alt=media&token=c2e3d59d-5db3-4ebe-8ca3-5ddd6b35d287
Description- So, let's get to the VCS workspace as shown here.

Title- Understanding VCS Options
Timestamp- 00:43
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F1PP8Kmtbf6GoHL4EV63iQb_doc.png?alt=media&token=f791ba4d-b762-4366-be3e-a391f365c603
Description- In the VCS dropdown we see five options, which are behind the scene, mostly, VCS commands, which we are fairly familiar with. Pull, Push, View changes, and commit history. The 5th option is for configuration of your project with an external repo, that you might own. This makes it possible to push code directly to your own external repo.

Title- Pulling Latest Changes
Timestamp- 01:07
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F4Xe6cjwu4qJ2QVF7TtYBC9_doc.png?alt=media&token=6ee4145b-8bbb-41a6-8ab9-1593f1ccf9d7
Description- When we go to the Pull Changes menu, WaveMaker checks if there are any uncommitted local changes. If so, it temporarily stashes them, pulls the latest changes from the remote master into the local repository, and then reapplies the stashed changes. Once the pull is completed successfully, the project reloads. There can be merge conflicts during a pull, more on that later.

Title- Initiating Push Changes
Timestamp- 01:32
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2Fd67q7ieXKMavq1kdvYtAAc_doc.png?alt=media&token=64af578f-a28a-4396-af57-d016d7cf0cf8
Description- Let us go to the next menu item, "Push Changes".

Title- Commit Message Dialog
Timestamp- 01:35
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FoXrZsbBxL93V858tH9GtgY_doc.png?alt=media&token=5e79d11b-0b8e-4ad9-9f24-532cc000a073
Description- This invokes the "Push Changes" dialogue. We see the Project name, and a textarea to type in our commit message. Below the textarea is a uneditable textbox that adequately lists down all uncommited changes

Title- Writing a Commit Message
Timestamp- 01:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FmuNe3J5v8Ff1SdPQftEyP2_doc.png?alt=media&token=7a0c8558-8d15-436c-ba55-630413d138e9
Description- Let us enter our commit message describing the changes. Make sure the description is comprehensive enough for other contributors

Title- Confirming Commit
Timestamp- 01:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2Fw3JVjC87pLAbBQvuj3UTvP_doc.png?alt=media&token=09dbf196-fd8b-425e-b0c6-46d120e2970c
Description- Click on "Ok" to confirm and save your commit message for the push operation.

Title- View Code Changes
Timestamp- 02:02
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FeUPTZg9dnvYktdfbps66fB_doc.png?alt=media&token=90cd9b5c-9c0c-4da3-9d2f-c8293c234898
Description- Clicking on the view changes would open up the dialogue where we can view all our uncommited changes. But, since we just now pushed our changes, the local repository is clean and the dialogue won't show up in this case. We will visit that dialogue later, after we make some local changes

Title- Open Commit History
Timestamp- 02:20
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FeHZ3QJotGc4uBRjKdbHBn8_doc.png?alt=media&token=73bf06e8-2156-4bb8-93bb-45d59a121711
Description- Let us now, visit the next menu item, "Commit History".

Title- Reviewing Commit Details
Timestamp- 02:24
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FcU3W4GaZLoMdT3fg4kMfmm_doc.png?alt=media&token=cb04430b-f1e4-4168-bdf2-328b67c1c30e
Description- This is the commit history dialogue. All the commits made by various contributors are listed here, with the latest on the top. In this case the sole contributor is me. So the author column shows only one name. Let us visit the first commit, by clicking on the view changes link of the last item in the row.

Title- Initial Project Commit
Timestamp- 02:45
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F3HxV3oHUpjikEXXoj7Cvw2_doc.png?alt=media&token=2252e0b5-a5f5-4b51-adc5-5dd8fe486f05
Description- As soon as we create a project in WaveMaker. It creates a host of files, behind the scene. These files are project configuration files, UI related Front-end files, service related back-end files, Etc. All these files, get committed and pushed on the very first creation of the project.

Title- Exploring Pages Section
Timestamp- 03:03
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2Fp69Hvta8DUGjaWeyz9r91B_doc.png?alt=media&token=791f15fe-2383-4387-994d-8f9be9bfe965
Description- As we go farther, we will be making changes to pages such as modify pages, create pages, Etc. So, we are specifically interested in the pages section within all the committed files. So, let us go through all the files, which were created by default within the pages section of The commit. Here you can see the files related to a page of type partial in a folder called common. Like common.css and so on.

Title- Reviewing Login Page Files
Timestamp- 03:32
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F3tD8FftBdFPrmRar7Ljk7f_doc.png?alt=media&token=09614932-b364-42b8-bc62-39dba4143a4b
Description- Here we can see all the files related to the Login page.

Title- Understanding Main Page Files
Timestamp- 03:37
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FtrC8zZ7dbkrT7ruhgKaNSj_doc.png?alt=media&token=9211b349-c35e-447f-958b-485d4953abbf
Description- On the creation of a project in wavemaker. It Creates a page by default, called the main page. And here you can see all the files, related to the main page in the main folder.

Title- Exploring Additional Pages
Timestamp- 03:49
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F8jVMgTJgCchXPZw3a4jhQW_doc.png?alt=media&token=e241cb2d-d681-4095-968a-8874ba82c079
Description- Other pages created are, footer, header, Etc.

Title- Understanding Commit Differences
Timestamp- 03:54
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FwnmqWbxvBceQYFWHcE1Ut1_doc.png?alt=media&token=cc818fd4-051f-489c-93df-f2fdf20ced2e
Description- Now, let us go visit the commit history space, where files have been added or modified and commited. What we are trying to do here is observe how the VCS worspace's UI presents the differences between the two versions, of the same file, before, and after, the commit,

Title- Viewing Commit History List
Timestamp- 04:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FbQCbZufCM8ghNo8yiwjwtw_doc.png?alt=media&token=01f0d79e-d41e-4fcd-ad19-a5b5abd91f05
Description- Here, we see the commit history list. The most recent at the top. On the rightmost side of each row is a call to action called "View Changes". Let us go to the latest commit and view the interface of how the changes are presented.

Title- Inspecting Changed Files
Timestamp- 04:28
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F6253YcEDyp4jY7jSSzq76T_doc.png?alt=media&token=27bca5c5-4343-450b-a164-12b219e4d29e
Description- At the very top we see the commit ID, followed by the time stamp and author. And then there is a listed table of all files, either modified, added or deleted if present. On the right end of each row is a icon button that will take us to the actual changes of that particular file. Let's view one.

Title- Viewing New File Differences
Timestamp- 04:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F8oTvgV8fjYZpiDfXa3eGPn_doc.png?alt=media&token=1b327147-beb7-444f-a7d1-6010babc7478
Description- I am selecting the employee.html file. This is a newly added file. And hence the previous server version shows blank. And the content of the commited version is shown on the right.

Title- Inspecting Modified Files
Timestamp- 05:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F9GRU6J6pCgBDv6FRHpyAFJ_doc.png?alt=media&token=608ca8a4-3ff2-48c3-b4e5-44909e90cc40
Description- We saw a newly added file, now let us check, a file, that was modified in this commit. And hence I am selecting the app.variables.json file.

Title- Understanding Code Insertions
Timestamp- 05:11
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F25LisfS46MAN8U9tJfqyBU_doc.png?alt=media&token=c3b31c6a-3947-4a91-b422-6c92165cadd1
Description- Let's see what the difference shows. In the commited version, in line 29, a new object called goToPage_Employee got inserted. And this means a new Page navigation variable for the newly created, Employee page, got added. This is a 10 line insertion.

Title- Reviewing Additional Insertions
Timestamp- 05:24
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2Ffmph4KKuPKR2b8U7FWcW69_doc.png?alt=media&token=e2c8b795-073c-4b0f-b3f0-5c76fbc4171d
Description- As we scroll down we see another insertion.

Title- Selecting a Previous Commit
Timestamp- 05:30
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FbUXqjHUa7Fvb7bre5Mr64f_doc.png?alt=media&token=218f7c45-456a-4679-b029-751f140e06b5
Description- No let us go checkout some files that have changes to existing lines of code. For that, I would like to select the second commit from top, which has the commit message, Modified left nav and header.

Title- Viewing Modified Files
Timestamp- 05:41
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FpjSfALLuvPNVT7A8EZG6Nm_doc.png?alt=media&token=87c45af4-2852-4f6a-aa90-5e55bf7db262
Description- As you can see there are two files here that were modified in this commit. header.html and leftNav.HTML

Title- Inspecting Header File Changes
Timestamp- 05:49
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FhKACCg7d88m1pcLduEujkG_doc.png?alt=media&token=ab2dfd29-e86f-441f-bcd2-55a40dcd3f98
Description- let us first checkout the header.HTML file.

Title- Understanding Diff Highlights
Timestamp- 05:54
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F61PsVPF24XdSFV1mape1mt_doc.png?alt=media&token=02718593-c3af-4f4e-b791-ac49ad2c9898
Description- In the Server version of the file we see some red highlighting. For example, in line 7, the value "top-right" is highlighted in red. And correspondingly in the committed version of the file we see it has been replaced by the value "start" and this has been highlighted as green. Now, red highlighting means an ommision and green highlighting means an addition.

Title- Reviewing Left Navigation Changes
Timestamp- 06:18
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FwzsG9n3Vp1MnYoTRfFznPG_doc.png?alt=media&token=12174655-a68a-44a7-a3f3-352e606c1afd
Description- Similarly, let's go visit the changes of the leftNav.HTML file. We see the same pattern of suggesting red highlighting as ommision. Here we see the entire lines of code from the 2nd to 6th line are ommitted.

Title- Revisiting Pull Operation
Timestamp- 06:33
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FsTMFDLoUyAaWoPEULfBK4H_doc.png?alt=media&token=1908e68c-0d4c-40ee-bc83-b13d2d7219e0
Description- Let us revisit the pull menu.

Title- Executing Pull Action
Timestamp- 06:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FwToZUF8LDuo39vjWphpF6b_doc.png?alt=media&token=110e2dfb-ed2d-46df-b42a-7b66d0ad88be
Description- If you recall, we have encountered this prompt before. So I am clicking ok to pull changes from remote. So, my changes were stashed and changes were pulled from remote and now it'll try and apply, my changes on top..

Title- Encountering Merge Conflict
Timestamp- 06:54
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FeoxcH59V49oBf8DQ3Btg5Z_doc.png?alt=media&token=bd283c0e-64d8-433b-a995-cff7cca631bb
Description- If you recall, I created a page called Employee. Another team member made changes to that Page's Page title and commited. I too have made changes to the Page title. So you can see here we have encountered a Merge conflict. Now let us see how it can be resolved

Title- Conflict Resolution Options
Timestamp- 07:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F8KgUkCVooYRmRrZoYPKHJo_doc.png?alt=media&token=5db28ffd-99f9-4df5-89e4-90662f56a6a6
Description- What we see here, are three options, "Apply Local", meaning discard changes from Remote and override with my local changes. The 2nd option is "Apply Remote", meaning override local changes with changes from remote. The third and last option is "Resolve conflict" which means, manually edit the merged file and apply.

Title- Understanding Conflict UI
Timestamp- 07:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F16Vhqa1Jyk9NfcgoX3y1yu_doc.png?alt=media&token=3f12747b-985e-4d90-b0a2-d8e147f9cb38
Description- Let us go through the rest of this UI. On the left menu We see two grouping filters, Category, named as, All, Others, and Pages. Since we have only one file that has conflict we see the count of All and Pages, as one. The next grouping is, Change type, And we see there are a total of 6 files with changes. count of Files with changes from both local and remote is one. Total files with changes in the local are 3 and remote files with changes are 4. The main content area has two tabs, Review Merge, that gives a list of files with conflicts.

Title- Resolving Conflicts Manually
Timestamp- 08:15
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FcyR1n1HrHVcxfaiH5tGsSo_doc.png?alt=media&token=d87f1a62-74df-48c0-af44-1d1335388161
Description- The other tab called, Resolve conflict, opens up the files with conflict in the diff format, one by one. Here I am chosing to go with the resolve conflict button on the right most side of each file's row. This gives me control to review and resolve conflict manually by editing the merged file.

Title- Editing Merged File
Timestamp- 08:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2Fmnjs9tEDxzLdXNhHxK2ugr_doc.png?alt=media&token=2ed375df-8e22-4f4b-8bb8-39446804a127
Description- So, I am hitting the edit button here, to go and manually edit the file. We are presented with the three, split windows UI. On the left is the Remote server file. On the right is the local file, and in the middle is the merged file. The place where the conflict exists, is highlighted red. Let us see the situation here. The caption attribute on line number 6 is where the conflict resides. The remote file has the value, Employee Listing, And the local file has the value as, Employee List. And I want the value to be, Employee List, like the local. I can do this in three ways, discard remote, or take local, or manually edit the merged file and make the value as, Employee List.

Title- Applying Conflict Resolution
Timestamp- 09:21
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FppMK1zxpMfxqmvaQN7Beae_doc.png?alt=media&token=18fbb87a-c882-4bdb-a115-47f20f142b98
Description- So I go to the merge result window and Manually edit the caption value as Employee List

Title- Finalizing Merge
Timestamp- 09:32
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FtoCX22itWYaUUZFcHkHpkR_doc.png?alt=media&token=c9407668-f345-422b-938f-de92463b9ece
Description- Since this was the only conflict, I am going ahead and hitting on the apply button here.

Title- Reloading Project After Merge
Timestamp- 09:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F6N34cuWGQFujDA28SwAe2X_doc.png?alt=media&token=82a06082-d805-4fbc-8e2d-ae6748a2641b
Description- So we are left with no files that has conflicts. and this prompt asks me to reload the project. We must take note here, that files which had no conflicts are pulled in, if from remote, and applied if from local.

Title- Verifying Conflict Resolution
Timestamp- 09:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FdSVCbMScjAZYhEhwXBibcN_doc.png?alt=media&token=b7981dd2-056c-4aa7-ae97-da7a90dec600
Description- So we see that, as expected both the tabs are devoid of any files with conflict.

Title- Reviewing All Changes
Timestamp- 10:04
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F2Kgpiq9N2afznwfY4HJUhr_doc.png?alt=media&token=7e8a8b46-3127-4c71-8fbf-2731e83a34f4
Description- let us go to the filter called, All, to see all the changed files list. and we can see here that only one file had conflicts and it is green now, which means it has been resolved we can go and view how we resolved it by clicking on this edit button here.

Title- Completing Merge Process
Timestamp- 10:22
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FpMCpBaDCtizS1VnXhusoyg_doc.png?alt=media&token=80082b3b-23fd-4721-99ac-9bf712ee8f34
Description- So since, everything looks good here. I want to finish the merge and move on. Hitting ok for this prompt here. And the project reloads.

Title- Revisiting View Changes
Timestamp- 10:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FwDtLHzXwFUnQYKpbRRW8K6_doc.png?alt=media&token=c7d29ba3-04d7-4fe3-9d6f-77156bdfc372
Description- There is one more menu, we said, we will revisit, once we have local changes. And that is, View Changes.

Title- Viewing Local Changes
Timestamp- 10:42
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FaaFLabkkdQLEr7Q5Zck7dQ_doc.png?alt=media&token=3144cf36-6a24-48b0-bcef-a062601ccbe8
Description- So let's see, how does the view changes UI looks like. So this dialogue structurally lists down all the files which are changed locally. There are two folders and one file in the root directory

Title- Comparing Local vs Remote
Timestamp- 10:54
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F5jNkyzrPea9jzxS1M7MXDZ_doc.png?alt=media&token=b3accede-3b9d-4b40-afdc-f9d19a17ce09
Description- So in the List of files, we can visit any files, and compare to the files in the remote.

Title- Finalizing View Changes
Timestamp- 11:10
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FxwEhFoAetnWeshigxgaUuY_doc.png?alt=media&token=d8295afb-e0a8-4607-9a56-0452d0773399
Description- And that's about it with the View changes menu.

Title- Push to External Repository
Timestamp- 11:14
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F3y1LmpL7KvynAoT78Ys13a_doc.png?alt=media&token=47d51cd2-0fc9-4be8-8925-8022f148b2a4
Description- Let's visit the last Menu, that is, Push to External Repo.

Title- Configuring GitHub Integration
Timestamp- 11:17
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2Fj5s14eJXbPh7pZ5gPPpLsL_doc.png?alt=media&token=6d207d81-0fd7-44b8-92e5-41406b4d8a7f
Description- We are presented with this simple UI, Where WaveMaker provides us the settings to setup our Project with an external Repo. This enables us to pull and push code directly to an external repository that we might own. The first option is Github. This is a form with 4 fields. We need to provide the data for the respective github account and hit export. This will set up the project directly with the Github account.

Title- Configuring Bitbucket Integration
Timestamp- 11:43
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2Ft2pXvLwUpRvBebYKk6oPuu_doc.png?alt=media&token=4f10b254-60a8-41c5-98fd-df4c4e75ec72
Description- The same goes with Bit bucket. If you own a Bitbucket account, you can set up this project directly with your Bitbucket account

Title- Configuring Generic Git Repository
Timestamp- 11:50
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2FqvN9VPJaqPmxAq7Kmcsvvf_doc.png?alt=media&token=fb8c8bde-aa51-4c74-85d8-b01dba14b4f8
Description- If you have a Git Repo account, set it up here.

Title- External Repo Setup Complete
Timestamp- 11:56
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F9mz7uFQiG2SyGm2xYAQGBu_doc.png?alt=media&token=fc3b21ca-f11a-4c12-8846-783c31b77608
Description- So that was all, you need to know to set up your WaveMaker project to your External repo.

Title- Summary of VCS Manager
Timestamp- 12:01
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F9W5WHiWsENAqc4AzErVkmS%2F6RaRjzuem3Ht4vBuFJ67XM_doc.png?alt=media&token=7fa4470d-7db3-4bb8-9124-fbee2a4add75
Description- I hope this walkthrough adequately equipped you with the knowledge of the VCS Manager of WaveMaker. You have learnt how to Pull and Push Code. How to View your changes and compare against files on the remote. How to resolve conflict if required. And most of all how to work Collaboratively with fellow team mates on the same project
