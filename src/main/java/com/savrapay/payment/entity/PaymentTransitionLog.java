package com.savrapay.payment.entity;

import com.savrapay.common.enums.PaymentActor;
import com.savrapay.common.enums.PaymentEvent;
import com.savrapay.common.enums.PaymentStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "payment_transition_log")
public class PaymentTransitionLog {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_id", nullable = false)
    private Payment payment;

    @Enumerated(EnumType.STRING)
    @Column(name="from_status", length=30)
    private PaymentStatus fromStatus;

    @Enumerated(EnumType.STRING)
    @Column(name="to_status", length=30)
    private PaymentStatus toStatus;

    @Enumerated(EnumType.STRING)
    @Column(name="event_type", length=30)
    private PaymentEvent eventType;

    @Enumerated(EnumType.STRING)
    @Column(name="actor", length=100)
    private PaymentActor actor;

    @Column(name="reason", length=255)
    private String reason;

    @Column(name="occurred_at")
    private LocalDateTime occurredAt;
}
