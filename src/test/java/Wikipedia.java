import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class Wikipedia {

    @Test
    public void testWikipedia() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://en.wikipedia.org/wiki/Main_Page");
        driver.manage().window().maximize();

        driver.findElement(By.name("search")).sendKeys("van gogh");
        //driver.findElement(By.id("v-1-1")).click();
        click(driver, By.id("v-1-1"));

        assertTitle(driver, "Vincent van Gogh - Wikipedia");

    }

    private static void assertTitle(WebDriver driver, String expected) {
        String actual = driver.getTitle();
        assertEquals(expected, actual);
    }

    private void click(WebDriver driver, By by) {

        (new WebDriverWait(driver, Duration.ofSeconds(10))).until(ExpectedConditions.

                elementToBeClickable(by));

        driver.findElement(by).click();

    }

}
