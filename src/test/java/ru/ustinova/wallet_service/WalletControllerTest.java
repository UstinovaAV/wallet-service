package ru.ustinova.wallet_service;

import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
class WalletControllerTest {

    @JavaDispatcher.Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15")
            .withDatabaseName("walletdb")
            .withUsername("walletuser")
            .withPassword("password");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldDepositAndWithdraw() {
        UUID id = UUID.randomUUID();
        WalletOperationRequest deposit = new WalletOperationRequest();
        deposit.setWalletId(id);
        deposit.setOperationType(OperationType.DEPOSIT);
        deposit.setAmount(new BigDecimal("1000"));

        // депозит
        ResponseEntity<Map> resp = restTemplate.postForEntity("/api/v1/wallet", deposit, Map.class);
        assertEquals(200, resp.getStatusCode().value());

        // проверка баланса
        ResponseEntity<Map> balance = restTemplate.getForEntity("/api/v1/wallets/" + id, Map.class);
        assertEquals(new BigDecimal("1000"), balance.getBody().get("balance"));

        // вывод
        WalletOperationRequest withdraw = new WalletOperationRequest();
        withdraw.setWalletId(id);
        withdraw.setOperationType(OperationType.WITHDRAW);
        withdraw.setAmount(new BigDecimal("500"));
        restTemplate.postForEntity("/api/v1/wallet", withdraw, Map.class);

        // итог
        balance = restTemplate.getForEntity("/api/v1/wallets/" + id, Map.class);
        assertEquals(new BigDecimal("500"), balance.getBody().get("balance"));
    }
}