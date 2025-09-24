package com.studentgradetracker.repository;

import com.studentgradetracker.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<StudentEntity,Long> {


}
