Sample Workflow: Hospital Medical Report Approval
Purpose
This workflow demonstrates how the Dynamic Approval Workflow Engine can automate a hospital's medical report approval process using configurable statuses, actors, transitions, and permissions.
Note: This project is not a complete Hospital Management System. It only implements the Medical Report Approval Workflow to showcase the workflow engine.

Actors
Actor
Responsibility
Reception
Register patient and initiate workflow
Primary Doctor
Review patient, approve/reject assessment and final report
OT Doctor
Perform assessment and submit findings
MRD Executive
Verify documents, prepare and deliver report
Billing Executive
Collect payment for report
Administrator
Configure workflows, statuses, roles, transitions and users


Workflow
Step 1 – Patient Registration
Actor: Reception
Actions
Register Patient
Create Report Request
Assign Primary Doctor
Next Status
REGISTERED

Step 2 – Doctor Consultation
Actor: Primary Doctor
Actions
Review patient
Decide whether OT assessment is required
Decision
Assessment Required
↓
REFERRED_FOR_ASSESSMENT
No Assessment Required
↓
READY_FOR_BILLING

Step 3 – OT Assessment
Actor: OT Doctor
Actions
Perform assessment
Upload assessment notes
Submit assessment
Next Status
ASSESSMENT_COMPLETED

Step 4 – Doctor Review
Actor: Primary Doctor
Available Actions
Approve
↓
APPROVED
Reject
↓
REASSESSMENT_REQUIRED

Step 5 – MRD Verification
Actor: MRD Executive
Actions
Verify doctor approval
Verify required documents
Decision
Documents Missing
↓
PENDING_DOCUMENTS
Documents Complete
↓
READY_FOR_BILLING

Step 6 – Billing
Actor: Billing Executive
Actions
Generate payment request
Receive payment
Payment Pending
↓
PAYMENT_PENDING
Payment Completed
↓
PAYMENT_COMPLETED

Step 7 – Report Preparation
Actor: MRD Executive
Actions
Generate medical report
Upload report
Next Status
REPORT_PREPARED

Step 8 – Final Approval
Actor: Primary Doctor
Available Actions
Approve
↓
REPORT_APPROVED
Reject
↓
REPORT_CORRECTION_REQUIRED

Step 9 – Report Delivery
Actor: MRD Executive
Actions
Print report
Download PDF
Deliver report to patient
Next Status
COMPLETED

Workflow Statuses
REGISTERED
REFERRED_FOR_ASSESSMENT
ASSESSMENT_COMPLETED
APPROVED
REASSESSMENT_REQUIRED
PENDING_DOCUMENTS
READY_FOR_BILLING
PAYMENT_PENDING
PAYMENT_COMPLETED
REPORT_PREPARED
REPORT_APPROVED
REPORT_CORRECTION_REQUIRED
COMPLETED

Role-Based Access
Reception
Can
Register Patient
View Registration Details
Cannot
View Assessment
View Billing
Generate Report

Primary Doctor
Can
View Patient Details
View Assessment
Approve Assessment
Reject Assessment
Final Report Approval
Cannot
Collect Payment
OT Doctor
Can
View Assigned Assessments
Submit Assessment
Cannot
Register Patient
Billing
Generate Report

Billing Executive
Can
View Payment Requests
Collect Payment
Cannot
View Doctor Assessment
Approve Report

MRD Executive
Can
Verify Documents
Generate Report
Deliver Report
Cannot
Modify Assessment
Collect Payment

Administrator
Can
Manage Users
Manage Roles
Manage Departments
Configure Workflows
Configure Statuses
Configure Transitions
Configure Permissions
View Audit Logs

Workflow Features Demonstrated
Dynamic Workflow Configuration
Dynamic Status Management
Dynamic Transitions
Role-Based Access Control (RBAC)
Department-Based Access
Workflow Execution Engine
Workflow History / Audit Trail

Out of Scope (Future Enhancements)
The following features are intentionally excluded from Version 1 to keep the project focused:
Parallel Approvals
Multiple Doctor Approvals
Department-wise Sequential Approval
Dynamic Rule Builder
SLA & Escalation
Email/SMS Notifications
File Versioning
Digital Signature
Workflow Templates
Drag-and-Drop Workflow Designer
BPMN Support
Multi-Hospital Support
Patient Appointment Management
Pharmacy
Laboratory Management
Inventory Management
Complete Electronic Medical Records (EMR)

Project Scope
The objective of this project is to build a generic Dynamic Approval Workflow Engine. The Hospital Medical Report Approval process serves only as a sample implementation to demonstrate the engine's capabilities. The engine is designed to be reusable for other approval processes such as Leave Management, Purchase Requests, Insurance Claims, Expense Approvals, and similar workflows without requiring code changes.

