package com.major2.Pick.PickApp.Repositery;

import com.major2.Pick.PickApp.Entity.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, Long> {
}