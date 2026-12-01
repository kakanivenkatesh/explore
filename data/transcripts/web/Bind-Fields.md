---
Category: { Name: "Web App Developer" }
Module:  { Name: "Getting Started - Web" }
Chapter:  { Name: "Bind Fields" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/1S3XSTFLhao1jc7WqVNyiS }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=D0968065E9 }
---

Title- Bind Fields
Timestamp- 00:01
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2FoAaWTSH1D7mfRBqud1JQ3x_cover.png?alt=media&token=51ebbaa5-beb4-4884-8fbc-2116f781c76e
Description- In this video we will see how to bind the card components to real data using variables.

Title- Review the Inventory Page Layout
Timestamp- 00:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2FeTNmBUKiSi6WxyHmN1TWmd_doc.png?alt=media&token=64a6fb09-6ee2-4862-80c7-4757e23c405d
Description- In the last video, we created a structured Inventory page layout using cards. We added new components, adjusted spacing with padding and gaps, styled labels and images to match the design, and configured responsive behavior for different screen sizes. Now, we're ready to bind real data to these components using variables.

Title- Preview the Expected Data Output
Timestamp- 00:26
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2FdYFMLK9zJc8ALgTxxizDqF_doc.png?alt=media&token=885bac4b-9384-4dac-bb76-b126bde51223
Description- Once the binding is complete, this is how the data will appear on the user interface. Each card now displays real values from our variables, including the status, serial number, and assigned user.

Title- Open the Project and Inventory Page
Timestamp- 00:39
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2Fnc1S6FbVb34ybUn8R6fExc_doc.png?alt=media&token=212318e2-98ee-451f-b5b2-f62c267fe820
Description- Let's get started. Open your project, and from the Pages panel, select the Inventory page to begin binding data to the components.

Title- Start Binding Card Components
Timestamp- 00:47
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2F1JeQbd3JSzTHxe8643aFwJ_doc.png?alt=media&token=abc43a82-54b9-403a-a3ac-8808a4feb748
Description- Now let's bind the new components we added to the card. Select the component highlighted here, and click on the Caption Bind property to connect it to a variable and display data on the UI.

Title- Open the Bind Dialog
Timestamp- 00:58
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2FbheuhK5pmHGXqkWYZ45Bpj_doc.png?alt=media&token=ae371678-d21d-4fe9-9f10-ef7ac3f09eba
Description- This action will open the bind dialog. In the Variables tab, expand the node for the variable named getInventory. This variable contains all the data for the inventory.

Title- Bind the Status Field
Timestamp- 01:10
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2FtzZd3LXgdMb3UyabbNBDmo_doc.png?alt=media&token=ffe809eb-806e-4ecf-aac1-cf895b8c3f26
Description- Select status and click on bind.

Title- Confirm Status Field Binding
Timestamp- 01:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2F3izbDoQtQnHq1CH3Rs96aK_doc.png?alt=media&token=510fd5ea-0a01-48f1-994d-579c47a77c48
Description- Once the binding is complete, the Captions property updates to show the bound expression, indicating that the component is now reading its value directly from the variable.

Title- Select the Next Label Component
Timestamp- 01:23
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2F5AP71HpRwXa3caz88bVueP_doc.png?alt=media&token=02bcb5b8-e0ba-46fa-b0ca-b9f8d90efab9
Description- Now select the next Label component. In the Properties panel, go to the Caption property.

Title- Add Serial Label Caption
Timestamp- 01:29
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2F7G4NEaEFRLPvP2hMR1Zma8_doc.png?alt=media&token=ca684be1-b9fd-44f0-bac6-c52a0e2fcc76
Description- In the Caption property, type the text exactly as shown — Serial. This label will act as the heading for the value we're about to bind, making it clear to users that this field represents the item's serial number.

Title- Select Assigned To Label
Timestamp- 01:43
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2F6xtQQ1jAWHH5NKNYfKZ5jf_doc.png?alt=media&token=7756bd94-3ccf-4d30-aad2-ac6f8b68e92b
Description- Now select the next Label component, and go to the Caption property in the Properties panel.

Title- Add Assigned To Caption
Timestamp- 01:49
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2FtzyAaapPi5MVZ45LruXnX8_doc.png?alt=media&token=1858b4e2-fccf-4919-8339-fdf35ae0a2d4
Description- In the Caption property, enter the text Assigned To. This label clearly indicates who the inventory item is assigned to.

Title- Select Serial Number Value Label
Timestamp- 01:57
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2FuKejkU7L89EzZhiSL5yCpc_doc.png?alt=media&token=de66336d-6a1d-48a9-8f33-6685c3c29e1e
Description- Next, select the Label component that will display the serial number for each inventory item. Then click on the Bind icon so we can connect it to the appropriate field from our variable.

Title- Bind the Serial Number Field
Timestamp- 02:08
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2FedFsbr31YKSsyC3NKToa7n_doc.png?alt=media&token=d590e0d0-2586-48fb-828d-c8b3db70ccc6
Description- From the same variable, select the serial field, and then click on Bind. This links the serial number data to the label so it's displayed dynamically on each card.

Title- Select Assigned User Value Label
Timestamp- 02:19
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2F5FiMLGm9uoPsFUNnr6oGaS_doc.png?alt=media&token=3f60c415-b792-4767-b22b-f558d5fd90c1
Description- Finally, select the component that will display the Assigned To value. Then click on the Bind icon so we can connect it to the corresponding field from our variable.

Title- Bind the Assigned User Field
Timestamp- 02:30
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2FhU2hMKNMgbjYTptzTu14qd_doc.png?alt=media&token=7b43af22-f7c2-45f6-84c8-4f843de15b33
Description- In the Bind dialog, go to the expanded getInventory variable. Inside the users object, select the fullName field. Then click on Bind to connect it to the component.

Title- Preview the Page with Bindings
Timestamp- 02:41
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2F16kopqoziSK8rceAnhDLnT_doc.png?alt=media&token=1f08ba94-21f6-4611-9918-9f7ad1101760
Description- Great — we've now completed all the bindings for the components. Let's preview what we've built and see the data come to life on the page.

Title- Verify Data Binding Results
Timestamp- 02:49
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F1S3XSTFLhao1jc7WqVNyiS%2FvEJKtXoyQ94FRfDMJ1PrT6_doc.png?alt=media&token=ebde5156-c5b7-4600-9995-d90782c15933
Description- Everything looks good. All the bindings are working correctly, and the UI matches the design as expected. In this video, we bound all the new card components to the getInventory variable. We connected fields like status, serial number, and assigned user to the UI, and verified that everything displays correctly according to the design. Your Inventory page is now fully data-driven and ready for real-world use.
