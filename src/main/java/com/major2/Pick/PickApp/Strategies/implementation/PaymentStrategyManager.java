package com.major2.Pick.PickApp.Strategies.implementation;

import com.major2.Pick.PickApp.Entity.Enum.PaymentMethod;
import com.major2.Pick.PickApp.Strategies.PaymentStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentStrategyManager {
    final WalletPaymentStrategy walletPaymentStrategy;
    final CashPaymentStrategy cashPaymentStrategy;

    public PaymentStrategy paymentStrategy(PaymentMethod paymentMethod)
    {
       return switch (paymentMethod)
        {
            case CASH -> cashPaymentStrategy;
            case WALLET -> walletPaymentStrategy;
            default -> throw  new RuntimeException();
        };
    }


}
