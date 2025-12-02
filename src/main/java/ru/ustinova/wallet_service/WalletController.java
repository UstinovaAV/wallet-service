package ru.ustinova.wallet_service;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class WalletController {
    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallet")
    public ResponseEntity<Map<String, String>> operate(@Validated @RequestBody WalletOperationRequest request) {
        walletService.performOperation(
                request.getWalletId(),
                request.getOperationType(),
                request.getAmount()
        );
        return ResponseEntity.ok(Map.of("status", "success"));
    }

    @GetMapping("/wallets/{walletId}")
    ResponseEntity<Map<String, BigDecimal>> getBalance(@PathVariable UUID walletId) {
        BigDecimal balance = walletService.getBalance(walletId);
        return ResponseEntity.ok(Map.of("balance", balance));
    }
}