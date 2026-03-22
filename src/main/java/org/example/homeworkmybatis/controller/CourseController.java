package org.example.homeworkmybatis.controller;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;
import org.example.homeworkmybatis.model.entity.Course;
import org.example.homeworkmybatis.model.entity.Instructor;
import org.example.homeworkmybatis.model.request.CourseRequest;
import org.example.homeworkmybatis.model.response.ApiResponse;
import org.example.homeworkmybatis.service.CourseService;
import org.example.homeworkmybatis.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService ;
    private final InstructorService instructorService ;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourse(
            @PositiveOrZero @RequestParam(defaultValue = "1") Integer page,
            @PositiveOrZero @RequestParam(defaultValue = "10") Integer size) {

        List<Course> courses = courseService.getAllCourse(page, size);

        ApiResponse<List<Course>> response = ApiResponse.<List<Course>>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Course fetch Successfully")
                .payload(courses)
                .timestamp(Instant.now())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(
            @PathVariable("course-id") Long courseId) {

        Course course = courseService.getInstructorByid(courseId);

        if (course == null) {
            ApiResponse<Course> response = ApiResponse.<Course>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("Course NOT FOUND")
                    .payload(null)
                    .timestamp(Instant.now())
                    .build();

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Course fetched successfully")
                .payload(course)
                .timestamp(Instant.now())
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> registerCourse(@RequestBody CourseRequest request){

        Instructor instructor = instructorService.getInstructorByid(request.getInstructorId());

        if (instructor == null) {
            ApiResponse<Course> response = ApiResponse.<Course>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("No instructors found with the given ID")
                    .payload(null)
                    .timestamp(Instant.now())
                    .build();

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        Course course = courseService.registerCourse(request);

        ApiResponse<Course> response = ApiResponse.<Course>builder().success(true).status(HttpStatus.OK).message("Course created successfully").payload(course).timestamp(Instant.now()).build();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable("course-id") Long courseId, @RequestBody CourseRequest request){

        Course course = courseService.getInstructorByid(courseId);

        if (course == null){
            ApiResponse<Course> response = ApiResponse.<Course>builder().success(false).status(HttpStatus.NOT_FOUND).message("Course Not found").payload(null).timestamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response) ;
        }
        Instructor instructor = instructorService.getInstructorByid(request.getInstructorId());

        if (instructor == null) {
            ApiResponse<Course> response = ApiResponse.<Course>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("No instructors found with the given ID")
                    .payload(null)
                    .timestamp(Instant.now())
                    .build();

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        course = courseService.updateCourse(courseId,request) ;
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Course Update Successfully")
                .payload(course)
                .timestamp(Instant.now())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourse(@PathVariable("course-id") Long courseId){

        Course course = courseService.getInstructorByid(courseId);

        if (course == null){
            ApiResponse<Course> response = ApiResponse.<Course>builder().success(false).status(HttpStatus.NOT_FOUND).message("Course Not found").payload(null).timestamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response) ;
        }

        course = courseService.deleteCourse(courseId) ;
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Course Update Successfully")
                .payload(course)
                .timestamp(Instant.now())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
