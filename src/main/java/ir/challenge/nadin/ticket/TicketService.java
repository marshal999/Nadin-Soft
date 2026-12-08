package ir.challenge.nadin.ticket;

import ir.challenge.nadin.ticket.dto.CreateRequest;
import ir.challenge.nadin.ticket.dto.TicketDto;

import java.util.List;
import java.util.UUID;

public interface TicketService {

    TicketDto create(CreateRequest request);
    List<TicketDto> getAllTickets();
    TicketDto getTicketById(UUID id);
    TicketDto updateTicketStatus(UUID id, TicketStatus status);
    void deleteTicket(UUID id);
}
