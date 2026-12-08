package ir.challenge.nadin.ticket.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateRequest(
        @NotBlank(message = "Ticket title could not be empty.")
        String title,
        @NotBlank(message = "Ticket description could not be empty.")
        String description
) {
}
