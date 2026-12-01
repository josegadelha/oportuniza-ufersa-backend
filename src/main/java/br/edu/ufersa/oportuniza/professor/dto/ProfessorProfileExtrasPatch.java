package br.edu.ufersa.oportuniza.professor.dto;

import java.util.Set;

public record ProfessorProfileExtrasPatch(
    Set<String> researchAreas,
    Set<String> researchLines
) {
}
