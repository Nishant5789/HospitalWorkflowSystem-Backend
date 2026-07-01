For your project, don't make the use case diagram hospital-specific. It should represent the Workflow Engine, with the hospital workflow as one example.
Actors
Administrator
Reception
Primary Doctor
OT Doctor
Billing Executive
MRD Executive

Use Case Diagram
                                     +--------------------------------------------------+
                                      |          Dynamic Approval Workflow Engine        |
                                      |                                                  |
 Administrator ---------------------->| Login                                           |
        |                             |                                                  |
        |---------------------------->| Manage Users                                    |
        |---------------------------->| Manage Roles                                    |
        |---------------------------->| Manage Departments                              |
        |---------------------------->| Manage Workflows                                |
        |---------------------------->| Manage Workflow Statuses                        |
        |---------------------------->| Manage Workflow Transitions                     |
        |---------------------------->| Manage Workflow Actions                         |
        |---------------------------->| View Workflow History                           |
        |---------------------------->| View Reports                                    |
                                      |                                                  |
 Reception -------------------------->| Login                                           |
        |---------------------------->| Register Patient                                |
        |---------------------------->| View Assigned Tasks                             |
                                      |                                                  |
 Primary Doctor --------------------->| Login                                           |
        |---------------------------->| View Assigned Tasks                             |
        |---------------------------->| Approve Assessment                              |
        |---------------------------->| Reject Assessment                               |
        |---------------------------->| Approve Final Report                            |
                                      |                                                  |
 OT Doctor -------------------------->| Login                                           |
        |---------------------------->| View Assigned Tasks                             |
        |---------------------------->| Submit Assessment                               |
                                      |                                                  |
 Billing Executive ------------------>| Login                                           |
        |---------------------------->| View Pending Payments                           |
        |---------------------------->| Collect Payment                                 |
                                      |                                                  |
 MRD Executive ---------------------->| Login                                           |
        |---------------------------->| Verify Documents                                |
        |---------------------------->| Generate Report                                 |
        |---------------------------->| Deliver Report                                  |
        |---------------------------->| View Workflow History                           |
                                      +--------------------------------------------------+


Use Cases by Actor
Administrator
Login
Manage Users
Manage Roles
Manage Departments
Manage Workflows
Manage Statuses
Manage Transitions
Manage Actions
View Workflow History
View Reports

Reception
Login
Register Patient
View Assigned Tasks

Primary Doctor
Login
View Assigned Tasks
Approve Assessment
Reject Assessment
Approve Final Report

OT Doctor
Login
View Assigned Tasks
Submit Assessment

Billing Executive
Login
View Pending Payments
Collect Payment

MRD Executive
Login
View Assigned Tasks
Verify Documents
Generate Report
Deliver Report
View Workflow History

Why this is a good first use case diagram
This diagram keeps the focus on your Workflow Engine while using the hospital process as the example workflow. It also maps cleanly to the modules you'll implement:
User Management
Role Management
Department Management
Workflow Management
Status Management
Transition Management
Workflow Execution
Workflow History
Authentication
Reports
Once this is complete, the next UML diagram you should create is the Class Diagram, because it directly defines the entities and relationships you'll use in your Spring Boot application.

