package org.example.homeworkmybatis.service;

import jakarta.validation.constraints.PositiveOrZero;
import org.example.homeworkmybatis.model.entity.Instructor;
import org.example.homeworkmybatis.model.request.InstructorRequest;

import java.util.List;

public interface InstructorService {
    List<Instructor> getAllinstructor(@PositiveOrZero Integer page, @PositiveOrZero Integer size);

    Instructor getInstructorByid(Long instructorId);

    Instructor registerInstructor(InstructorRequest request);

    Instructor deleteInstructor(Long instructId);

    Instructor updateInstructor(Long instructId, InstructorRequest request);
}
