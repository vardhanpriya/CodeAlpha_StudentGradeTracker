package com.studentgradetracker.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MARKS")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class MarksEntity {

    @Id
    private Long studentId;

    private Long hindiMarks;
    private Long englishMarks;
    private Long mathsMarks;
    private Long scienceMarks;
    private Long socialScienceMarks;
}
