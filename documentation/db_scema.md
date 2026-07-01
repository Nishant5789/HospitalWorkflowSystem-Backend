Since your project is a Hospital Medical Report Workflow System, I recommend not creating separate tables for each department (doctor, billing, MRD, OT). Instead, design it as a workflow-driven system. Every department works on the same Workflow Instance and Tasks.
This is how enterprise workflow systems are typically designed.

Database Schema
+----------------+
|  departments   |
+----------------+
|
|
|
+----------------+
|     roles      |
+----------------+
|
|
|
+----------------+
|     users      |
+----------------+
|
|
|
+----------------+
|    patients    |
+----------------+
|
|
▼
+----------------------+
| workflow_instances   |
+----------------------+
|
+--------------+---------------+
|                              |
▼                              ▼
workflow_tasks               workflow_history
|
|
▼
workflow_comments
|
▼
attachments

workflow_instances
|
▼
payments

workflow_instances
|
▼
assessment_reports

workflow_instances
|
▼
medical_reports


1. departments
   department
----------
id
name
description
active
created_at
updated_at

Example
Reception

Primary Doctor

OT

Billing

MRD


2. roles
   roles
------

id

name

description

Example
ADMIN

RECEPTION

PRIMARY_DOCTOR

OT_DOCTOR

MRD

BILLING


3. users
   users
--------

id

employee_id

first_name

last_name

email

password

phone

department_id

role_id

active

created_at

updated_at

Relationship
Department

↓

Many Users

Role

↓

Many Users


4. patients
   patients
-----------

id

patient_number

first_name

last_name

dob

gender

phone

address

registered_by

primary_doctor_id

created_at

updated_at


5. workflow_instances ⭐
   One row per workflow.
   workflow_instances
------------------------

id

patient_id

current_status

assigned_department

assigned_user

started_at

completed_at

priority

remarks

version

Example
Patient

↓

REGISTERED

↓

assigned to

Primary Doctor

This is the main workflow table.

6. workflow_tasks ⭐⭐⭐
   Every department receives tasks here.
   workflow_tasks
---------------------

id

workflow_id

task_name

assigned_department

assigned_user

status

created_at

completed_at

due_date

Example
Verify Documents

↓

assigned

↓

MRD

Another
Receive Payment

↓

assigned

↓

Billing


7. workflow_history
   Audit table.
   workflow_history
-------------------------

id

workflow_id

performed_by

previous_status

current_status

action

remarks

performed_at

Never update.
Only insert.

8. workflow_comments
   workflow_comments
------------------------

id

workflow_id

comment

commented_by

created_at


9. attachments
   attachments
----------------

id

workflow_id

file_name

file_type

file_path

uploaded_by

uploaded_at

Stores
ECG
X-ray
Assessment PDF
Medical Report

10. assessment_reports
    Only OT fills this.
    assessment_reports
--------------------------

id

workflow_id

doctor_id

assessment_notes

diagnosis

recommendation

created_at


11. payments
    payments
------------

id

workflow_id

amount

payment_mode

transaction_reference

receipt_number

paid_by

paid_at


12. medical_reports
    MRD generates report.
    medical_reports
-----------------------

id

workflow_id

report_number

report_file

generated_by

approved_by

generated_at

approved_at


Entity Relationship
Department (1)
|
|------< Users >------(1) Role

Users (1)
|
| registers
▼
Patients (N)

Patients (1)
|
▼
Workflow Instance (1)
|
├──────────────┐
│              │
▼              ▼
Workflow Task   Workflow History
│
├──────────────┐
│              │
▼              ▼
Comments      Attachments
│
├──────────────┐
│              │
▼              ▼
Assessment     Payment
│
▼
Medical Report


Workflow Status Enum
REGISTERED

REFERRED_FOR_ASSESSMENT

ASSESSMENT_COMPLETED

APPROVED

PENDING_DOCUMENTS

READY_FOR_BILLING

PAYMENT_COMPLETED

REPORT_PREPARED

REPORT_APPROVED

COMPLETED

REASSESSMENT_REQUIRED

REPORT_CORRECTION_REQUIRED


Task Names
Patient Registration

Doctor Review

OT Assessment

Assessment Approval

Document Verification

Receive Payment

Generate Report

Final Approval

Deliver Report


Why this design?
This schema follows a workflow-centric approach:
workflow_instances tracks the overall progress of each patient's report request.
workflow_tasks represents the current work assigned to a department or user.
workflow_history provides a complete audit trail.
Specialized tables (assessment_reports, payments, medical_reports) store business-specific data without cluttering the core workflow tables.
This separation keeps the workflow engine generic while allowing each department to maintain its own domain data.
Suggested next step
Before implementing JPA entities, define the workflow transitions in a table. For example:
Current Status
Action
Next Status
Next Role
REGISTERED
Refer to OT
REFERRED_FOR_ASSESSMENT
OT_DOCTOR
REGISTERED
Skip OT
READY_FOR_BILLING
BILLING
REFERRED_FOR_ASSESSMENT
Submit Assessment
ASSESSMENT_COMPLETED
PRIMARY_DOCTOR
ASSESSMENT_COMPLETED
Approve
APPROVED
MRD
APPROVED
Verify Documents
READY_FOR_BILLING
BILLING
READY_FOR_BILLING
Receive Payment
PAYMENT_COMPLETED
MRD
PAYMENT_COMPLETED
Generate Report
REPORT_PREPARED
PRIMARY_DOCTOR
REPORT_PREPARED
Approve Report
REPORT_APPROVED
MRD
REPORT_APPROVED
Deliver Report
COMPLETED
END

That transition table becomes the foundation of your workflow engine and makes adding or changing workflow rules much easier later.

