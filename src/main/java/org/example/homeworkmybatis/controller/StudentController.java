package org.example.homeworkmybatis.controller;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;
import org.example.homeworkmybatis.model.entity.Course;
import org.example.homeworkmybatis.model.entity.Student;
import org.example.homeworkmybatis.model.request.StudentRequest;
import org.example.homeworkmybatis.model.response.ApiResponse;
import org.example.homeworkmybatis.service.CourseService;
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
    private final CourseService courseService ;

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
    public ResponseEntity<ApiResponse<Student>> registerStudent(@RequestBody StudentRequest request){

        if(request.getCourseId() != null && !request.getCourseId().isEmpty()){
            for(Long courseId : request.getCourseId()){
                Course course = courseService.getCourseByid(courseId) ;

                if(course == null){
                    ApiResponse<Student> errorResponse = ApiResponse.<Student>builder()
                            .success(false)
                            .status(HttpStatus.NOT_FOUND)
                            .message("Registration failed: Course with ID " + courseId + " not found")
                            .payload(null)
                            .timestamp(Instant.now())
                            .build();

                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse) ;
                }
            }
        }

        Student student = studentService.registerStudent(request);
        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK).message("Insert Data Successfully").payload(student).timestamp(Instant.now()).build();

        return ResponseEntity.status(HttpStatus.OK).body(response) ;

    }

    @PutMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> updateStudent(@PathVariable("student-id") Long studentId,@RequestBody StudentRequest request){

        Student student = studentService.getStudentById(studentId);

        if(student == null){
            ApiResponse<Student> response = ApiResponse.<Student>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("No student not found with the given ID")
                    .payload(null)
                    .timestamp(Instant.now())
                    .build();

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        if(request.getCourseId() != null && !request.getCourseId().isEmpty()){
            for(Long courseId : request.getCourseId()){
                Course course = courseService.getCourseByid(courseId) ;

                if(course == null){
                    ApiResponse<Student> errorResponse = ApiResponse.<Student>builder()
                            .success(false)
                            .status(HttpStatus.NOT_FOUND)
                            .message("Registration failed: Course with ID " + courseId + " not found")
                            .payload(null)
                            .timestamp(Instant.now())
                            .build();

                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse) ;
                }
            }
        }

        studentService.getUpdateStudent(studentId,request);

        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK).message("This student update Successfully").payload(student).timestamp(Instant.now()).build();

        return ResponseEntity.status(HttpStatus.OK).body(response) ;
    }

    @DeleteMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> deleteStudent(@PathVariable("student-id") Long studentId){
        Student student = studentService.getStudentById(studentId);

        if(student == null){
            ApiResponse<Student> response = ApiResponse.<Student>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("No student not found with the given ID")
                    .payload(null)
                    .timestamp(Instant.now())
                    .build();

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        studentService.deleteStudent(studentId);

        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK).message("Delete Student Successfully").payload(student).timestamp(Instant.now()).build() ;

        return ResponseEntity.status(HttpStatus.OK).body(response) ;
    }
}
