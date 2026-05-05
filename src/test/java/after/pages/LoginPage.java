package after.pages;

import after.models.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

// FIX SMELL 2 & 5: Large Class & Divergent Change - Separating login logic into its own class
public class LoginPage extends BasePage {

    // Locators are encapsulated
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://www.saucedemo.com/");
    }

    // FIX SMELL 9: Feature Envy - Page object handles the User data internally
    public void loginAs(User user) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(user.getUsername());
        driver.findElement(passwordField).sendKeys(user.getPassword());
        driver.findElement(loginButton).click();
    }
}
