package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ✅ Correct Search Box
    By searchBox = By.xpath("//input[@placeholder='Search']");

    public void searchProduct(String productName) {

        // Wait until search box visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));

        // Type + Enter
        driver.findElement(searchBox).sendKeys(productName + Keys.ENTER);
    }
}