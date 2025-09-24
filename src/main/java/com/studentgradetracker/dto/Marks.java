package com.studentgradetracker.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Marks {

    private Long studentId;

    private Long hindiMarks;
    private Long englishMarks;
    private Long mathsMarks;
    private Long scienceMarks;
    private Long socialScienceMarks;
}
