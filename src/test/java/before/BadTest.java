package before;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// SMELL 2: Large Class - This class does EVERYTHING (driver setup, locators, tests, waits)
// SMELL 5: Divergent Change - You must change this file if locators change, if URLs change, or if driver logic changes.
public class BadTest {

    private WebDriver driver;
    private String browser = "chrome";

    // SMELL 4: Temporary Fields - Used only in specific tests, but declared at class level
    private int cartItemCount;
    private String checkoutTotal;

    @BeforeEach
    public void setup() {
        // SMELL 3: Switch Statements - Object-Orientation Abuser. Should use Factory Pattern.
        switch (browser.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Invalid browser");
        }
        driver.manage().window().maximize();
    }

    @Test
    public void testLogin() throws InterruptedException {
        driver.get("https://www.saucedemo.com/");

        // SMELL 6: Shotgun Surgery - Hardcoded Thread.sleep() scattered everywhere.
        // If wait time needs changing, we have to change it in multiple places.
        Thread.sleep(1000);

        // SMELL 7: Duplicate Code - Login logic is duplicated in every test
        // SMELL 9: Feature Envy - Extracting fields from User data object manually
        User testUser = new User("standard_user", "secret_sauce");
        driver.findElement(By.id("user-name")).sendKeys(testUser.getUsername());
        driver.findElement(By.id("password")).sendKeys(testUser.getPassword());
        driver.findElement(By.id("login-button")).click();

        Thread.sleep(1000);
        assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    // SMELL 1: Long Method - Bloater. This method does way too many things.
    @Test
    public void testAddItemsAndCheckout() throws InterruptedException {
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(1000);

        // SMELL 7: Duplicate Code - Login logic repeated
        User testUser = new User("standard_user", "secret_sauce");
        driver.findElement(By.id("user-name")).sendKeys(testUser.getUsername());
        driver.findElement(By.id("password")).sendKeys(testUser.getPassword());
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(1000);

        // Add to cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        Thread.sleep(500);

        // SMELL 10: Inappropriate Intimacy - Directly using raw strings and locators that belong to an Inventory component
        WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
        cartItemCount = Integer.parseInt(cartBadge.getText()); // SMELL 4: Populating temporary field
        assertEquals(1, cartItemCount);

        // Go to cart
        driver.findElement(By.className("shopping_cart_link")).click();
        Thread.sleep(1000);

        // Checkout step 1
        driver.findElement(By.id("checkout")).click();
        Thread.sleep(1000);

        driver.findElement(By.id("first-name")).sendKeys("John");
        driver.findElement(By.id("last-name")).sendKeys("Doe");
        driver.findElement(By.id("postal-code")).sendKeys("12345");
        driver.findElement(By.id("continue")).click();
        Thread.sleep(1000);

        // Verify total and finish
        checkoutTotal = driver.findElement(By.className("summary_total_label")).getText(); // SMELL 4
        assertTrue(checkoutTotal.contains("32.39"));
        driver.findElement(By.id("finish")).click();
        Thread.sleep(1000);

        assertTrue(driver.findElement(By.className("complete-header")).getText().contains("Thank you"));
    }

    // SMELL 8: Dead Code - Unused method
    private void oldLoginLogicThatIsNotUsedAnymore() {
        System.out.println("This is old and dead code");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

// Data class to demonstrate Feature Envy
class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
}
