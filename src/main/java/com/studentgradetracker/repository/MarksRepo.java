package com.studentgradetracker.repository;

import com.studentgradetracker.entity.MarksEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarksRepo extends JpaRepository<MarksEntity,Long> {
}
