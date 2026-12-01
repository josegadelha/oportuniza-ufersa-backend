package br.edu.ufersa.oportuniza.professor;

import br.edu.ufersa.oportuniza.professor.dto.ProfessorProfileExtrasResponse;
import br.edu.ufersa.oportuniza.professor.dto.ProfessorResponse;
import br.edu.ufersa.oportuniza.shared.exception.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

record PublicProfessorProfile(
    ProfessorResponse profile,
    ProfessorProfileExtrasResponse extras
) {}

@RestController
@PreAuthorize("hasRole('STUDENT') or hasRole('PROFESSOR')")
@RequestMapping("/api/v1/profiles/professors")
public class PublicProfessorProfileController {

    private final ProfessorRepository professorRepository;
    private final ProfessorApplicationService professorService;
    private final ProfessorProfileExtrasService professorExtrasService;

    public PublicProfessorProfileController(
            ProfessorRepository professorRepository,
            ProfessorApplicationService professorService,
            ProfessorProfileExtrasService professorExtrasService
    ) {
        this.professorRepository = professorRepository;
        this.professorService = professorService;
        this.professorExtrasService = professorExtrasService;
    }

    @GetMapping("/{professorId}")
    public ResponseEntity<PublicProfessorProfile> getProfessorProfile(@PathVariable Long professorId) {
        Professor professor = professorRepository.findById(professorId)
                .orElseThrow(() -> new ResourceNotFoundException("Professor não encontrado."));

        ProfessorResponse profile = professorService.findById(professorId);
        ProfessorProfileExtrasResponse extras = professorExtrasService.getExtras(professorId);
        
        return ResponseEntity.ok(new PublicProfessorProfile(profile, extras));
    }
}
