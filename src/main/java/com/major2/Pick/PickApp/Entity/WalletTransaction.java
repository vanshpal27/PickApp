package com.major2.Pick.PickApp.Entity;

import com.major2.Pick.PickApp.Entity.Enum.TransactionMethod;
import com.major2.Pick.PickApp.Entity.Enum.TransactionType;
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

@Table(name = "wallet_transaction",
        indexes = {
     @Index(name = "idx_wallet_transaction_ride",columnList = "ride_id")
})
public class WalletTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private  double amount;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    @Enumerated(EnumType.STRING)
    private TransactionMethod transactionMethod;

    // if the transaction is from ride end
    @ManyToOne
    private  Ride ride;

    // if the transaction is from banking end
    private  String transactionId;
    @CreationTimestamp
    private LocalDateTime timeStamp;
    @ManyToOne
    private Wallet wallet;
}
