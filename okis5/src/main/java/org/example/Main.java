import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Main {
    public static void main(String[] args) {
        // Для Chrome
        System.setProperty("webdriver.chrome.driver", "C:\\WebDriver\\chromedriver.exe");
        WebDriver chromeDriver = new ChromeDriver();
        chromeDriver.get("https://google.com");
        System.out.println("Chrome title: " + chromeDriver.getTitle());
        chromeDriver.quit();

        // Для Edge
        System.setProperty("webdriver.edge.driver", "C:\\WebDriver\\msedgedriver.exe");
        WebDriver edgeDriver = new EdgeDriver();
        edgeDriver.get("https://bing.com");
        System.out.println("Edge title: " + edgeDriver.getTitle());
        edgeDriver.quit();
    }
}