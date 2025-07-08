-- First clear the join table to avoid FK constraint violations
DELETE FROM students_courses;

-- Then clear dependent and base tables
DELETE FROM students;
DELETE FROM courses;
DELETE FROM groups;

-- Reset auto-increment sequences (optional, PostgreSQL only)
-- Replace with your actual sequence names if different
ALTER SEQUENCE students_student_id_seq RESTART WITH 1;
ALTER SEQUENCE courses_course_id_seq RESTART WITH 1;
ALTER SEQUENCE groups_group_id_seq RESTART WITH 1;