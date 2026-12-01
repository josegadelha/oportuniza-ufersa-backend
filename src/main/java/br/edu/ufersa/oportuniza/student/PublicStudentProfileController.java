package br.edu.ufersa.oportuniza.student;

import br.edu.ufersa.oportuniza.student.dto.StudentProfileExtrasResponse;
import br.edu.ufersa.oportuniza.student.dto.StudentResponse;
import br.edu.ufersa.oportuniza.shared.exception.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

record PublicStudentProfile(
    StudentResponse profile,
    StudentProfileExtrasResponse extras
) {}

@RestController
@PreAuthorize("hasRole('STUDENT') or hasRole('PROFESSOR')")
@RequestMapping("/api/v1/profiles/students")
public class PublicStudentProfileController {

    private final StudentRepository studentRepository;
    private final StudentApplicationService studentService;
    private final StudentProfileExtrasService studentExtrasService;

    public PublicStudentProfileController(
            StudentRepository studentRepository,
            StudentApplicationService studentService,
            StudentProfileExtrasService studentExtrasService
    ) {
        this.studentRepository = studentRepository;
        this.studentService = studentService;
        this.studentExtrasService = studentExtrasService;
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<PublicStudentProfile> getStudentProfile(@PathVariable Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Estudante não encontrado."));

        StudentResponse profile = studentService.findById(studentId);
        StudentProfileExtrasResponse extras = studentExtrasService.getExtras(studentId);
        
        return ResponseEntity.ok(new PublicStudentProfile(profile, extras));
    }
}
