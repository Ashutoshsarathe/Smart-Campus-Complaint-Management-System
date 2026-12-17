
package com.lnct.smartcampus.repository;

import com.lnct.smartcampus.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    Optional<Student> findByEnrollmentNumber(String enrollmentNumber);

    boolean existsByEmail(String email);

    boolean existsByEnrollmentNumber(String enrollmentNumber);
}
