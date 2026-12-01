import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Categories {

    static void main() {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com");

        List<WebElement> list = driver.findElements(By.cssSelector(".block-category-navigation a"));
        //".block-category-navigation a"
        //".block-category-navigation > div > ul > li"
        //body > div.master-wrapper-page > div.master-wrapper-content > div.master-wrapper-main > div.side-2 > div.block.block-category-navigation > div.listbox > ul > li.active > a

        for(int i=0; i< list.size(); i++) {
            WebElement element = list.get(i);
            System.out.println(element.getText());
        }

    }


}
