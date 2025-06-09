-- --------------------------------------------
-- 1. Use existing schema
-- --------------------------------------------

-- Create schema if it doesn't already exist
CREATE SCHEMA IF NOT EXISTS school;

-- Switch to the school schema
SET search_path TO school;

-- --------------------------------------------
-- 2. Drop Tables If They Exist (correct order)
-- --------------------------------------------

DROP TABLE IF EXISTS students_courses;
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS courses;
DROP TABLE IF EXISTS groups;

-- --------------------------------------------
-- 3. Create Tables with Relationships
-- --------------------------------------------

-- GROUPS TABLE
CREATE TABLE groups (
    group_id SERIAL PRIMARY KEY,
    group_name VARCHAR(10) UNIQUE NOT NULL
);

-- STUDENTS TABLE
CREATE TABLE students (
    student_id SERIAL PRIMARY KEY,
    group_id INT REFERENCES groups(group_id) ON DELETE SET NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL
);

-- COURSES TABLE
CREATE TABLE courses (
    course_id SERIAL PRIMARY KEY,
    course_name VARCHAR(100) UNIQUE NOT NULL,
    course_description TEXT
);

-- STUDENTS_COURSES TABLE (Many-to-Many)
CREATE TABLE students_courses (
    student_id INT REFERENCES students(student_id) ON DELETE CASCADE,
    course_id INT REFERENCES courses(course_id) ON DELETE CASCADE,
    PRIMARY KEY (student_id, course_id)
);