package ui.page;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class TransferPage extends PersonalAccount{

    @FindBy(xpath = "//button[text()='По имени (Без комиссии)']")
    private WebElement byUsernameButton;

    @FindBy(xpath = "//button[text()='По счету (Комиссия 2%)']")
    private WebElement byBankAccountButton;

    @FindBy(xpath = "//input[@data-testid='transfer-recipient-input']")
    private WebElement recipientUsername;

    @FindBy(xpath = "//input[@data-testid='transfer-amount-input']")
    private WebElement amount;

    @FindBy(xpath = "//button[@data-testid='transfer-submit-btn']")
    private WebElement sendMoneyButton;

    @FindBy(xpath = "//span[@data-testid='otp-code-value']")
    private WebElement otp;

    @FindBy(xpath = "//input[@data-testid='otp-input']")
    private WebElement otpInput;

    @FindBy(xpath = "//button[@data-testid='otp-submit-btn']")
    private WebElement otpSubmitButton;



    //@FindBy(xpath = "//p[@data-testid='available-balance']")
    private By availableBalance = By.xpath("//p[@data-testid='available-balance']");



    public TransferPage() {
        PageFactory.initElements(webDriver, this);
    }

    public TransferPage clickByUsernameButton(){
        webDriverWait.until(ExpectedConditions.visibilityOf(byUsernameButton)).click();
        return this;
    }

    public TransferPage clickByBankAccountButton(){
        webDriverWait.until(ExpectedConditions.visibilityOf(byBankAccountButton)).click();
//        byBankAccountButton.click();
        return this;
    }

    public TransferPage makeTransfer(String username, BigDecimal amount) {
        recipientUsername.sendKeys(username);
        this.amount.sendKeys(amount.toPlainString());
        sendMoneyButton.click();

        if(amount.compareTo(BigDecimal.valueOf(100)) > 0) {
            String otpCode = webDriverWait.until(ExpectedConditions.visibilityOf(otp)).getText();
            otpInput.sendKeys(otpCode);
            otpSubmitButton.click();
        }

        return this;
    }


    public BigDecimal getAvailableBalance() {
//        return new BigDecimal(.findElement(availableBalance).getText().substring(1));
        return new BigDecimal(webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(availableBalance)).getText().substring(1));
    }




}
