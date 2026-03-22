package org.example.homeworkmybatis.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Instructor {

    private Long instructorId ;
    private String instructorName ;
    private String email ;
}
