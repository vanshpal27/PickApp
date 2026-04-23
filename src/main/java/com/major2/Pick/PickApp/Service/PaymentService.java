package com.major2.Pick.PickApp.Service;

import com.major2.Pick.PickApp.Entity.Enum.PaymentMethod;
import com.major2.Pick.PickApp.Entity.Enum.PaymentStatus;
import com.major2.Pick.PickApp.Entity.Payment;
import com.major2.Pick.PickApp.Entity.Ride;
import org.springframework.stereotype.Service;

@Service
public interface PaymentService {

    void processPayment(Ride ride);
    Payment createPayment(Ride ride);
    void updatePaymentStatus(Payment payment, PaymentStatus paymentStatus);
}
