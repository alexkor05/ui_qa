package ui.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends PersonalAccount{

    @FindBy(xpath = "//h2[@data-testid='total-balance']")
    private WebElement balance;

//    @FindBy(xpath = "//a[@data-testid='nav-переводы']")
//    private WebElement navTransfers;
//
//    @FindBy(xpath = "//a[@data-testid='nav-транзакции']")
//    private WebElement navTransactions;

    public AccountPage() {
        PageFactory.initElements(webDriver, this);
    }

//    public TransferPage toTransferPage() {
////        webDriverWait.until(ExpectedConditions.visibilityOf(navTransfers)).click();
//        navTransfers.click();
//        return new TransferPage();
//    }
//
//    public TransactionPage toTransactionPage() {
//
//        return new TransactionPage();
//    }
}
