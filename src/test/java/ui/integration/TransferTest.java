package ui.integration;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ui.page.*;

import java.math.BigDecimal;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class TransferTest {
    private WebDriver webDriver;
    private WebDriverWait webDriverWait;

    private static final BigDecimal TRANSFER_AMOUNT = new BigDecimal("80");

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        webDriver = new ChromeDriver(options);
        webDriverWait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        webDriver.manage().window().maximize();
        BasePage.setDrivers(webDriver, webDriverWait);
    }

    @Test
    public void checkTransferByUsername() {
        webDriver.get("https://demoqa.ru/bank/login");
        LoginPage loginPage = new LoginPage();

        TransactionPage senderTransactionsPage = loginPage.auth("testuser", "password")
                .navigationMenu.toTransfers()
                .clickByUsernameButton()
                .makeTransfer("alexkor", TRANSFER_AMOUNT)
                .navigationMenu.toTransactions();

        String senderTransactionId = senderTransactionsPage.getTransactionId();
        BigDecimal senderTransactionAmount = senderTransactionsPage.getTransactionAmount();


        TransactionPage recipientTransactionPage = senderTransactionsPage.navigationMenu.logout()
                .auth("alexkor", "samsung")
                .navigationMenu.toTransactions();

        String recipientTransactionId = recipientTransactionPage.getTransactionId();
        BigDecimal recipientTransactionAmount = recipientTransactionPage.getTransactionAmount();

        assertEquals(senderTransactionId, recipientTransactionId);
        assertEquals(0, senderTransactionAmount.compareTo(recipientTransactionAmount));


    }

}
