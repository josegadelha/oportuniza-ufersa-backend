package br.edu.ufersa.oportuniza.professor.dto;

import br.edu.ufersa.oportuniza.professor.Department;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProfessorUpdate(

        @NotBlank(message = "O email é obrigatório!")
        @Email(message = "O email é inválido!")
        String email,

        @NotBlank(message = "A senha é obrigatória!")
        String password,

        String lattesUrl,

        String githubUrl,

        String linkedinUrl,

        String description,

        @NotNull(message = "O departamento é obrigatório!")
        Department department
) {
}
