package com.major2.Pick.PickApp.Service.Implementation;

import com.major2.Pick.PickApp.Entity.Enum.PaymentStatus;
import com.major2.Pick.PickApp.Entity.Payment;
import com.major2.Pick.PickApp.Entity.Ride;
import com.major2.Pick.PickApp.Exception.ResourceNotFoundException;
import com.major2.Pick.PickApp.Repositery.PaymentRepository;
import com.major2.Pick.PickApp.Service.PaymentService;
import com.major2.Pick.PickApp.Strategies.implementation.PaymentStrategyManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImple implements PaymentService {
    private final PaymentStrategyManager paymentStrategyManager;
    private  final PaymentRepository paymentRepository;
    @Override
    public void processPayment(Ride ride) {
        Payment payment = paymentRepository.findByRide(ride).orElseThrow(()->new ResourceNotFoundException("No payment exits with this ride "));
       paymentStrategyManager.paymentStrategy(payment.getPaymentMethod()).processPayment(payment);
    }

    @Override
    public Payment createPayment(Ride ride) {
        Payment payment = Payment.builder()
                .ride(ride)
                .paymentMethod(ride.getPaymentMethods())
                .amount(ride.getFair())
                .paymentStatus(PaymentStatus.Pending)
                .build();
        return paymentRepository.save(payment);
    }

    @Override
    public void updatePaymentStatus(Payment payment, PaymentStatus paymentStatus) {
        payment.setPaymentStatus(paymentStatus);
        paymentRepository.save(payment);
    }
}
