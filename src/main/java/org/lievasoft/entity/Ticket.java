package org.lievasoft.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "is_paid")
    private boolean isPaid;

    @Column(name = "waiter_id", nullable = false)
    private Long waiterId;

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.PERSIST)
    private final List<Order> orders = new ArrayList<>();

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Ticket() {
    }

    public Ticket(Long waiterId) {
        this.waiterId = waiterId;
    }

    public void addOrders(List<Order> orders) {
        this.orders.addAll(orders);
        orders.forEach(order -> order.setTicket(this));
    }

    @PrePersist
    private void onCreated() {
        createdAt = LocalDateTime.now();
    }
}
