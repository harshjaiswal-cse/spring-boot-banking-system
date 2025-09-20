package com.example.banking.model;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    private Long id;
    private String type;        // deposit / withdraw / transfer
    private Double amount;
    private LocalDateTime date;
    private Long accountId;     // lowercase 'd' matches builder
}
