package br.edu.ufersa.oportuniza.student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentProfileExtrasRepository extends JpaRepository<StudentProfileExtras, Long> {
    Optional<StudentProfileExtras> findByStudentId(Long studentId);
}
