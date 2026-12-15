package ui.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
    protected static WebDriver webDriver;
    protected static WebDriverWait webDriverWait;

    public static void setDrivers(WebDriver driver, WebDriverWait driverWait) {
        webDriver = driver;
        webDriverWait = driverWait;
    }
}
