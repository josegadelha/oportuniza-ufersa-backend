package br.edu.ufersa.oportuniza.submission.dto;

import br.edu.ufersa.oportuniza.submission.SubmissionStatus;
import jakarta.validation.constraints.NotNull;

public record SubmissionReview(

        @NotNull(message = "O status não pode ser nulo!")
        SubmissionStatus status,

        String feedback
) {
}
