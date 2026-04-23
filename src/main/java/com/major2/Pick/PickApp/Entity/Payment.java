package com.major2.Pick.PickApp.Entity;

import com.major2.Pick.PickApp.Entity.Enum.PaymentMethod;
import com.major2.Pick.PickApp.Entity.Enum.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;
    @OneToOne(fetch = FetchType.LAZY)
    private Ride ride;
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;
    private  Double amount;
    @CreationTimestamp
    private LocalDateTime paymentTime;
}
