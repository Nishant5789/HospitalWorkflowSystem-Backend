CREATE TABLE roles
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE departments
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE users
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    role_id BIGINT,
    department_id BIGINT,

    CONSTRAINT fk_user_role
        FOREIGN KEY(role_id)
            REFERENCES roles(id),

    CONSTRAINT fk_user_department
        FOREIGN KEY(department_id)
            REFERENCES departments(id)
);

CREATE TABLE patients
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    patient_number VARCHAR(30) NOT NULL UNIQUE,

    first_name VARCHAR(100) NOT NULL,

    last_name VARCHAR(100),

    gender VARCHAR(20) NOT NULL,

    date_of_birth DATE,

    mobile_number VARCHAR(20),

    email VARCHAR(150),

    blood_group VARCHAR(10),

    address TEXT,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE workflow_cases
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    case_number VARCHAR(50) NOT NULL UNIQUE,

    patient_id BIGINT NOT NULL,

    assigned_doctor_id BIGINT,

    status VARCHAR(50) NOT NULL,

    current_department VARCHAR(50) NOT NULL,

    priority VARCHAR(20),

    remarks TEXT,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_workflow_case_patient
        FOREIGN KEY (patient_id)
            REFERENCES patients(id),

    CONSTRAINT fk_workflow_case_doctor
        FOREIGN KEY (assigned_doctor_id)
            REFERENCES users(id)
);

CREATE TABLE workflow_history
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    workflow_case_id BIGINT NOT NULL,

    action VARCHAR(100) NOT NULL,

    from_department VARCHAR(50),

    to_department VARCHAR(50),

    previous_status VARCHAR(100),

    current_status VARCHAR(100),

    remarks TEXT,

    performed_by BIGINT,

    performed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_workflow_history_case
        FOREIGN KEY (workflow_case_id)
            REFERENCES workflow_cases(id),

    CONSTRAINT fk_workflow_history_user
        FOREIGN KEY (performed_by)
            REFERENCES users(id)
);

CREATE TABLE assessments
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    workflow_case_id BIGINT NOT NULL,

    assessment_notes TEXT,

    diagnosis TEXT,

    recommended_treatment TEXT,

    status VARCHAR(50),

    assessed_by BIGINT,

    assessed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_assessment_case
        FOREIGN KEY (workflow_case_id)
            REFERENCES workflow_cases(id),

    CONSTRAINT fk_assessment_user
        FOREIGN KEY (assessed_by)
            REFERENCES users(id)
);

CREATE TABLE workflow_billing
(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,

    workflow_case_id BIGINT NOT NULL UNIQUE,

    consultation_fee DOUBLE NOT NULL,

    medicine_fee DOUBLE NOT NULL,

    lab_fee DOUBLE NOT NULL,

    other_charges DOUBLE NOT NULL,

    total_amount DOUBLE NOT NULL,

    payment_status VARCHAR(20),

    billed_at DATETIME,

    CONSTRAINT fk_workflow_billing_case
        FOREIGN KEY (workflow_case_id)
            REFERENCES workflow_cases(id)
);