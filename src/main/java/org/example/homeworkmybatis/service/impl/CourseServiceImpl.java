package org.example.homeworkmybatis.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.homeworkmybatis.model.entity.Course;
import org.example.homeworkmybatis.model.request.CourseRequest;
import org.example.homeworkmybatis.repository.CourseRepository;
import org.example.homeworkmybatis.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository ;

    @Override
    public List<Course> getAllCourse(Integer page, Integer size) {

        Integer offset = (page - 1) * size ;
        return courseRepository.getAllCourse(offset,size);
    }

    @Override
    public Course getInstructorByid(Long courseId) {
        return courseRepository.getCourseById(courseId);
    }

    @Override
    public Course registerCourse(CourseRequest request) {
        return courseRepository.registerCourse(request);
    }

    @Override
    public Course updateCourse(Long courseId, CourseRequest request) {
        return courseRepository.updateCourse(courseId,request);
    }

    @Override
    public Course deleteCourse(Long courseId) {
        return courseRepository.deleteCoure(courseId);
    }

}
