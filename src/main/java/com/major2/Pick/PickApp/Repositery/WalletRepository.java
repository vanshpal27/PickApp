package com.major2.Pick.PickApp.Repositery;

import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Optional<Wallet> findByUser(User user);
}