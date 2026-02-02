package org.example.Payment;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Payment {
    private double amount;
    private boolean status;
    private LocalDateTime timestamp;
    private PaymentType paymentType;
}
