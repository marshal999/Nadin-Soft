package ir.challenge.nadin.ticket.dto;

import ir.challenge.nadin.ticket.TicketEntity;
import ir.challenge.nadin.ticket.TicketStatus;
import jakarta.validation.Valid;

import java.util.UUID;

public record TicketDto(
        UUID id,
        String title,
        String description,
        TicketStatus status
) {
    public TicketDto(@Valid TicketEntity entity){
        this(entity.getId(), entity.getTitle(), entity.getDescription(), entity.getStatus());
    }
}
