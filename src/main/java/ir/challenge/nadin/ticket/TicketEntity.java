package ir.challenge.nadin.ticket;

import ir.challenge.nadin.ticket.dto.CreateRequest;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.UUID;

@Setter
@Getter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TICKET")
public class TicketEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ID_", nullable = false, updatable = false)
    private UUID id;

    @NotBlank(message = "Title must not be blank.")
    @Size(max = 255, message = "Title must not exceed 255 characters.")
    @Column(name = "TITLE_", nullable = false)
    private String title;

    @Lob
    @NotBlank(message = "Description must not be blank.")
    @Column(name = "DESCRIPTION_", nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS_", nullable = false)
    private TicketStatus status = TicketStatus.OPEN;

    public TicketEntity(CreateRequest dto){
        title = dto.title();
        description = dto.description();
    }

}
