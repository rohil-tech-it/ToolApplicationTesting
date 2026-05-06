package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class SearchTest {

    public static void main(String[] args) {

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open website
        driver.get("https://practicesoftwaretesting.com/");

        // Find search box and type
        driver.findElement(By.xpath("//input[@placeholder='Search']"))
              .sendKeys("Hammer" + Keys.ENTER);

        // Wait for few seconds (just to see result)
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Close browser
        driver.quit();
    }
}