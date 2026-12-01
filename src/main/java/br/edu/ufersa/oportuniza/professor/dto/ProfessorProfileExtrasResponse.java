package br.edu.ufersa.oportuniza.professor.dto;

import java.util.Set;

public record ProfessorProfileExtrasResponse(
    Set<String> researchAreas,
    Set<String> researchLines
) {
}
