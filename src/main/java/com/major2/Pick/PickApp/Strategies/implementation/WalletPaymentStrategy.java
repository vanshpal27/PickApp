package com.major2.Pick.PickApp.Strategies.implementation;

import com.major2.Pick.PickApp.Entity.Driver;
import com.major2.Pick.PickApp.Entity.Enum.PaymentStatus;
import com.major2.Pick.PickApp.Entity.Enum.TransactionMethod;
import com.major2.Pick.PickApp.Entity.Payment;
import com.major2.Pick.PickApp.Entity.Rider;
import com.major2.Pick.PickApp.Repositery.PaymentRepository;
import com.major2.Pick.PickApp.Service.PaymentService;
import com.major2.Pick.PickApp.Service.WalletService;
import com.major2.Pick.PickApp.Strategies.PaymentStrategy;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
// Rider had 230 , driver had 500
// ride cost  = 100
// platform commision will be 30
// rider wallet deducting (100) 230-100 = 130
// driver wallet adding(70) 500 + 70(after cutting platfromCommission(30) from 100) = 570
public class WalletPaymentStrategy implements PaymentStrategy {

    private final WalletService walletService;
    private final PaymentRepository paymentRepository;

    @Override
    public void processPayment(Payment payment) {
        System.out.println(" I am getting called");
        Driver driver = payment.getRide().getDriver();
        Rider rider = payment.getRide().getRider();

        System.out.println(driver.getUser().getId());
        walletService.deductMoneyFromWallet(rider.getUser(),payment.getAmount(),null,TransactionMethod.Ride,payment.getRide());

        Double driverMoneyAfterCutOff = payment.getAmount()*(1-PLATFORM_COMMISSION);
        walletService.addMoneyToWallet(driver.getUser(),driverMoneyAfterCutOff,null,TransactionMethod.Ride,payment.getRide());
        payment.setPaymentStatus(PaymentStatus.Confirmed);
        paymentRepository.save(payment);

    }
}
