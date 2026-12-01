package br.edu.ufersa.oportuniza.professor;

import br.edu.ufersa.oportuniza.professor.dto.ProfessorProfileExtrasResponse;
import br.edu.ufersa.oportuniza.professor.dto.ProfessorProfileExtrasPatch;
import br.edu.ufersa.oportuniza.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
public class ProfessorProfileExtrasService {

    private final ProfessorProfileExtrasRepository repository;

    public ProfessorProfileExtrasService(ProfessorProfileExtrasRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public ProfessorProfileExtrasResponse getExtras(Long professorId) {
        ProfessorProfileExtras extras = repository.findByProfessorId(professorId)
                .orElseThrow(() -> new ResourceNotFoundException("Perfil do professor não encontrado."));
        return new ProfessorProfileExtrasResponse(extras.getResearchAreas(), extras.getResearchLines());
    }

    @Transactional
    public ProfessorProfileExtrasResponse updateExtras(Long professorId, ProfessorProfileExtrasPatch patch) {
        ProfessorProfileExtras extras = repository.findByProfessorId(professorId)
                .orElseGet(() -> {
                    ProfessorProfileExtras newExtras = new ProfessorProfileExtras(professorId);
                    return repository.save(newExtras);
                });

        if (patch.researchAreas() != null) {
            extras.setResearchAreas(new HashSet<>(patch.researchAreas()));
        }
        if (patch.researchLines() != null) {
            extras.setResearchLines(new HashSet<>(patch.researchLines()));
        }

        ProfessorProfileExtras saved = repository.save(extras);
        return new ProfessorProfileExtrasResponse(saved.getResearchAreas(), saved.getResearchLines());
    }

    @Transactional
    public void ensureExtrasExist(Long professorId) {
        if (!repository.existsById(professorId) && repository.findByProfessorId(professorId).isEmpty()) {
            ProfessorProfileExtras extras = new ProfessorProfileExtras(professorId);
            repository.save(extras);
        }
    }
}
