package ooo;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class spisok_edge_1 {
    public static void main(String[] args) {
        System.setProperty("webdriver.edge.driver", "C:\\WebDriver2\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            driver.get("https://armiyasushi.ru/");

            WebElement element = driver.findElement(By.xpath("//*[@id=\"menu-s-kategoriyami\"]"));

            List<WebElement> elements = element.findElements(By.tagName("ul"));
            for (WebElement e : elements) {
                System.out.println(e.getText());
            }

            WebElement menuButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("#menu-s-kategoriyami"))
            );

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", menuButton
            );
            WebElement rollsLink = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='menu-item-113']"))
            );
            rollsLink.click();
        } finally {
            //driver.quit();
        }

    }
}