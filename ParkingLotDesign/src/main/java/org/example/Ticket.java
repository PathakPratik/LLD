package org.example;

import lombok.Getter;
import lombok.Setter;
import org.example.Payment.Payment;

import java.time.LocalDateTime;

@Getter
@Setter
public class Ticket {
    private long id;
    private LocalDateTime timestamp;
    private LocalDateTime exit;
    private Payment payment;
}
