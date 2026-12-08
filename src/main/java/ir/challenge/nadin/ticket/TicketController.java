package ir.challenge.nadin.ticket;


import ir.challenge.nadin.ticket.dto.CreateRequest;
import ir.challenge.nadin.ticket.dto.TicketDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService service;

    @PostMapping
    public ResponseEntity<TicketDto> create(@Valid @RequestBody CreateRequest request) {

        TicketDto ticket = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);

    }

    @GetMapping
    public ResponseEntity<List<TicketDto>> getAllTickets() {
        return ResponseEntity.ok(service.getAllTickets());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketDto> getTicketById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getTicketById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TicketDto> updateTicketStatus(@PathVariable UUID id, @RequestBody TicketStatus status) {

        return ResponseEntity.ok(service.updateTicketStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable UUID id) {
        service.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }
}
