package com.studentgradetracker.controller;


import com.studentgradetracker.dto.CommonResponse;
import com.studentgradetracker.dto.Student;
import com.studentgradetracker.dto.StudentWithMarks;
import com.studentgradetracker.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService service;


    @PostMapping(path = "/add-student-details")
    public ResponseEntity<CommonResponse> addStudent(@RequestBody Student student){
      CommonResponse response =  service.addStudent(student);
      return ResponseEntity.ok(response);
    }

    @PostMapping(path = "/add-student-marks")
    public ResponseEntity<CommonResponse> addMarks(@RequestBody StudentWithMarks studentMarks){
        CommonResponse response =   service.addStudentMarks(studentMarks);
        return ResponseEntity.ok(response);
    }
    @PutMapping(path = "/update-student-details")
    public ResponseEntity<CommonResponse> updateStudent(@RequestBody Student student){
        CommonResponse response =  service.updateStudent(student);
        return ResponseEntity.ok(response);
    }

    @PutMapping(path = "/update-student-marks")
    public ResponseEntity<CommonResponse> updateMarks(@RequestBody StudentWithMarks studentMarks){
        CommonResponse response =   service.updateStudentMarks(studentMarks);
        return ResponseEntity.ok(response);
    }

    @GetMapping(path = "/fetch-studentById/{studentId}")
    public ResponseEntity<CommonResponse> fetchStudentById(@PathVariable("studentId") Long studentId){

        CommonResponse response = service.fetchStudentById(studentId);
        return ResponseEntity.ok(response);
    }

    @GetMapping(path = "/fetch-all-student-detail")
   public ResponseEntity<CommonResponse> fetchAllStudents(){
        CommonResponse response = service.fetchAllStudents();
       return ResponseEntity.ok(response);
    }

    @GetMapping(path = "/fetch-student-detail-with-marks/{studentId}")
    public ResponseEntity<CommonResponse> fetchStudentWithMarks(@PathVariable("studentId") Long studentId){
        CommonResponse response =  service.fetchStudentWithMarks(studentId);
        return ResponseEntity.ok(response);

    }

    @GetMapping(path = "/fetch-all-student-detail-with-marks")
    public ResponseEntity<CommonResponse> fetchAllStudentWithMarks(){
        CommonResponse response =service.fetchAllStudentWithMarks();
        return ResponseEntity.ok(response);

    }
}
