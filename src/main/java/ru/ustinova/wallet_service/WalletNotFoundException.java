package ru.ustinova.wallet_service;

import java.util.UUID;

public class WalletNotFoundException extends RuntimeException {
    public WalletNotFoundException(UUID id) {
        super("Wallet not found: " + id);
    }
}


class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(UUID id) {
        super("Insufficient funds in wallet: " + id);
    }
}