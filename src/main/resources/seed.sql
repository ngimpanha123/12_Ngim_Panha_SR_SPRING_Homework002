INSERT INTO instructors (instructor_name, email) VALUES
('Dr. John Smith', 'john.smith@example.com'),
('Prof. Alice Brown', 'alice.brown@example.com'),
('Mr. David Lee', 'david.lee@example.com');

INSERT INTO courses (course_name, description, instructor_id) VALUES
('Database Systems', 'Learn SQL and database design', 1),
('Web Development', 'HTML, CSS, JavaScript basics', 2),
('Data Structures', 'Algorithms and data structures', 1),
('Machine Learning', 'Intro to ML concepts', 3);

INSERT INTO students (student_name, email, phone_number) VALUES
('Emma Watson', 'emma@example.com', '123456789'),
('Liam Johnson', 'liam@example.com', '987654321'),
( 'Olivia Brown', 'olivia@example.com', '456123789'),
( 'Noah Davis', 'noah@example.com', '789456123');

INSERT INTO student_course (student_id, course_id) VALUES
(1, 1),
(1, 2),
(2, 3),
(2, 1),
(3, 1);