package after.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

// FIX SMELL 3: Switch Statements replaced by Factory/Polymorphism
public class WebDriverFactory {
    public static WebDriver getDriver(String browser) {
        if ("firefox".equalsIgnoreCase(browser)) {
            return new FirefoxDriver();
        } else if ("edge".equalsIgnoreCase(browser)) {
            return new EdgeDriver();
        }
        return new ChromeDriver(); // Default
    }
}
