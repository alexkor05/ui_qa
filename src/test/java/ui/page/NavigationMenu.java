package ui.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class NavigationMenu extends BasePage{

    @FindBy(xpath = "//a[@data-testid='nav-переводы']")
    private WebElement navTransfers;

    @FindBy(xpath = "//a[@data-testid='nav-транзакции']")
    private WebElement navTransactions;

    @FindBy(xpath = "//button[@data-testid='logout-btn']")
    private WebElement logoutButton;

    public NavigationMenu() {
        PageFactory.initElements(webDriver, this);
    }

    public TransferPage toTransfers() {
        webDriverWait.until(ExpectedConditions.visibilityOf(navTransfers)).click();
//        navTransfers.click();
        return new TransferPage();
    }

    public TransactionPage toTransactions() {
//        webDriverWait.until(ExpectedConditions.stalenessOf(navTransactions));
        webDriverWait.until(ExpectedConditions.visibilityOf(navTransactions)).click();
//        navTransactions.click();
        return new TransactionPage();
    }

    public AccountPage toAccountPage() {
        return  new AccountPage();
    }

    public LoginPage logout() {
        webDriverWait.until(ExpectedConditions.visibilityOf(logoutButton)).click();
//        logoutButton.click();
        return new LoginPage();
    }

}
