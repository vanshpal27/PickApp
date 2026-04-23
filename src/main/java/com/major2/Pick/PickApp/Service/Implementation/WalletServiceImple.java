package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Entity.Enum.TransactionMethod;
import com.major2.Pick.PickApp.Entity.Enum.TransactionType;
import com.major2.Pick.PickApp.Entity.Ride;
import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Entity.Wallet;
import com.major2.Pick.PickApp.Entity.WalletTransaction;
import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;
import com.major2.Pick.PickApp.Repositery.WalletRepository;
import com.major2.Pick.PickApp.Repositery.WalletTransactionRepository;
import com.major2.Pick.PickApp.Service.WalletService;
import com.major2.Pick.PickApp.Service.WalletTransactionService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class WalletServiceImple implements WalletService {
    private  final WalletRepository walletRepository;
    private ModelMapper mapper;
    private final WalletTransactionService walletTransactionService;

    @Override
    public Wallet getWalletById(Long walletId) {
       return walletRepository.findById(walletId)
               .orElseThrow(()->new ResourceNotFoundException());
    }

    @Override
    public Wallet createWallet(User user) {
        Wallet wallet = Wallet.builder().user(user).balance(0.0).build();
        return walletRepository.save(wallet);
    }

    @Override
    public void withdrawAllMoneyFromWallet() {

    }

    @Override
    @Transactional
    public Wallet addMoneyToWallet(User user, Double amount, String transactionId, TransactionMethod transactionMethod, Ride ride) {
        Wallet wallet = walletRepository.findByUser(user).orElseThrow(()-> new ResourceNotFoundException("Wallet not found with this user id : " + user.getId()));
        wallet.setBalance(wallet.getBalance()+amount);
        // this n
        WalletTransaction walletTransaction = WalletTransaction.builder()
                .transactionId(transactionId)
                .wallet(wallet)
                .transactionType(TransactionType.Credit)
                .transactionMethod(transactionMethod)
                .amount(amount)
                .ride(ride)
                .timeStamp(LocalDateTime.now())
                .build();
        wallet.getWalletTransactionList().addLast(walletTransaction);
        walletTransactionService.createWalletTransaction(walletTransaction);
        return walletRepository.save(wallet);

    }

    @Override
    @Transactional
    public Wallet deductMoneyFromWallet(User user, Double amount, String transactionId, TransactionMethod transactionMethod, Ride ride) {
        Wallet wallet = walletRepository.findByUser(user).orElseThrow(()-> new ResourceNotFoundException("Wallet not found with id : " + user.getId()));
        wallet.setBalance(wallet.getBalance()-amount);
        WalletTransaction walletTransaction = WalletTransaction.builder()
                .transactionId(transactionId)
                .wallet(wallet)
                .transactionType(TransactionType.Debit)
                .transactionMethod(transactionMethod)
                .amount(amount)
                .ride(ride)
                .timeStamp(LocalDateTime.now())
                .build();
        walletTransactionService.createWalletTransaction(walletTransaction);

        return walletRepository.save(wallet);

    }
}
