package org.lievasoft.entity;

import jakarta.persistence.*;
import org.lievasoft.dto.TicketCreateDto;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @Column(name = "food_id", nullable = false)
    private Long foodId;

    private int quantity;

    @Column(name = "to_go")
    private boolean toGo;

    public Order() {
    }

    public Order(TicketCreateDto.OrderCreateDto orderCreateDto) {
        this.foodId = orderCreateDto.foodId();
        this.quantity = orderCreateDto.quantity();
        this.toGo = orderCreateDto.toGo();
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }
}
