package br.edu.ufersa.oportuniza.student.dto;

import java.util.Set;

public record StudentProfileExtrasResponse(
    Set<String> skills,
    Set<String> interests
) {
}
