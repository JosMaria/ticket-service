package org.lievasoft.resource;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.lievasoft.dto.TicketCreateDto;
import org.lievasoft.service.TicketService;

import java.net.URI;

@Path("/api/v1/tickets")
public class TicketResource {

    private final TicketService ticketService;

    public TicketResource(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createTicket(TicketCreateDto ticketCreateDto) {
        var response = ticketService.createTicket(ticketCreateDto);
        return Response.created(URI.create("/api/v1/tickets"))
                .entity(response)
                .build();
    }
}
