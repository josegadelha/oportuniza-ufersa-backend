package br.edu.ufersa.oportuniza.user;

import br.edu.ufersa.oportuniza.auth.UserRole;
import br.edu.ufersa.oportuniza.professor.Professor;
import br.edu.ufersa.oportuniza.professor.ProfessorMapper;
import br.edu.ufersa.oportuniza.professor.ProfessorProfileExtrasRepository;
import br.edu.ufersa.oportuniza.professor.dto.ProfessorProfileExtrasResponse;
import br.edu.ufersa.oportuniza.student.Student;
import br.edu.ufersa.oportuniza.student.StudentMapper;
import br.edu.ufersa.oportuniza.student.StudentProfileExtrasRepository;
import br.edu.ufersa.oportuniza.student.dto.StudentProfileExtrasResponse;
import br.edu.ufersa.oportuniza.user.dto.UserProfileDetailsResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
public class UserProfileApplicationService {

    private final UserRepository users;
    private final StudentMapper studentMapper;
    private final ProfessorMapper professorMapper;
    private final StudentProfileExtrasRepository studentExtras;
    private final ProfessorProfileExtrasRepository professorExtras;

    public UserProfileApplicationService(
            UserRepository users,
            StudentMapper studentMapper,
            ProfessorMapper professorMapper,
            StudentProfileExtrasRepository studentExtras,
            ProfessorProfileExtrasRepository professorExtras
    ) {
        this.users = users;
        this.studentMapper = studentMapper;
        this.professorMapper = professorMapper;
        this.studentExtras = studentExtras;
        this.professorExtras = professorExtras;
    }

    @Transactional(readOnly = true)
    public List<UserProfileDetailsResponse> list() {
        return users.findAll()
                .stream()
                .map(this::toProfileDetails)
                .toList();
    }

    private UserProfileDetailsResponse toProfileDetails(User user) {
        if (user instanceof Student student) {
            StudentProfileExtrasResponse extras = studentExtras.findByStudentId(student.getId())
                    .map(value -> new StudentProfileExtrasResponse(
                            value.getSkills(),
                            value.getInterests()
                    ))
                    .orElseGet(() -> new StudentProfileExtrasResponse(Set.of(), Set.of()));

            return new UserProfileDetailsResponse.Student(
                    UserRole.STUDENT,
                    studentMapper.toResponse(student),
                    extras
            );
        }

        if (user instanceof Professor professor) {
            ProfessorProfileExtrasResponse extras = professorExtras.findByProfessorId(professor.getId())
                    .map(value -> new ProfessorProfileExtrasResponse(
                            value.getResearchAreas(),
                            value.getResearchLines()
                    ))
                    .orElseGet(() -> new ProfessorProfileExtrasResponse(Set.of(), Set.of()));

            return new UserProfileDetailsResponse.Professor(
                    UserRole.PROFESSOR,
                    professorMapper.toResponse(professor),
                    extras
            );
        }

        throw new IllegalStateException("Tipo de usuário não suportado: " + user.getClass().getName());
    }
}
