package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Entity.WalletTransaction;
import com.major2.Pick.PickApp.Repositery.WalletTransactionRepository;
import com.major2.Pick.PickApp.Service.WalletTransactionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WalletTransactionServiceImple implements WalletTransactionService {

    private  final WalletTransactionRepository walletTransactionRepository;
    @Override
    public void createWalletTransaction(WalletTransaction walletTransaction) {
       walletTransactionRepository.save(walletTransaction);
    }
}
