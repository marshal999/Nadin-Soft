package ir.challenge.nadin.ticket;

import ir.challenge.nadin.common.logexecutiontime.LogExecutionTime;
import ir.challenge.nadin.ticket.dto.CreateRequest;
import ir.challenge.nadin.ticket.dto.TicketDto;
import ir.challenge.nadin.ticket.exception.TicketNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository repository;

    @Override
    @Transactional
    @LogExecutionTime
    public TicketDto create(CreateRequest request) {

        TicketEntity entity = new TicketEntity(request);
        repository.save(entity);
        return new TicketDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    @LogExecutionTime
    public List<TicketDto> getAllTickets() {

        return repository.findAll()
                .stream()
                .map(TicketDto::new)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    @LogExecutionTime
    public TicketDto getTicketById(UUID id) {

        return repository.findById(id)
                .map(TicketDto::new)
                .orElseThrow(() -> new TicketNotFoundException(String.format("Ticket not found with id: %s", id)));
    }

    @Override
    @Transactional
    @LogExecutionTime
    public TicketDto updateTicketStatus(UUID id, TicketStatus status) {

        TicketEntity ticket = repository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(String.format("Ticket not found with id: %s", id)));
        ticket.setStatus(status);
        return new TicketDto(ticket);
    }

    @Override
    @Transactional
    @LogExecutionTime
    public void deleteTicket(UUID id) {

        TicketEntity ticket = repository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(String.format("Ticket not found with id: %s", id)));
        repository.delete(ticket);
    }
}
