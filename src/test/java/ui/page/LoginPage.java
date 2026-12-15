package ui.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage{

    @FindBy(xpath="//input[@id='username']")
    private WebElement username;

    @FindBy(xpath="//input[@id='password']")
    private WebElement password;

    @FindBy(xpath="//button[@data-testid='login-submit']")
    private WebElement button;

    public LoginPage() {
        PageFactory.initElements(webDriver, this);
    }

    public LoginPage setUsername(String username) {
        WebElement usernameElement = webDriverWait.until(ExpectedConditions.visibilityOf(this.username));
        usernameElement.sendKeys(username);

        return this;
    }

    public LoginPage setPassword(String password) {

        WebElement passwordElement = webDriverWait.until(ExpectedConditions.visibilityOf(this.password));
        passwordElement.sendKeys(password);
        return this;
    }

    public AccountPage loginClick() {
        WebElement button = webDriverWait.until(ExpectedConditions.visibilityOf(this.button));
        button.click();
        return new AccountPage();
    }

    public AccountPage auth(String username, String password) {
        setUsername(username);
        setPassword(password);
        return loginClick();
    }

}
