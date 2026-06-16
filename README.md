Recording : https://drive.google.com/file/d/1eyT8uevZcwc1EOfI_emq3soMleSO0xHA/view?usp=sharing

Race Condition / Data Corruption via Multi-tab Session Sync
Issue Summary: Session conflicts and potential data loss when a user performs project actions simultaneously across multiple browser tabs.

Severity: High

Pre-conditions: User is logged into a single account in two different browser tabs.

Steps to Reproduce:
Tab 1: Navigate to the dashboard and open Project A.

Tab 2: Navigate to the dashboard and open Project B.

Tab 1: Click the Teach AI tab and initiate a large file upload for Project A.

Tab 2: While Tab 1 is uploading, immediately click Publish on Project B.

Expected Result:
Each tab operates independently within its respective project scope. Project A processes the upload, and Project B publishes successfully without interference.

Actual Result:
The background file upload thread in Tab 1 links its payload to the active UI state context updated by Tab 2. As a result, the document meant for Project A is injected into Project B, causing data leakage and an incomplete training state error.
