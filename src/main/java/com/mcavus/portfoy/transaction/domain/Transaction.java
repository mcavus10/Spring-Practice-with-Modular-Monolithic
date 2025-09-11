package com.mcavus.portfoy.transaction.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "transaction")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sourceAccountId", nullable = false)
    private Long sourceAccountId;

    @Column(name = "destinationAccountId", nullable = false)
    private Long destinationAccountId;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private String transferType;

    @Column(name = "transactionDate",nullable = false)
    private LocalDateTime transactionDate;
}
