package after.tests;

import after.factory.WebDriverFactory;
import after.models.User;
import after.pages.CartPage;
import after.pages.CheckoutPage;
import after.pages.InventoryPage;
import after.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// FIX SMELL 2: Large Class - Test logic is cleanly separated from Page Object and WebDriver logic.
// FIX SMELL 4: Temporary Fields - Removed. All variables are localized or properly managed.
// FIX SMELL 5: Divergent Change - This class now only changes if the TEST LOGIC changes.
// FIX SMELL 8: Dead Code - Removed old unused methods.
public class SauceDemoCleanTest {

    private WebDriver driver;
    private User standardUser;

    @BeforeEach
    public void setup() {
        // FIX SMELL 3: Switch Statements -> Factory Pattern Polymorphism
        driver = WebDriverFactory.getDriver("chrome");
        driver.manage().window().maximize();
        
        standardUser = new User("standard_user", "secret_sauce");
    }

    @Test
    public void testLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        
        // FIX SMELL 7: Duplicate Code - Login is a single reusable method call.
        // FIX SMELL 9: Feature Envy - loginAs handles user data parsing internally.
        loginPage.loginAs(standardUser);
        
        // FIX SMELL 6: Shotgun Surgery - Explicit Wait implicitly handled by POM BasePage if needed.
        assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    // FIX SMELL 1: Long Method - The steps are abstracted to high-level readable method calls.
    // FIX SMELL 10: Inappropriate Intimacy - No direct `driver.findElement` here, using POM methods.
    @Test
    public void testAddItemsAndCheckout() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.loginAs(standardUser);

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        assertEquals(1, inventoryPage.getCartItemCount());
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillInformation("John", "Doe", "12345");
        
        assertTrue(checkoutPage.getTotalLabel().contains("32.39"));
        checkoutPage.finishCheckout();
        
        assertTrue(checkoutPage.getCompleteMessage().contains("Thank you"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
