package com.major2.Pick.PickApp.Strategies.implementation;

import com.major2.Pick.PickApp.Entity.Driver;
import com.major2.Pick.PickApp.Entity.Enum.PaymentStatus;
import com.major2.Pick.PickApp.Entity.Enum.TransactionMethod;
import com.major2.Pick.PickApp.Entity.Payment;
import com.major2.Pick.PickApp.Entity.Wallet;
import com.major2.Pick.PickApp.Repositery.PaymentRepository;
import com.major2.Pick.PickApp.Service.PaymentService;
import com.major2.Pick.PickApp.Service.WalletService;
import com.major2.Pick.PickApp.Strategies.PaymentStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CashPaymentStrategy implements PaymentStrategy {

    private final WalletService walletService;
    private final PaymentRepository paymentRepository;
    @Override
    public void processPayment(Payment payment) {
        Driver driver = payment.getRide().getDriver();
        // its a platform commission that we are going to deduct form the wallet of driver
        // assume payment amount came 100 as cash than 70 rupee driver will have and 30 will be deducted from the wallet of driver  as  platform commission
        Double platFromCommission = payment.getAmount()*PLATFORM_COMMISSION;
        Wallet wallet = walletService.deductMoneyFromWallet(driver.getUser(),platFromCommission,null, TransactionMethod.Ride,payment.getRide());
        payment.setPaymentStatus(PaymentStatus.Confirmed);
        paymentRepository.save(payment);
    }
}
