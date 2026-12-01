---
Category: { Name: "Web App Developer" }
Module:  { Name: "Building & Debugging - Web" }
Chapter:  { Name: "Debugging Web Applications/Dev Tools" }
GuiddeUrl: { https://embed.app.guidde.com/playbooks/aqvgDyEcMSmjNYGPDvmHUE }
AcademyUrl: { https://academy.wavemaker.ai/Watch?wm=485C8B935E }
---

Title- Debugging Web Applications in WaveMaker Studio
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2F8V6hvgy86Vk2panEjbgHfR_cover.png?alt=media&token=18b61d9d-b5dd-4ff6-8165-27732d7da89f
Description- Welcome to this video on Debugging Web Applications in WaveMaker Studio.

Title- Overview of Debugging Methods
Timestamp- 00:05
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2FeGicMds6fVLfViqXsKjydh_doc.png?alt=media&token=849ae466-84da-4461-9c9c-58af15bf107b
Description- In WaveMaker, web apps can be debugged in three simple ways.

Title- Use Browser Developer Inspector
Timestamp- 00:10
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2FqqgUjo4Gp4JZaC82HTBfQQ_doc.png?alt=media&token=49fcc948-f562-42f0-bcc9-19921890a5c4
Description- First, by the developer inspector tool in the browser. We use this during the preview mode of the application.

Title- Check Application and Server Logs
Timestamp- 00:18
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2FaPBiXk5hJhwufZDpHVX1eq_doc.png?alt=media&token=0fa9bb79-d84a-4c87-9c0c-5b5475dc06c5
Description- Second, by checking logs

Title- Use the JavaScript Debugger Keyword
Timestamp- 00:21
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2FhwCg8bgZERLCpfvZVJpTav_doc.png?alt=media&token=0d50eef1-ab55-4a1a-8dce-d6f736465026
Description- and the third by using the 'debugger' keyword in JavaScript code. In this video, we'll walk through each method in details, and show how they help you in quickly identifying issues and fix them.

Title- Open Application Preview
Timestamp- 00:34
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2Fm8KtkhMkpP7ErHffhjk1Hi_doc.png?alt=media&token=523120bc-8c91-4ec2-9fe0-2c0201822c85
Description- Let's start with inspecting the preview. Once you've built a page in WaveMaker Studio, click the Preview button.

Title- Launch the App in Browser
Timestamp- 00:43
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2F2yY6jxdBknPePVkqhR6b12_doc.png?alt=media&token=2c9fa5cd-241c-486c-9314-97cb6ac5f503
Description- The app launches in a browser window with a unique URL.

Title- Open Browser Developer Tools
Timestamp- 00:48
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2FsFBkYvVwEK2haabbzYqHrf_doc.png?alt=media&token=b87b6e8b-ede9-42c1-b642-bf7a7f69f509
Description- Here, you can open your browser's developer tools — for example, Chrome DevTools — to inspect the application's structure.

Title- Inspect Page Elements and Layout
Timestamp- 00:57
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2F7Uxx2xKVcR8hSMPBmFSSY5_doc.png?alt=media&token=274e6535-f114-49c0-8f9a-3fa2d3414948
Description- Using the Elements tab, you can analyze the HTML and CSS of your widgets to make sure the layout appears as expected.

Title- Check Console for Errors and Logs
Timestamp- 01:06
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2F1NaPt3JEPqYtEbKSRdzPbe_doc.png?alt=media&token=c074fe12-fc01-427f-98ef-ddd532c3f495
Description- The Console tab allows you to view real-time JavaScript logs, error messages, or API call outputs.

Title- Monitor API Calls in Network Tab
Timestamp- 01:14
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2FizFggC5fmf1N2XWpsPhHQ7_doc.png?alt=media&token=e84912db-3392-447c-b7e1-9495a39a8fe8
Description- And with the Network tab, you can track requests and responses between your app and backend services. A preview inspection is beneficial for quickly identifying design issues, broken bindings, or failed API calls before moving to production.

Title- Introduction to Log-Based Debugging
Timestamp- 01:31
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2FjqXmvk8e2jJi8iBx5DDitJ_doc.png?alt=media&token=dc105735-8e68-4268-897e-3181411a7870
Description- The second method is checking logs.

Title- Understand Types of Logs
Timestamp- 01:34
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2FkJBNV3J15CZoAWsKCTnXyQ_doc.png?alt=media&token=ac319b89-189b-4ee8-b80a-3fe7c0ce481f
Description- WaveMaker provides two types of logs, Server logs and Application logs.

Title- Review Server Logs
Timestamp- 01:40
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2F2r1aHAoZ2pomPmsQqcxYnY_doc.png?alt=media&token=db74b0dc-2b53-4c94-8988-8c7627c4b292
Description- Server logs are available in the WaveMaker console or hosting environment. They help you identify backend issues such as Database connectivity errors, Service failures, or Authentication problems.

Title- Review Application Logs
Timestamp- 01:55
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2F5nbgXr9h5WiVXCyznFZjuQ_doc.png?alt=media&token=40930c58-bd19-40f1-b1fc-a8d29d853787
Description- Application logs, on the other hand, capture client-side events. By combining both server and application logs, developers get a complete picture of what's happening at runtime, making it easier to pinpoint the root cause of issues.

Title- Introduction to Debugger Keyword
Timestamp- 02:12
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2Fnx9ts8ufcE7XCERBhVPqD3_doc.png?alt=media&token=1cf1e029-d7f1-4599-8461-68b2d0e3305c
Description- The third method is using the 'debugger' keyword in JavaScript code. This is especially useful when you want to pause the execution of your app and inspect variables step by step.

Title- Add Debugger Statement in Code
Timestamp- 02:25
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2FsREPRHUfcks6avKNv5ckzb_doc.png?alt=media&token=533576d7-3bf2-455d-a70a-98966634e98d
Description- Here's how it works. Simply add the word debugger in your JavaScript function where you want to investigate.

Title- Inspect Variables and Execution Flow
Timestamp- 02:33
Thumbnail- https://static.guidde.com/v0/qg%2FT1mxBr20x6WiPXVz9Nspa7jpnzu2%2FaqvgDyEcMSmjNYGPDvmHUE%2FddLS9aa3UbQmmKPHKhhuL7_doc.png?alt=media&token=6fe90242-fdd6-4b25-aac2-52c3f4b8679a
Description- From here, you can check the values of variables, step through the code line by line, and observe how the logic flows. This method is ideal for debugging complex workflows or business logic that isn't easy to trace with logs alone.

Title- Summary
Timestamp- 02:49
Thumbnail- 
Description- To summarize, WaveMaker gives you three effective ways to debug your web applications: Inspecting the preview helps you analyze design, API calls, and client-side errors. Logs provide deep visibility into both server and client-side operations. The debugger keyword allows you to pause execution and step through JavaScript code. Together, these tools give developers the confidence to identify issues quickly, improve code quality, and ensure that applications are ready for deployment.
