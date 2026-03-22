package org.example.homeworkmybatis.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.homeworkmybatis.model.entity.Student;
import org.example.homeworkmybatis.model.request.StudentRequest;
import org.example.homeworkmybatis.repository.CourseRepository;
import org.example.homeworkmybatis.repository.StudentRepository;
import org.example.homeworkmybatis.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository ;
    private final CourseRepository courseRepository ;

    @Override
    public List<Student> getAllStudents(Integer page, Integer size) {
        Integer offset = (page -1) * size ;
        return studentRepository.getAllStudents(offset,size);
    }

    @Override
    public Student getStudentById(Long studentId) {
        return studentRepository.getStudentById(studentId);
    }

    @Override
    public Student registerStudent(StudentRequest request) {
        Student student = studentRepository.registerStudent(request);

        for(Long courseId : request.getCourseId()) {
            courseRepository.insertStudentCourse(student.getStudentId(),courseId);
        }

        return studentRepository.getStudentById(student.getStudentId()) ;
    }

    @Override
    public Student getUpdateStudent(Long studentId, StudentRequest request) {

        Student student = studentRepository.updateStudent(studentId,request);
        courseRepository.deleteStudentCourses(studentId);

        if(request.getCourseId() != null) {
            for(Long courseId : request.getCourseId()) {
                courseRepository.insertStudentCourse(student.getStudentId(),courseId);
            }
        }

        return studentRepository.getStudentById(studentId);
    }

    @Override
    @Transactional
    public Student deleteStudent(Long studentId) {
        Student studentToDelete = studentRepository.getStudentById(studentId);

        if(studentToDelete == null){
            return null ;
        }
        courseRepository.deleteStudentCourses(studentId); ;
        studentRepository.deleteStudent(studentId);

        return studentToDelete;
    }
}
