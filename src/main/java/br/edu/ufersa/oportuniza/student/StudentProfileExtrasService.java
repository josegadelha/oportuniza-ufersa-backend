package br.edu.ufersa.oportuniza.student;

import br.edu.ufersa.oportuniza.student.dto.StudentProfileExtrasResponse;
import br.edu.ufersa.oportuniza.student.dto.StudentProfileExtrasPatch;
import br.edu.ufersa.oportuniza.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
public class StudentProfileExtrasService {

    private final StudentProfileExtrasRepository repository;

    public StudentProfileExtrasService(StudentProfileExtrasRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public StudentProfileExtrasResponse getExtras(Long studentId) {
        StudentProfileExtras extras = repository.findByStudentId(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Perfil do estudante não encontrado."));
        return new StudentProfileExtrasResponse(extras.getSkills(), extras.getInterests());
    }

    @Transactional
    public StudentProfileExtrasResponse updateExtras(Long studentId, StudentProfileExtrasPatch patch) {
        StudentProfileExtras extras = repository.findByStudentId(studentId)
                .orElseGet(() -> {
                    StudentProfileExtras newExtras = new StudentProfileExtras(studentId);
                    return repository.save(newExtras);
                });

        if (patch.skills() != null) {
            extras.setSkills(new HashSet<>(patch.skills()));
        }
        if (patch.interests() != null) {
            extras.setInterests(new HashSet<>(patch.interests()));
        }

        StudentProfileExtras saved = repository.save(extras);
        return new StudentProfileExtrasResponse(saved.getSkills(), saved.getInterests());
    }

    @Transactional
    public void ensureExtrasExist(Long studentId) {
        if (!repository.existsById(studentId) && repository.findByStudentId(studentId).isEmpty()) {
            StudentProfileExtras extras = new StudentProfileExtras(studentId);
            repository.save(extras);
        }
    }
}
