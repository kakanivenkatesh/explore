---
Category: { Name: "Walkthrough" }
Module: { Name: "Feature" }
Chapter: { Name: "Auto Layout" }
GuiddeUrl: https://embed.app.guidde.com/playbooks/5o5iUfSnGjfTmySi58nwF8
AcademyUrl: https://academy.wavemaker.ai/Walkthrough?wm=44FAE42ED5
---

Title- Understanding Auto Layout in WaveMaker: A Comprehensive Guide
Timestamp- 00:00
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2F2RTEaoBnKVTnH6krYbjXWa_doc.png?alt=media&token=31f5195a-863a-494d-ba56-727bc4060a0c
Description- This video provides a comprehensive overview of Auto Layout in WaveMaker. We will explore its features, approaches, and controls to help you create efficient and consistent layouts.

Title- Introduction to Auto Layout
Timestamp- 00:12
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2F4xkZrZe3J8xTcoPxaQ8oEd_doc.png?alt=media&token=de41712b-7745-47c0-83db-bf08ccb431a9
Description- Auto Layout in WaveMaker is a system designed to manage component layout and spacing without requiring direct CSS authoring. This feature provides developers with a visual layout workflow that closely aligns with how designers typically create and reason about layouts. By abstracting common layout patterns into configurable properties within the editor, Auto Layout enables the efficient creation of both simple and complex UI structures. It can be applied at both the page and section levels, ensuring consistent layout behavior across an application. The underlying layout model is loosely based on CSS3 Flexbox principles. Let's dive in.

Title- Component First Approach
Timestamp- 00:54
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2FeTRrBNYguwQA1jFCapGNLS_doc.png?alt=media&token=873625aa-c8e5-4bff-a6d4-83b4ea1c7be8
Description- Auto Layout offers two primary approaches. The first is the component-first approach, where you bring components into the canvas and then visually group and align them. Multiselect sibling components, right-click, and select 'Add Auto Layout' to wrap them in an Auto Layout container, then configure the layout.

Title- Layout First Approach
Timestamp- 01:14
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2FarXx5jg5Nv8KyRHNSbie1q_doc.png?alt=media&token=c6f07e88-471d-402e-a5b2-615bddae8018
Description- The second approach is layout-first, which requires prior planning. Create layout containers first, then drop in child components like anchors, labels, and pictures to create your page or sections. Auto Layout is provided in the WaveMaker component called Container. Selecting a Container in the canvas shifts focus to the properties panel, revealing the 'Layout' section with various UI controls.

Title- Direction
Timestamp- 01:42
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2FejHEx1dWBxEdhtpgDsH7xN_doc.png?alt=media&token=44d7a092-4a92-4719-b7ac-51d7c30499d0
Description- The Direction control dictates how child components are laid out within the container. Selecting row aligns components from left to right. Selecting column arranges them from top to bottom. The wrap toggle, when enabled, allows children to move to the next row or column if the container runs out of space. For the wrap property to function correctly, make sure to define the relevant dimension—such as width or height—using a number or percentage.

Title- Width
Timestamp- 02:10
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2F1byJGUV3ofw2XwaVW7HCSG_doc.png?alt=media&token=a7079205-4b76-4175-95d8-71cc4318f2bb
Description- The Width control determines the container's horizontal size. Fill stretches the container to occupy all available horizontal space. Hug adjusts the width based on the content inside the container. A custom number sets a fixed width.

Title- Height
Timestamp- 02:28
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2Fs8kC4jqx3GJXA9UNeYTpD2_doc.png?alt=media&token=8d116430-0c52-4d0b-8f37-dc328e7cdc15
Description- The Height control works similarly to Width but affects the vertical dimension of the container, allowing you to control how much vertical space it occupies. Fill stretches the container vertically to use available space. Hug adjusts the height based on the content. A custom number defines a fixed height.

Title- Clip Content
Timestamp- 02:48
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2FhdF3wipyk8WcKaCDRzJcMs_doc.png?alt=media&token=2bd108fb-8b22-4abc-9d88-427148cc7daf
Description- The Clip Content toggle controls how overflowing content is handled. When enabled, scrolling options become available if the content exceeds the container size. You can choose horizontal scrolling, vertical scrolling, or both, depending on how the content overflows.

Title- Alignment
Timestamp- 03:05
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2FbbhAHkN3YxFTA94WrT2bZr_doc.png?alt=media&token=9c4466bf-9083-4ce2-90f3-5a9cf5344582
Description- The Alignment feature positions child components within the container. It uses a 3×3 grid system to define placement. This provides nine alignment options, such as Top-Left, Top-Center, Center, and Bottom-Right.

Title- Gap
Timestamp- 03:22
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2FwbxgTKJVgzBbP7QHeiw9ML_doc.png?alt=media&token=a0c26766-50be-4d48-819c-9ebddeb823c0
Description- The Gap feature controls the spacing between child components. When Direction is set to row, the spacing is applied horizontally. When Direction is set to column, the spacing is applied vertically. Gap values can be configured in two ways: Auto — child components expand to fill the available space. Custom value — spacing is defined explicitly using units.

Title- Padding
Timestamp- 03:49
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2FgzjcomzaRoUJDYiTzWFdNt_doc.png?alt=media&token=879303a8-64b3-43d9-99fb-22925b8235d2
Description- Padding provides spacing around the content inside the container. You can set padding for left-right and top-bottom. You can also assign padding independently for all four sides for finer control.

Title- Summary
Timestamp- 04:02
Thumbnail- https://static.guidde.com/v0/qg%2FUHEVgZL3MXReLMMFtXRKKLRtXmG3%2F5o5iUfSnGjfTmySi58nwF8%2FmxPC6AC2r7Wm8wVJmpx3YG_doc.png?alt=media&token=4e1e7010-6aa9-4041-9022-387fdb90a29d
Description- In summary, Auto Layout in WaveMaker offers a powerful and flexible system for managing component layouts. By understanding its approaches and controls, developers can create efficient and consistent user interfaces.
