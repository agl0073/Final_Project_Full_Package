package after.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

// FIX SMELL 10: Inappropriate Intimacy - Tests no longer access raw Locators. 
// InventoryPage provides clean methods.
public class InventoryPage extends BasePage {

    private final By backpackAddToCartBtn = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public void addBackpackToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(backpackAddToCartBtn)).click();
    }

    public int getCartItemCount() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
        return Integer.parseInt(text);
    }

    public void goToCart() {
        driver.findElement(cartLink).click();
    }
}
