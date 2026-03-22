package org.example.homeworkmybatis.controller;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;
import org.example.homeworkmybatis.model.entity.Student;
import org.example.homeworkmybatis.model.request.StudentRequest;
import org.example.homeworkmybatis.model.response.ApiResponse;
import org.example.homeworkmybatis.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService ;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents(@PositiveOrZero @RequestParam(defaultValue = "1") Integer page, @PositiveOrZero @RequestParam(defaultValue = "10") Integer size){
        List<Student> students = studentService.getAllStudents(page,size);

        ApiResponse<List<Student>> response = ApiResponse.<List<Student>>builder().success(true).status(HttpStatus.OK).message("Students retrieved successfully").payload(students).timestamp(Instant.now()).build();

        return ResponseEntity.ok(response) ;
    }

    @GetMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable("student-id") Long studentId){
        Student student = studentService.getStudentById(studentId);

        if (student == null){
            ApiResponse<Student> response = ApiResponse.<Student>builder().success(false).status(HttpStatus.NOT_FOUND).message("Student not found successfully").payload(student).timestamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK).message("Student fetched successfully").payload(student).timestamp(Instant.now()).build();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public Student registerStudent(@RequestBody StudentRequest request){
        return studentService.registerStudent(request) ;
    }

    @PutMapping("/{student-id}")
    public Student updateStudent(@PathVariable("student-id") Long studentId,@RequestBody StudentRequest request){
        return studentService.getUpdateStudent(studentId,request);
    }

    @DeleteMapping("/{student-id}")
    public Student deleteStudent(@PathVariable("student-id") Long studentId){
        return studentService.deleteStudent(studentId);
    }
}
