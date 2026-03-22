package org.example.homeworkmybatis.service;

import jakarta.validation.constraints.PositiveOrZero;
import org.example.homeworkmybatis.model.entity.Student;
import org.example.homeworkmybatis.model.request.StudentRequest;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents(@PositiveOrZero Integer page, @PositiveOrZero Integer size);

    Student getStudentById(Long studentId);

    Student registerStudent(StudentRequest request);

    Student getUpdateStudent(Long studentId, StudentRequest request);

    Student deleteStudent(Long studentId);
}
