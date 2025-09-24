package com.studentgradetracker.service;

import com.studentgradetracker.dto.CommonResponse;
import com.studentgradetracker.dto.Student;
import com.studentgradetracker.dto.StudentWithMarks;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface StudentService {

     CommonResponse fetchStudentById(Long studentId);

     CommonResponse fetchAllStudents();

     CommonResponse fetchStudentWithMarks(Long studentId);

     CommonResponse fetchAllStudentWithMarks();

     CommonResponse addStudent(Student student);

     CommonResponse addStudentMarks(StudentWithMarks studentMarks);

     CommonResponse updateStudentMarks(StudentWithMarks studentMarks);

     CommonResponse updateStudent(Student student);

}
