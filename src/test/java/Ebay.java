import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class Ebay {

    @Test
    public void testArtSelect() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.ebay.com/");

        Thread.sleep(3000);
        driver.findElement(By.id("gdpr-banner-accept")).click();
        Thread.sleep(2000);
        Select dropDown = new Select(driver.findElement(By.id("gh-cat")));
        dropDown.selectByValue("550");
        Thread.sleep(2000);
        dropDown.selectByIndex(0);
        Thread.sleep(2000);
        dropDown.selectByIndex(1);
        Thread.sleep(2000);
        dropDown.selectByIndex(2);
        Thread.sleep(2000);
        dropDown.selectByIndex(3);
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("[title='Search']")).sendKeys("van gogh");
        Thread.sleep(1000);

        driver.findElement(By.id("gh-search-btn")).click();

        click(driver, By.id("gh-search-btn"));


        String actual = driver.getTitle();
        String expected = "Van Gogh in Art for sale | eBay";

        assertEquals(expected, actual);
    }

    private void click(WebDriver driver, By by) {

        (new WebDriverWait(driver, Duration.ofSeconds(10))).until(ExpectedConditions.

                elementToBeClickable(by));

        driver.findElement(by).click();

    }


}
