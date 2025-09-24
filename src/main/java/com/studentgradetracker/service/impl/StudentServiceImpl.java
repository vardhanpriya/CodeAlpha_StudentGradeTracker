package com.studentgradetracker.service.impl;

import com.studentgradetracker.dto.*;
import com.studentgradetracker.entity.MarksEntity;
import com.studentgradetracker.entity.StudentEntity;
import com.studentgradetracker.repository.MarksRepo;
import com.studentgradetracker.repository.StudentRepo;
import com.studentgradetracker.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepo studentRepo;

    @Autowired
    MarksRepo marksRepo;


    @Override
    public CommonResponse fetchStudentById(Long studentId) {
      Optional<StudentEntity> enntity =  studentRepo.findById(studentId);
      if(enntity.isPresent()){
          StudentResponse response =  new StudentResponse();
          List<Student> data = new ArrayList<>();
          Student student = getStudent(enntity);
          data.add(student);
          response.setData(data);
          response.setMessage("Record fetched successfully;");
          response.setStatus("Success");
          response.setResponseCd("00");
          return response;
      }else {
          CommonResponse response = new CommonResponse();
          response.setResponseCd("01");
          response.setMessage("record not found with studentId : " + studentId);
          response.setStatus("ERROR");
          return response;
      }
    }

    private static Student getStudent(Optional<StudentEntity> enntity) {
        StudentEntity st = enntity.get();
        Student student = new Student();
        student.setStudentId(st.getStudentId());
        student.setStudentName(st.getStudentName());
        student.setStudentRollNo(st.getStudentRollNo());
        student.setAddress(st.getAddress());
        student.setEmailId(st.getEmailId());
        student.setMobileNumber(st.getMobileNumber());
        student.setClassName(st.getClassName());

        return student;
    }

    @Override
    public CommonResponse fetchAllStudents() {
        try {
            List<StudentEntity> entityList = studentRepo.findAll();
            StudentResponse response = new StudentResponse();
            List<Student> studentList = new ArrayList<>();
            entityList.forEach(st -> {
                Student student = new Student();
                student.setStudentId(st.getStudentId());
                student.setStudentName(st.getStudentName());
                student.setStudentRollNo(st.getStudentRollNo());
                student.setAddress(st.getAddress());
                student.setEmailId(st.getEmailId());
                student.setMobileNumber(st.getMobileNumber());
                student.setClassName(st.getClassName());
                studentList.add(student);
            });
            response.setData(studentList);
            response.setStatus("SUCCESS");
            response.setMessage("Record Fetched Successfully");
            response.setResponseCd("00");
            return response;
        }catch (Exception ex){
            CommonResponse response = new CommonResponse();
            response.setResponseCd("01");
            response.setMessage("Exception found in fetching Records" + ex.getMessage());
            response.setStatus("ERROR");
            return response;
        }
    }

    @Override
    public CommonResponse fetchStudentWithMarks(Long studentId) {
        try {
            Optional<StudentEntity> stEntity = studentRepo.findById(studentId);
            Optional<MarksEntity> mrkEntity = marksRepo.findById(studentId);
            StudentWithMarksResponse response = new StudentWithMarksResponse();
            if(stEntity.isPresent() && mrkEntity.isPresent()){
                List<StudentWithMarks> data = new ArrayList<>();
                StudentWithMarks studentWithMarks = new StudentWithMarks();
                Marks marks = new Marks();
                marks.setEnglishMarks(mrkEntity.get().getEnglishMarks());
                marks.setHindiMarks(mrkEntity.get().getHindiMarks());
                marks.setMathsMarks(mrkEntity.get().getMathsMarks());
                marks.setScienceMarks(mrkEntity.get().getScienceMarks());
                marks.setSocialScienceMarks(mrkEntity.get().getSocialScienceMarks());
                studentWithMarks.setStudentMarks(marks);
                studentWithMarks.setStudentName(stEntity.get().getStudentName());
                studentWithMarks.setStudentRollNo(stEntity.get().getStudentRollNo());
                studentWithMarks.setStudentId(stEntity.get().getStudentId());
                studentWithMarks.setClassName(stEntity.get().getClassName());
                data.add(studentWithMarks);

                response.setData(data);

            }
            return response;

        }catch (Exception ex){
            CommonResponse response = new CommonResponse();
            response.setResponseCd("01");
            response.setMessage("Exception found in fetching Records with StudentID : " +studentId +" Message : " + ex.getMessage());
            response.setStatus("ERROR");
            return response;
        }
    }

    @Override
    public CommonResponse fetchAllStudentWithMarks() {
        StudentWithMarksResponse finalResponse = new StudentWithMarksResponse();
        try {
            List<StudentEntity> studentEntityList = studentRepo.findAll();
            if (!studentEntityList.isEmpty()) {

                List<StudentWithMarks> data = new ArrayList<>();
                studentEntityList.forEach(s ->{
                    StudentWithMarks stWithMrks = new StudentWithMarks();
                    stWithMrks.setStudentId(s.getStudentId());
                    stWithMrks.setStudentName(s.getStudentName());
                    stWithMrks.setStudentRollNo(s.getStudentRollNo());
                    stWithMrks.setClassName(s.getClassName());
                    Optional<MarksEntity> mrkEntity = marksRepo.findById(s.getStudentId());
                    if(mrkEntity.isPresent()){
                        Marks marks = new Marks();
                        marks.setEnglishMarks(mrkEntity.get().getEnglishMarks());
                        marks.setHindiMarks(mrkEntity.get().getHindiMarks());
                        marks.setMathsMarks(mrkEntity.get().getMathsMarks());
                        marks.setScienceMarks(mrkEntity.get().getScienceMarks());
                        marks.setSocialScienceMarks(mrkEntity.get().getSocialScienceMarks());
                        stWithMrks.setStudentMarks(marks);
                    }
                    data.add(stWithMrks);

                });

                finalResponse.setData(data);
                finalResponse.setMessage("Record fetched Successfully..");
                finalResponse.setStatus("SUCCESS");
                finalResponse.setResponseCd("00");

            }else {
                finalResponse.setMessage("No Record Present..");
                finalResponse.setStatus("SUCCESS");
                finalResponse.setResponseCd("00");
            }
        }catch (Exception ex){
            CommonResponse response = new CommonResponse();
            response.setResponseCd("01");
            response.setMessage("Exception found in fetching Records " + ex.getMessage());
            response.setStatus("ERROR");
            return response;
        }
        return finalResponse;
    }

    @Override
    public CommonResponse addStudent(Student student) {
        try {
            StudentEntity stEntity = new StudentEntity();
            stEntity.setStudentId(student.getStudentId());
            stEntity.setStudentName(student.getStudentName());
            stEntity.setStudentRollNo(student.getStudentRollNo());
            stEntity.setEmailId(student.getEmailId());
            stEntity.setClassName(student.getClassName());
            stEntity.setMobileNumber(student.getMobileNumber());
            stEntity.setAddress(student.getAddress());
            var record =   studentRepo.save(stEntity);
            return CommonResponse.buildCommonResponse("SUCCESS","Record Saved SuccessFully with id :  " + record.getStudentId(),"00");
        }catch (Exception ex){
            System.out.println(ex.getStackTrace().toString());
            System.out.println(ex.getMessage());
            return CommonResponse.buildCommonResponse("ERROR","Exception found in saving student Record","01");
        }


    }

    @Override
    public CommonResponse addStudentMarks(StudentWithMarks studentMarks) {
        try {
            MarksEntity entity = getMarksEntity(studentMarks);
            marksRepo.save(entity);
            return CommonResponse.buildCommonResponse("SUCCESS","Record Saved SuccessFully","00");
        }catch (Exception ex){
            System.out.println(ex.getStackTrace().toString());
            System.out.println(ex.getMessage());
            return CommonResponse.buildCommonResponse("ERROR","Exception found in saving Marks Record for StudentId : "+ studentMarks.getStudentId()  ,"01");
        }
    }

    @Override
    public CommonResponse updateStudentMarks(StudentWithMarks studentMarks) {
        try{
            Optional<MarksEntity> obj = marksRepo.findById(studentMarks.getStudentId());
            if(obj.isPresent()){
                MarksEntity entity = obj.get();
                entity.setStudentId(studentMarks.getStudentId());
                entity.setHindiMarks(studentMarks.getStudentMarks().getHindiMarks());
                entity.setEnglishMarks(studentMarks.getStudentMarks().getEnglishMarks());
                entity.setMathsMarks(studentMarks.getStudentMarks().getMathsMarks());
                entity.setScienceMarks(studentMarks.getStudentMarks().getScienceMarks());
                entity.setSocialScienceMarks(studentMarks.getStudentMarks().getSocialScienceMarks());
                marksRepo.saveAndFlush(entity);

            }
        }catch (Exception ex){
            return CommonResponse.buildCommonResponse("ERROR","Record Not Updated SuccessFully","01");
        }
        return CommonResponse.buildCommonResponse("SUCCESS","Record Updated SuccessFully","00");
    }

    @Override
    public CommonResponse updateStudent(Student student) {
        try{
            Optional<StudentEntity> obj = studentRepo.findById(student.getStudentId());
            if(obj.isPresent()){
                StudentEntity entity1 = obj.get();
                entity1.setStudentId(student.getStudentId());
                entity1.setStudentName(student.getStudentName());
                entity1.setStudentRollNo(student.getStudentRollNo());
                entity1.setAddress(student.getAddress());
                entity1.setEmailId(student.getEmailId());
                entity1.setClassName(student.getClassName());
                entity1.setMobileNumber(student.getMobileNumber());
                studentRepo.saveAndFlush(entity1);
            }
        }catch (Exception ex){
            return CommonResponse.buildCommonResponse("ERROR","Record Not Updated SuccessFully","01");
        }
        return CommonResponse.buildCommonResponse("SUCCESS","Record Updated SuccessFully","00");
    }

    private  MarksEntity getMarksEntity(StudentWithMarks studentMarks) {
        MarksEntity entity = new MarksEntity();
        entity.setStudentId(studentMarks.getStudentId());
        entity.setHindiMarks(studentMarks.getStudentMarks().getHindiMarks());
        entity.setEnglishMarks(studentMarks.getStudentMarks().getEnglishMarks());
        entity.setMathsMarks(studentMarks.getStudentMarks().getMathsMarks());
        entity.setScienceMarks(studentMarks.getStudentMarks().getScienceMarks());
        entity.setSocialScienceMarks(studentMarks.getStudentMarks().getSocialScienceMarks());
        return entity;
    }

}
