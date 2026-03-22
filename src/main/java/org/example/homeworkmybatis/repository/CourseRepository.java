package org.example.homeworkmybatis.repository;

import org.apache.ibatis.annotations.*;
import org.example.homeworkmybatis.model.entity.Course;
import org.example.homeworkmybatis.model.request.CourseRequest;

import java.util.List;

@Mapper
public interface CourseRepository {
    @Results(id="CourseMapping", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "instructor", column = "instructor_id",
                    one = @One(select = "org.example.homeworkmybatis.repository.InstructorRepository.getInstructorById"))
    })
    @Select("""
    
            SELECT * FROM student_course sc
           INNER JOIN students s ON s.student_id = sc.student_id
           INNER JOIN courses c ON sc.course_id = c.course_id
           WHERE sc.student_id = #{studentId}
        """)
    List<Course> getCourseByIdStudent(Long studentId);

    @Insert("""
         INSERT INTO student_course(student_id, course_id)
         VALUES (#{studentId}, #{courseId})
     """)
    void insertStudentCourse(Long studentId, Long courseId);

    @Delete("""
         DELETE FROM student_course
         WHERE student_id = #{studentId}
     """)
    void deleteStudentCourses(@Param("studentId") Long studentId);

    @ResultMap("CourseMapping")
    @Select("""
        SELECT * FROM courses 
        LIMIT #{size} OFFSET #{offset}
    """)
    List<Course> getAllCourse(Integer offset, Integer size);

    @ResultMap("CourseMapping")
    @Select("""
        SELECT * FROM courses WHERE course_id = #{courseId}
    """)
    Course getCourseById(Long courseId);

    @ResultMap("CourseMapping")
    @Select("""
        INSERT INTO courses (course_name, description, instructor_id)
        VALUES (#{req.courseName}, #{req.description}, #{req.instructorId})
        RETURNING *
    """)
    Course registerCourse(@Param("req") CourseRequest request);

    @ResultMap("CourseMapping")
    @Select("""
        UPDATE courses
        SET course_name = #{req.courseName},
            description = #{req.description},
            instructor_id = #{req.instructorId}
        WHERE course_id = #{courseId}
        RETURNING *
    """)
    Course updateCourse(@Param("courseId") Long courseId, @Param("req") CourseRequest request);

    @ResultMap("CourseMapping")
    @Select("""
        DELETE FROM courses WHERE course_id = #{courseId} RETURNING *
    """)
    Course deleteCoure(Long courseId);
}
