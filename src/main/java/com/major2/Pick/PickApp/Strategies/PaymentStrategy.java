package com.major2.Pick.PickApp.Strategies;

import com.major2.Pick.PickApp.Entity.Payment;
import com.major2.Pick.PickApp.Entity.User;
import com.major2.Pick.PickApp.Entity.Wallet;

public interface PaymentStrategy {

    public  static  final Double PLATFORM_COMMISSION = 0.3;
     void processPayment(Payment payment);
}
