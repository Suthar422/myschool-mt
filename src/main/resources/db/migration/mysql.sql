-- MySchool initial multi-tenant schema, MySQL 8.0.16+ / InnoDB
-- Fresh database only. Do not apply directly over an existing schema.
-- schools.id IS tenantId. There is no separate tenant table.
-- School admins provision user accounts; staff means teachers for now.

CREATE database if not exists school_db;

USE school_db;
ALTER TABLE schools
    MODIFY COLUMN created_at DATETIME(6)
        NOT NULL DEFAULT CURRENT_TIMESTAMP(6);

ALTER TABLE schools
    MODIFY COLUMN updated_at DATETIME(6)
        NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
        ON UPDATE CURRENT_TIMESTAMP(6);


CREATE TABLE schools (
    id BIGINT NOT NULL AUTO_INCREMENT,
    school_code VARCHAR(24) NOT NULL,
    school_name VARCHAR(160) NOT NULL,
    contact_email VARCHAR(254) NOT NULL,
    contact_phone VARCHAR(30) NULL,
    address_line1 VARCHAR(250) NULL,
    city VARCHAR(100) NULL,
    state VARCHAR(100) NULL,
    postal_code VARCHAR(20) NULL,
    country_code CHAR(2) NOT NULL DEFAULT 'IN',
    status VARCHAR(24) NOT NULL DEFAULT 'PENDING',
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    PRIMARY KEY (id),
    CONSTRAINT uq_school_code UNIQUE (school_code),
    CONSTRAINT ck_school_status CHECK (status IN ('PENDING','ACTIVE','SUSPENDED'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    tenant_id BIGINT NOT NULL,
    username VARCHAR(100) NOT NULL,
    email VARCHAR(254) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NULL,
    role VARCHAR(24) NOT NULL,
    status VARCHAR(24) NOT NULL DEFAULT 'INVITED',
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    PRIMARY KEY (id),
    CONSTRAINT uq_users_tenant_id UNIQUE (tenant_id, id),
    CONSTRAINT uq_users_tenant_username UNIQUE (tenant_id, username),
    CONSTRAINT fk_users_school FOREIGN KEY (tenant_id) REFERENCES schools(id) ON DELETE RESTRICT,
    CONSTRAINT ck_users_role CHECK (role IN ('SCHOOL_ADMIN','STAFF','STUDENT')),
    CONSTRAINT ck_users_status CHECK (status IN ('PENDING_VERIFICATION','ACTIVE','DISABLED'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE staffs (
    id BIGINT NOT NULL AUTO_INCREMENT,
    tenant_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    employee_code VARCHAR(40) NOT NULL,
    designation VARCHAR(100) NULL,
    department VARCHAR(100) NULL,
    joining_date DATE NULL,
    status VARCHAR(24) NOT NULL DEFAULT 'ACTIVE',
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    PRIMARY KEY (id),
    CONSTRAINT uq_staffs_tenant_id UNIQUE (tenant_id, id),
    CONSTRAINT uq_staffs_tenant_user UNIQUE (tenant_id, user_id),
    CONSTRAINT uq_staffs_tenant_employee UNIQUE (tenant_id, employee_code),
    CONSTRAINT fk_staffs_school FOREIGN KEY (tenant_id) REFERENCES schools(id) ON DELETE RESTRICT,
    CONSTRAINT fk_staffs_user_school FOREIGN KEY (tenant_id, user_id)
      REFERENCES users(tenant_id,id) ON DELETE RESTRICT,
    CONSTRAINT ck_staff_status CHECK (status IN ('ACTIVE','INACTIVE'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE students (
    id BIGINT NOT NULL AUTO_INCREMENT,
    tenant_id BIGINT NOT NULL,
    user_id BIGINT NULL, -- optional: create account only when student login is needed
    admission_number VARCHAR(50) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NULL,
    date_of_birth DATE NULL,
    admission_date DATE NULL,
    guardian_name VARCHAR(150) NULL,
    guardian_phone VARCHAR(30) NULL,
    status VARCHAR(24) NOT NULL DEFAULT 'ACTIVE',
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    PRIMARY KEY (id),
    CONSTRAINT uq_students_tenant_id UNIQUE (tenant_id, id),
    CONSTRAINT uq_students_tenant_admission UNIQUE (tenant_id, admission_number),
    CONSTRAINT uq_students_tenant_user UNIQUE (tenant_id, user_id),
    CONSTRAINT fk_students_school FOREIGN KEY (tenant_id) REFERENCES schools(id) ON DELETE RESTRICT,
    CONSTRAINT fk_students_user_school FOREIGN KEY (tenant_id, user_id)
      REFERENCES users(tenant_id,id) ON DELETE RESTRICT,
    CONSTRAINT ck_student_status CHECK (status IN ('ACTIVE','INACTIVE','GRADUATED'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
