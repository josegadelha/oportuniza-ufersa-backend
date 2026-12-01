package br.edu.ufersa.oportuniza.user.dto;

import br.edu.ufersa.oportuniza.auth.UserRole;
import br.edu.ufersa.oportuniza.professor.dto.ProfessorProfileExtrasResponse;
import br.edu.ufersa.oportuniza.professor.dto.ProfessorResponse;
import br.edu.ufersa.oportuniza.student.dto.StudentProfileExtrasResponse;
import br.edu.ufersa.oportuniza.student.dto.StudentResponse;

public sealed interface UserProfileDetailsResponse {

    record Student(
            UserRole role,
            StudentResponse profile,
            StudentProfileExtrasResponse extras
    ) implements UserProfileDetailsResponse {
    }

    record Professor(
            UserRole role,
            ProfessorResponse profile,
            ProfessorProfileExtrasResponse extras
    ) implements UserProfileDetailsResponse {
    }
}
