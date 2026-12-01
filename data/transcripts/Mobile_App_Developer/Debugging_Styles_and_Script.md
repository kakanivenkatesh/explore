---
Category: { Name: "Mobile App Developer" }
Module:  { Name: "Building & Debugging - Mobile" }
Chapter:  { Name: "Debugging Styles and Script" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/pHcMLLVYMmi9m9mKeD5Stq }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=6ABBBEC922 }
---

Title- Debugging Styles and Script"
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fh843dBFA9EVHm1aPET8JBQ_cover.png?alt=media&token=4112f8aa-7c67-48ef-a67e-ec087c741d35
Description- This video covers multiple techniques for debugging and fixing styling and scripting issues in a WaveMaker mobile application. You'll learn methods to identify, troubleshoot, and resolve common design and script issues.

Title- Introduction to Debugging Styles in WaveMaker Mobile Apps
Timestamp- 00:14
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2F8TwCZQmkUxccyetyjYSN4F_doc.png?alt=media&token=aa421548-78cf-4286-91d0-f863f96d02dd
Description- Here, we will take a look at how to debug the styles of a Wavemaker mobile app using React DevTools, React Native DevTools, and Wave Pulse. If you haven't set them up yet, check out the previous videos linked in the description for detailed setup instructions.

Title- Verify Required Debugging Tools Installation
Timestamp- 00:31
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FsM4hwsA1jRtRYjz1FL1bJF_doc.png?alt=media&token=ed1c8276-3c20-4ce7-9147-585c4cbe0f99
Description- To begin debugging with React DevTools, React Native DevTools, or WavePulse, ensure that the following installations are present on your machine.

Title- Start Debugging with WavePulse
Timestamp- 00:41
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fj6c2FgoWodQL2RVSxxHRaX_doc.png?alt=media&token=23af2983-de39-4008-9ce3-30cb1b5fc186
Description- Let's begin to debug with WavePulse.

Title- Open the Bright Bank Project in WaveMaker Studio
Timestamp- 00:44
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fp6LbDrCrTQBugovDLCwXMJ_doc.png?alt=media&token=1f787c1a-1891-4dc0-aed0-7a1081841260
Description- Let's use the same Bright Bank project that we developed earlier. Open the project in Wavemaker Studio to get started.

Title- Locate the wm_rn_config File
Timestamp- 00:52
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fgqw3ccqkZdbmZvf9N6Fnn5_doc.png?alt=media&token=99fbd0e1-ea86-4dab-ae12-c6e014b3af86
Description- First navigate to the file explorer and search for the wm_rn_config file.

Title- Enable WavePulse in Configuration
Timestamp- 00:59
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fre8WwACjMGApVt5y2EZtN2_doc.png?alt=media&token=52e5e1a1-8fef-4d99-8c18-954e57bc34ba
Description- Now, Enable wavepulse in the wm_rn_config file under the preferences object by setting the property enablewavepulse to true.

Title- Preview the Application
Timestamp- 01:10
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FtB8MBR8tu7HA8isC9BzNkj_doc.png?alt=media&token=7bcd56b8-188e-4102-884e-da002a5c7252
Description- Next preview the application.

Title- Remove the Preview Toolbar
Timestamp- 01:12
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FbadwUEfqRvNnHGuB8X1gjg_doc.png?alt=media&token=036449fd-3885-4163-a9f2-128db39e78aa
Description- click on remove the tool bar.

Title- Open Developer Tools in Mobile View
Timestamp- 01:15
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FeXs8irMEfZc7fW6w1xwfbh_doc.png?alt=media&token=d0dc7932-c8fe-4a45-8980-186d9a9fdda2
Description- To begin debugging, open the developer tools and switch to mobile view.

Title- Identify the Styling Issue in the App
Timestamp- 01:20
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fv31dV5rtYX8EeiAMoiovoU_doc.png?alt=media&token=bfec1f55-5265-442c-a5c8-94d0f4d184c9
Description- It looks like the highlighted text is currently black, but the design calls for it to be orange. We'll need to update the currency color to match. Let us see how we can fix that!

Title- Open the WavePulse Debugging Window
Timestamp- 01:32
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2F8ptCofEEFbJNcNWJC2xhdr_doc.png?alt=media&token=202d5e0b-00db-4198-ba2b-d368addb1913
Description- Let us navigate to the opened wavepulse window.

Title- Connect WavePulse to Web Preview
Timestamp- 01:35
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fet2iD9UzuRfKR9tpRPdTpT_doc.png?alt=media&token=cee339f6-041e-4306-99e0-2cbd80c682ef
Description- Let's begin debugging by linking WavePulse to the application's web preview.

Title- Copy the Generated Connection Script
Timestamp- 01:41
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fwt2LVjHNPgmKXBJya8irj7_doc.png?alt=media&token=e1c0467e-8b07-4331-87f9-4723d8007138
Description- Let us copy this generated code.

Title- Run the Connection Script in Browser Console
Timestamp- 01:44
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FezMGf7m3htp3XFjUKjNTpa_doc.png?alt=media&token=0d55173d-084b-4ece-bead-e6f8dc3b3b53
Description- Next, open the application's developer tools and paste the copied code into the console tab and press enter to establish a connection with WavePulse.

Title- WavePulse Session Successfully Connected
Timestamp- 01:54
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fcbd1KvC9bKrNQ8a1HV7vBr_doc.png?alt=media&token=cca363e8-7781-4868-be8c-0800f01650a5
Description- The wavepulse session is established, and We can debug the styles of the label in the elements tab of the wavepulse.

Title- Reconnect the WavePulse Session (If Needed)
Timestamp- 02:01
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FfTLkVdjG5B2EXK9qPZ2nrr_doc.png?alt=media&token=0b9ac527-552d-4a4b-bcd8-730a5271f2b9
Description- Re-establish any necessary connections that may have been interrupted, keeping your debugging session active.

Title- Open the Elements Panel in WavePulse
Timestamp- 02:08
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FqxnY2q8TVfPWRUknV2MoSv_doc.png?alt=media&token=a7839934-bfa5-4f92-8797-c738d6536224
Description- Access the elements panel to directly inspect the styles, crucial for effective debugging.

Title- Inspect UI Elements in the Application
Timestamp- 02:15
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FbN17W6fjto6APmU6F7fuwm_doc.png?alt=media&token=5db1c8ce-c326-4b2a-b000-2f3c637729f6
Description- On hovering an element in wavepulse, the respective element is selected in the app.

Title- Select the Currency Label Element
Timestamp- 02:21
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2F6HpsKvz4fi1dwoRowsaNUx_doc.png?alt=media&token=02ecebd9-296a-49f4-ba4b-7ba228b6f911
Description- Let us now select the currency label from the elements tab of wavepulse and detect the styles related to it.

Title- Identify the Inline Style Causing the Issue
Timestamp- 02:37
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FqZWRME1twvayThNuHb4pjt_doc.png?alt=media&token=82cd138e-61c9-4484-a817-fd6b3b74910b
Description- Once we click on the label element, the respective element styles and properties are shown on the right. From the styles section, We see that the inline style color black is applied for the currency label.

Title- Navigate to Pages in WaveMaker Studio
Timestamp- 02:49
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FkqrEMhLFxxihxpDdV5b58U_doc.png?alt=media&token=4e995731-d07b-4596-b31c-267ef7ec86f3
Description- To edit the inline styles, let us switch to the studio, and go to pages section.

Title- Open the Accounts Page
Timestamp- 02:55
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fb3Qb3qgAkR18pKjqXhuMAg_doc.png?alt=media&token=194f9d76-4df0-4133-922b-a0b17a73fe58
Description- here I am navigating to a page called accounts page.

Title- Select the Balance Label in Design View
Timestamp- 02:59
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FsC76Pvet7GAXC48VN7wyQS_doc.png?alt=media&token=d966204e-00eb-4fbe-8d9f-d74755c02c39
Description- Now, select the balance label on the Design.

Title- Update the Label Color in Styles
Timestamp- 03:03
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FoZW9tBHGoFeUMEe9c5d2wz_doc.png?alt=media&token=75c6a3f1-5126-420f-8923-b886e716ca40
Description- Go to the Styles tab of the label, scroll down to find the inline color property. Modify the black color to any desired Color. Here we are changing it to orange as per our requirement.

Title- Preview the Application Again
Timestamp- 03:15
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2F1t8pNbhgJizPSBrnjGBiD4_doc.png?alt=media&token=1e29b5ef-c812-4730-8a53-7fc6aac750b9
Description- Lets now preview the application to validate our applied changes.

Title- Verify the Style Change in the App
Timestamp- 03:20
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FwUz5oHyJBuSVeBVyWtTqV4_doc.png?alt=media&token=c78e46fe-3491-4360-9688-fe15d33d38a6
Description- We see that the changes are now applied.

Title- Begin Debugging with React DevTools
Timestamp- 03:23
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fbd5W9TerVu5CcfUiD3kCWm_doc.png?alt=media&token=a86c37f5-7d58-418a-a4c3-776d76638558
Description- Next, we'll explore how to debug styles using React DevTools.

Title- Preview the Application for React DevTools
Timestamp- 03:28
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2Fc6ghF8YQX957dsrirPGMPx_doc.png?alt=media&token=d84fa3f1-4c6b-4362-9f04-2368d39e93d8
Description- Let us first preview the application to start debugging.

Title- Open Preview in a New Browser Tab
Timestamp- 03:32
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FcaemnKHweCfdJiymThsj8R_doc.png?alt=media&token=08132efb-316b-4969-9e0d-1c60f85b4c95
Description- From the popup, click on remove tool bar, copy and paste the preview URL in a new browser tab.

Title- Open Chrome Developer Tools
Timestamp- 03:45
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FivsnhT1fojatHeQV6nRdef_doc.png?alt=media&token=517afa01-cca2-457a-8f3d-755dbf0d2934
Description- Open the chrome inspector to start debugging.

Title- Access React DevTools Panels
Timestamp- 03:52
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FvWgwe93VpML1z4vztR5NAZ_doc.png?alt=media&token=1769953f-ad26-4cec-84eb-790804506c81
Description- Installing the React DevTools extension in the browser enables the Components and Profiler panels in the inspector.

Title- Explore the React Components Hierarchy
Timestamp- 03:59
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FuQ8fKrZhtBaC7a23qJ7F6v_doc.png?alt=media&token=d5762d2a-c8cf-48ad-976f-866351c3d60d
Description- The components panel shows React components in hierarchical manner.

Title- Inspect Component Properties and Styles
Timestamp- 04:07
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FsjG4Q7NP2QufxQkc8BLipD_doc.png?alt=media&token=c6d2ba85-dbea-4fea-94f5-d8c3b9c30343
Description- To inspect an element in the Components tab, select it using the pointer. Then, navigate through preceding view nodes until you find its styles, props, and state.

Title- Identify the Incorrect Label Style
Timestamp- 04:19
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2F7D8XiFuHmDGEincH2Mnybr_doc.png?alt=media&token=01a58b44-2813-4534-81c1-6c1703574ec4
Description- Under the styles section, We see that the color black is attached to the label. Let us go and fix the label color now.

Title- Select the Balance Label in Studio
Timestamp- 04:27
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FgCSsi5ucySavkjDzueFZa5_doc.png?alt=media&token=eb5d894c-5659-4ac1-8b16-0af656aeb012
Description- Select the Balance label in the Design section of the Accounts page in Studio.

Title- Update the Label Style Property
Timestamp- 04:33
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2F4zEgg8zeb1wr34iHgVbdg9_doc.png?alt=media&token=6faf8e0d-cf33-4d79-a836-040027b24ff7
Description- Go to the Styles tab of the label, scroll down to find the inline color property. Modify the black color to any desired Color. Here we are changing it to orange as per our requirement.

Title- Preview the Application to Validate Changes
Timestamp- 04:45
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FcjTv1DmqSVr8V5F8S22awA_doc.png?alt=media&token=7d547543-0f2c-4193-94b6-5a33b96840e1
Description- Lets now preview the application to validate our applied changes.

Title- Confirm the Style Fix in the Application
Timestamp- 04:49
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2F1ooR5MJnMgSwKo2AjtY5iJ_doc.png?alt=media&token=81321383-2227-46dc-8b24-cde62a24530e
Description- We see that the changes are now applied.

Title- Introduction to Script Debugging
Timestamp- 04:52
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FrKGhNoqZWJmyTK5qV8tWzp_doc.png?alt=media&token=1d23c648-3cc6-4f13-b664-4c04936817be
Description- The next part is about debugging the script.

Title- Add Debugger Statements in Scripts
Timestamp- 04:56
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2FjML2LrqGcy6xsNdMiqx1xz_doc.png?alt=media&token=54f0e89b-f22b-46c1-8944-3874d023fd11
Description- Debugging script in wavemaker mobile applications is just like every other script debugging where we place debuggers in the script.

Title- Inspect Script Execution in the Sources Panel
Timestamp- 05:04
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FpHcMLLVYMmi9m9mKeD5Stq%2F4uPCD1WfyE19da9s58TfTh_doc.png?alt=media&token=4b15bf08-1939-4679-b9b5-5bf22a851509
Description- The respective debugger points are hit in the source tab of the preview mode from where we can do step by step inspection of the script.
