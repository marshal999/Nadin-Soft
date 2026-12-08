package ir.challenge.nadin.ticket;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TicketControllerIntegrationTest {

    private static final String BASE_URL = "/api/tickets";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void cleanDatabase() {
        jdbcTemplate.update("DELETE FROM TICKET");
    }

    // CREATE

    @Test
    void shouldCreateTicket() throws Exception {

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Test ticket",
                                    "description": "Test description"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.title").value("Test ticket"))
                .andExpect(jsonPath("$.description").value("Test description"))
                .andExpect(jsonPath("$.status").value("OPEN"));
    }

    @Test
    void shouldRejectTicketWithBlankTitle() throws Exception {

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "",
                                    "description": "Test description"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldRejectTicketWithBlankDescription() throws Exception {

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Test ticket",
                                    "description": "   "
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    // GET ALL

    @Test
    void shouldReturnEmptyListWhenNoTicketsExist() throws Exception {

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void shouldReturnAllTickets() throws Exception {

        createTicket("Ticket 1", "Description 1");
        createTicket("Ticket 2", "Description 2");

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    // GET BY ID

    @Test
    void shouldReturnTicketById() throws Exception {

        String title = "Test ticket";
        createTicket(title, "Test description");

        UUID id = findTicketIdByTitle(title);

        mockMvc.perform(get(BASE_URL + "/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.title").value(title))
                .andExpect(jsonPath("$.description").value("Test description"))
                .andExpect(jsonPath("$.status").value("OPEN"));
    }

    // UPDATE STATUS

    @Test
    void shouldUpdateTicketStatus() throws Exception {

        String title = "Test ticket";
        createTicket(title, "Test description");

        UUID id = findTicketIdByTitle(title);

        mockMvc.perform(patch(BASE_URL + "/{id}/status", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("\"IN_PROGRESS\""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));
    }

    @Test
    void shouldRejectInvalidTicketStatus() throws Exception {

        UUID id = UUID.randomUUID();

        mockMvc.perform(patch(BASE_URL + "/{id}/status", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("\"INVALID_STATUS\""))
                .andExpect(status().isBadRequest());
    }

    // DELETE

    @Test
    void shouldDeleteTicket() throws Exception {

        String title = "Test ticket";
        createTicket(title, "Test description");

        UUID id = findTicketIdByTitle(title);

        mockMvc.perform(delete(BASE_URL + "/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    // HELPERS

    private void createTicket(String title, String description) throws Exception {

        mockMvc.perform(post(BASE_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "title": "%s",
                            "description": "%s"
                        }
                        """.formatted(title, description)));
    }

    private UUID findTicketIdByTitle(String title) {

        return jdbcTemplate.queryForObject(
                "SELECT ID_ FROM TICKET WHERE TITLE_ = ?",
                UUID.class,
                title
        );
    }
}

