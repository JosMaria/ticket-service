package org.lievasoft.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.lievasoft.dto.TicketCreateDto;
import org.lievasoft.dto.TicketCreateResponse;
import org.lievasoft.entity.Order;
import org.lievasoft.entity.Ticket;
import org.lievasoft.repository.TicketRepository;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public TicketCreateResponse createTicket(TicketCreateDto ticketCreateDto) {
        List<Order> ordersToPersist = new ArrayList<>();
        ticketCreateDto.orders().forEach(orderCreateDto -> {
            var orderToPersist = new Order(orderCreateDto);
            ordersToPersist.add(orderToPersist);
        });

        var ticketToPersist = new Ticket(ticketCreateDto.waiterId());
        ticketToPersist.addOrders(ordersToPersist);
        ticketRepository.create(ticketToPersist);

        return new TicketCreateResponse();
    }
}
