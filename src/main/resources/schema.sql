CREATE TABLE IF NOT EXISTS instructors (
     instructor_id SERIAL PRIMARY KEY,
     instructor_name VARCHAR(100) NOT NULL,
     email VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS courses (
     course_id SERIAL PRIMARY KEY,
     course_name VARCHAR(100) NOT NULL ,
     description TEXT NOT NULL ,
     instructor_id INT,
     FOREIGN KEY (instructor_id) REFERENCES instructors(instructor_id)
);

CREATE TABLE IF NOT EXISTS students (
  student_id SERIAL PRIMARY KEY,
  student_name VARCHAR(100) NOT NULL ,
  email VARCHAR(100) NOT NULL ,
  phone_number VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS student_course (
    student_id INT NOT NULL ,
    course_id INT NOT NULL ,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);