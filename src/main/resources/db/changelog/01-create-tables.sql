--liquibase formatted sql

--changeset dev:001-create-tables
CREATE TABLE teachers (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);
CREATE TABLE courses (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    teacher_id  BIGINT NOT NULL REFERENCES teachers (id)
);
CREATE TABLE groups (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);
CREATE TABLE students (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);
CREATE TABLE students_groups (
    student_id BIGINT NOT NULL REFERENCES students(id),
    group_id BIGINT NOT NULL REFERENCES groups(id),
    PRIMARY KEY (student_id, group_id)
);
CREATE TABLE schedules (
    id BIGSERIAL PRIMARY KEY,
    group_id BIGINT NOT NULL REFERENCES groups(id),
    teacher_id  BIGINT NOT NULL REFERENCES teachers (id),
    course_id BIGINT NOT NULL REFERENCES courses(id),
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL
);