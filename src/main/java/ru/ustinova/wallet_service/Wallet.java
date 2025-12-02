package ru.ustinova.wallet_service;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
    @Table(name = "wallets")
    public class Wallet {
        @Id
        private UUID id;

        @Column (nullable = false, precision = 19, scale = 2)
        private BigDecimal balance = BigDecimal.ZERO;

        public Wallet() {}

        public Wallet(UUID id) {
            this.id = id;
        }

        // геттеры и сеттеры
        public UUID getId() { return id; }
        public void setId(UUID id) { this.id = id; }
        public BigDecimal getBalance() { return balance; }
        public void setBalance(BigDecimal balance) { this.balance = balance; }
    }

