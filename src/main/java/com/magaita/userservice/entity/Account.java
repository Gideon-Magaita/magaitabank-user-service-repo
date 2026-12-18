package com.magaita.userservice.entity;

import com.magaita.userservice.enums.AccountStatus;
import com.magaita.userservice.enums.AccountType;
import com.magaita.userservice.enums.Currency;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;



@Entity
@Table(name="accounts")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_number",nullable = false,unique = true)
    private String accountNumber;

    @Column(nullable = false)
    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    private AccountStatus accountStatus;

    @OneToOne
    @JoinColumn(name="user_id")
    private User user;

    @Column(name="created_at")
    private final LocalDateTime createdAt = LocalDateTime.now();

    @Column(name="updated_at")
    private final LocalDateTime updatedAt = LocalDateTime.now();
}
