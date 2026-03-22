package org.example.homeworkmybatis.service;

import jakarta.validation.constraints.PositiveOrZero;
import org.example.homeworkmybatis.model.entity.Course;
import org.example.homeworkmybatis.model.entity.Instructor;
import org.example.homeworkmybatis.model.request.CourseRequest;

import java.util.List;

public interface CourseService {

    List<Course> getAllCourse(@PositiveOrZero Integer page, @PositiveOrZero Integer size);

    Course getInstructorByid(Long instructorId);

    Course registerCourse(CourseRequest request);

    Course updateCourse(Long courseId, CourseRequest request);

    Course deleteCourse(Long courseId);
}
