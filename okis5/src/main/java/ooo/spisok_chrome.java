package ooo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class spisok_chrome {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\WebDriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://testng.org/");

            WebElement element = driver.findElement(By.xpath("//*[@id=\"tocbot\"]"));
            List<WebElement> elements = element.findElements(By.tagName("ul"));
            for (WebElement e : elements) {
                System.out.println(e.getText());
            }
            WebElement documentationLink = driver.findElement(By.xpath("//a[contains(text(),'Documentation')]"));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(documentationLink));

            documentationLink.click();
        } finally {
            //driver.quit();
        }

    }
}