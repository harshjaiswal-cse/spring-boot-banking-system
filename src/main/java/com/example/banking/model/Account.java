package com.example.banking.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {
    private Long id;
    private String type; // savings / current
    private Double balance;
    private Long customerId; // link to customer
}
