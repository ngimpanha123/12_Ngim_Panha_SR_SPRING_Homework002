package org.example.homeworkmybatis.repository;

import org.apache.ibatis.annotations.*;
import org.example.homeworkmybatis.model.entity.Instructor;
import org.example.homeworkmybatis.model.request.InstructorRequest;

import java.util.List;

@Mapper
public interface InstructorRepository {

    @Results(id="instructorMapper",value = {
            @Result(property = "instructorId",column = "instructor_id"),
            @Result(property="instructorName",column = "instructor_name")
    })
    @Select("""
         SELECT * FROM instructors LIMIT #{size} OFFSET #{offset};
     """)
    List<Instructor> getAllstructor(Integer offset, Integer size);

    @ResultMap("instructorMapper")
    @Select("""
       SELECT * FROM instructors WHERE instructor_id = #{instructorId}
    """)
    Instructor getInstructorById(Long instructorId);

    @ResultMap("instructorMapper")
    @Select("""
      INSERT INTO instructors VALUES (default,#{req.instructorName},#{req.email}) RETURNING * 
    """)
    Instructor registerInstructor(@Param("req") InstructorRequest request);

    @ResultMap("instructorMapper")
    @Select("""
        DELETE FROM instructors WHERE instructor_id = #{instructId} RETURNING *
    """)
    Instructor deleteInstructor(Long instructId);

    @ResultMap("instructorMapper")
    @Select("""
        UPDATE instructors\s
        SET instructor_name = #{req.instructorName},\s
            email = #{req.email}
        WHERE instructor_id = #{instructorId}
        RETURNING *
    """)
    Instructor updateInstructor(@Param("instructorId") Long instructId,@Param("req") InstructorRequest request);
}
