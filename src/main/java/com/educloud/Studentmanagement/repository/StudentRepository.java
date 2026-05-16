package com.educloud.Studentmanagement.repository;

import com.educloud.Studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}