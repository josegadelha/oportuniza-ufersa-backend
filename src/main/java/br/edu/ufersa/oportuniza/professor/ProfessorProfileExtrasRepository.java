package br.edu.ufersa.oportuniza.professor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfessorProfileExtrasRepository extends JpaRepository<ProfessorProfileExtras, Long> {
    Optional<ProfessorProfileExtras> findByProfessorId(Long professorId);
}
