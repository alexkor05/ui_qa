package ui.page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends PersonalAccount{

    @FindBy(xpath = "//h2[@data-testid='total-balance']")
    private WebElement balance;

    public AccountPage() {
        PageFactory.initElements(webDriver, this);
    }

}
