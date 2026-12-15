package ui.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;

public class TransactionPage extends PersonalAccount{



    @FindBy(xpath = "//tr[@data-testid='transaction-row'][1]//td[3]")
    private WebElement transactionId;

    @FindBy(xpath = "//tr[@data-testid='transaction-row'][1]//td[4]")
    private WebElement transactionAmount;

    public TransactionPage() {
        PageFactory.initElements(webDriver, this);
    }

    public String getTransactionId() {
        return webDriverWait.until(ExpectedConditions.visibilityOf(transactionId)).getText();
    }

    public BigDecimal getTransactionAmount() {
        return new BigDecimal(transactionAmount.getText().replaceFirst("\\+?₽", ""));
    }
}
