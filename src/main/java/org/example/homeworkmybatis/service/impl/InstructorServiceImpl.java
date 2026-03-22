package org.example.homeworkmybatis.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.homeworkmybatis.model.entity.Instructor;
import org.example.homeworkmybatis.model.request.InstructorRequest;
import org.example.homeworkmybatis.repository.InstructorRepository;
import org.example.homeworkmybatis.service.InstructorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepository instructorRepository;

    @Override
    public List<Instructor> getAllinstructor(Integer page, Integer size) {

        Integer offset = (page - 1) * size ;

        return instructorRepository.getAllstructor(offset,size);
    }

    @Override
    public Instructor getInstructorByid(Long instructorId) {
        return instructorRepository.getInstructorById(instructorId);
    }

    @Override
    public Instructor registerInstructor(InstructorRequest request) {
        return instructorRepository.registerInstructor(request);
    }

    @Override
    public Instructor deleteInstructor(Long instructId) {
        return instructorRepository.deleteInstructor(instructId);
    }

    @Override
    public Instructor updateInstructor(Long instructId, InstructorRequest request) {
        return instructorRepository.updateInstructor(instructId,request);
    }
}
