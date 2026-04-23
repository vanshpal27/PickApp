package com.major2.Pick.PickApp.Dto;

import com.major2.Pick.PickApp.Entity.Enum.TransactionMethod;
import com.major2.Pick.PickApp.Entity.Enum.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class WalletTransactionDto {

    private  Long id;
    private  double amount;
    private TransactionType transactionType;
    private TransactionMethod transactionMethod;
    private RideDto ride;
    private  String transactionId;
    private LocalDateTime timeStamp;
    private WalletDto wallet;
}
