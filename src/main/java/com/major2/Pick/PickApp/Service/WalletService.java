package com.major2.Pick.PickApp.Service;

import com.major2.Pick.PickApp.Entity.Enum.TransactionMethod;
import com.major2.Pick.PickApp.Entity.Ride;
import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Entity.Wallet;
import org.springframework.stereotype.Service;

@Service
public interface WalletService {

    Wallet getWalletById(Long walletId);
    Wallet createWallet(User user);

    void withdrawAllMoneyFromWallet();

    Wallet addMoneyToWallet(User user, Double amount, String transactionId, TransactionMethod transactionMethod, Ride ride);

    Wallet deductMoneyFromWallet(User user, Double amount, String transactionId, TransactionMethod transactionMethod, Ride ride);
}
