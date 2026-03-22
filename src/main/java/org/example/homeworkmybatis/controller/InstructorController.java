package org.example.homeworkmybatis.controller;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;
import org.example.homeworkmybatis.model.entity.Instructor;
import org.example.homeworkmybatis.model.request.InstructorRequest;
import org.example.homeworkmybatis.model.response.ApiResponse;
import org.example.homeworkmybatis.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/instructors")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService ;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor(@PositiveOrZero @RequestParam(defaultValue = "1") Integer page, @PositiveOrZero @RequestParam(defaultValue = "10") Integer size){

        List<Instructor> instructors = instructorService.getAllinstructor(page,size);

        ApiResponse<List<Instructor>> response = ApiResponse.<List<Instructor>>builder().success(true).status(HttpStatus.OK).message("Instructor fetch Successfully").payload(instructors).timestamp(Instant.now()).build();

        return ResponseEntity.status(HttpStatus.OK).body(response) ;
    }

    @GetMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(
            @PathVariable("instructor-id") Long instructorId) {

        Instructor instructor = instructorService.getInstructorByid(instructorId);

        if(instructor == null) {
            ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("Instructor NOT FOUND Successfully")
                    .payload(instructor)
                    .timestamp(Instant.now())
                    .build();

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);

        }

        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Instructor fetch Successfully")
                .payload(instructor)
                .timestamp(Instant.now())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> registerInstructor(@RequestBody InstructorRequest request){
         Instructor instructor = instructorService.registerInstructor(request);

        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(true).status(HttpStatus.OK).message("Instructor fetch Successfully").payload(instructor).timestamp(Instant.now()).build();

        return ResponseEntity.status(HttpStatus.OK).body(response) ;
    }

    @DeleteMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructor(@PathVariable("instructor-id") Long instructId){
        Instructor instructor = instructorService.getInstructorByid(instructId) ;

        if (instructor == null){
            ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(false).status(HttpStatus.NOT_FOUND).message("Instructor Not found").payload(instructor).timestamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.OK).body(response) ;
        }

        instructor = instructorService.deleteInstructor(instructId);

        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(true).status(HttpStatus.OK).message("Instructor Delete Successfully").payload(instructor).timestamp(Instant.now()).build();

        return ResponseEntity.status(HttpStatus.OK).body(response) ;
    }

    @PutMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructor(@PathVariable("instructor-id") Long instructId, @RequestBody InstructorRequest request){
        Instructor instructor = instructorService.getInstructorByid(instructId) ;

        if (instructor == null){
            ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(false).status(HttpStatus.NOT_FOUND).message("Instructor Not found").payload(instructor).timestamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.OK).body(response) ;
        }

        instructor = instructorService.updateInstructor(instructId,request);

        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(true).status(HttpStatus.OK).message("Instructor Delete Successfully").payload(instructor).timestamp(Instant.now()).build();

        return ResponseEntity.status(HttpStatus.OK).body(response) ;
    }
}
