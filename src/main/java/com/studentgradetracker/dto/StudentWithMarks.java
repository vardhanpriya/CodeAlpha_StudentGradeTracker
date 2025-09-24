package com.studentgradetracker.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class StudentWithMarks {

    private Long studentId;

    private String studentName;
    private String studentRollNo;
    private Long className;
    private Marks studentMarks;
}
