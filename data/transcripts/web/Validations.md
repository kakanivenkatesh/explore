---
Category: { Name: "Web App Developer" }
Module:  { Name: "Getting Started - Web" }
Chapter:  { Name: "Validations" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/mhxHPZoAnJqEQdrW9JxQhi }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=3B3F71865F }
---

Title- Validations
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2F8S2MXbLdWBn5477AjRxWhB_cover.png?alt=media&token=4418b236-f6f7-4943-b497-d118d89eeca1
Description- Welcome back! In this video, you'll learn how to make a field mandatory, set a custom validation message, and test the behavior in the UI to ensure users can't submit the form without required information. Let's get started.

Title- Open the project
Timestamp- 00:14
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2Fuf2TWKu8coH3niFFG8UENx_doc.png?alt=media&token=af4ae7fd-0bf1-4b63-bcf3-bb2e5ad0a956
Description- First, open your WaveMaker project where the form is already created. This is the project in which we'll configure validation for our form field.

Title- Navigate to the Tickets Page
Timestamp- 00:24
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2Fm98zoZu4WRdYqKTiD3RDCU_doc.png?alt=media&token=18c2b76b-52aa-4009-9530-9e6f791de877
Description- Next, from the Pages panel on the left, select the Tickets page. This is the page where our form is placed, and where we'll apply validation to the form field.

Title- Open the Form Dialog
Timestamp- 00:34
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2Fn2shjE8hQvRLcgmT6WXmRz_doc.png?alt=media&token=56a97eaf-6d24-42f8-b675-a0aaaa0ba072
Description- Now, open the dialog that contains the form. Inside the form, click on the first field, which is the Title input. This is the field where we'll start configuring validation.

Title- Locate Validation Settings
Timestamp- 00:45
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2F5nGKXeTCVetwj6RCYeRvxF_doc.png?alt=media&token=a02280f2-0438-456b-b4a9-e5194b64dd94
Description- With the field selected, move to the Properties panel on the right. Scroll down until you find the Validation section. This is where we'll define the rules for this form field.

Title- Enable Required Field Validation
Timestamp- 00:56
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2FgrFqZE9ZWDxm3viGJw1wRB_doc.png?alt=media&token=b039d225-96ea-44e5-97e6-63049655dde0
Description- Now, in the Validation section, turn on the toggle for Required. This makes the field mandatory, so users won't be able to submit the form without entering a value.

Title- Set Custom Validation Message
Timestamp- 01:07
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2FjCHzB8FaozGxFkHDG46udJ_doc.png?alt=media&token=57f481d3-0e79-43eb-b26f-98d906b186af
Description- Next, in the same Validation section, enter a message in the Validation Message field. For example, type: 'Please enter the Title'. This message will be shown to the user if they try to submit the form without filling in this required field. Let's preview to see what we have built.

Title- Preview the Application
Timestamp- 01:25
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2Fbhsns3AbmhYGTp75bbVUCy_doc.png?alt=media&token=91e4b324-387d-49c3-95c2-dd92f3a420b9
Description- Now, go to the Tickets page and click on the Create Ticket button in the top-right corner. This opens the form where users can submit a new support request.

Title- Verify Required Field Indicator
Timestamp- 01:36
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2Fo2HNhHLTiqEKt1bLboNeWL_doc.png?alt=media&token=635fb1b7-2296-4abe-ad73-3390ba7a95a6
Description- When the form opens, notice the red asterisk next to the Title field. This indicates that the Title is a required field and must be filled in before the ticket can be saved.

Title- Test Validation Behavior
Timestamp- 01:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2FaRkwRc1rbi5FcFCUUcZxPZ_doc.png?alt=media&token=86b2166f-e73e-4cfd-93f1-bb69f33d1966
Description- Now, fill in all the fields except the Title, and then click Save. Since Title is required, the form will not submit and a validation message will appear.

Title- Submit Form After Entering Required Field
Timestamp- 01:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2FmhxHPZoAnJqEQdrW9JxQhi%2FkSyLKdfkYxJSdiDtv4m6pW_doc.png?alt=media&token=52bc7944-6e3e-4696-816a-2cbcbacc6fd8
Description- Enter the Title and click Save. The ticket is now submitted successfully. In this video, we focused on adding validation to an existing form field. We marked the Title field as required, configured a custom validation message, and tested the form to see how it behaves when the field is left empty. With this setup, your form now prevents incomplete submissions.
