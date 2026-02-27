package org.example;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class MainPage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final JavascriptExecutor js;
    public final  By cookieBtnLocation = By.xpath("//button[contains(., 'Принять') or contains(@class, 'cookie')]");
    public final  By ikon =By.xpath("/html/body/div[3]/header/nav/div[1]/div[2]/div[1]/div[2]/div[3]/div/a");
    public final  By LoginField = By.xpath("/html/body/div[3]/main/div/div/form/div[2]/div[1]/div/label/input");
    public final  By PasswordField =  By.xpath("/html/body/div[3]/main/div/div/form/div[2]/div[2]/div[1]/label/input");
    public final  By SubmitButton = By.xpath("/html/body/div[3]/main/div/div/form/div[3]/button");
    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }

    public void acceptCookies() {
        try {
            WebElement cookieBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    cookieBtnLocation
            ));
            cookieBtn.click();
            System.out.println("Приняли куки");
        } catch (TimeoutException e) {
            System.out.println("Баннер куки не найден или уже принят");
        }
    }

    public void scrollAndClick(String xpath) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath(xpath)
            ));
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            Thread.sleep(500); // Небольшая пауза после прокрутки
            element.click();
        } catch (Exception e) {
            System.err.println("Ошибка при клике на элемент " + e.getMessage());
        }
    }
    public boolean addProductDirectly(String addButtonXPath) {
        try {
            WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath(addButtonXPath)
            ));
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", addButton);
            addButton.click();
            System.out.println("Товар добавлен в корзину");
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public void clickUserIcon() {
        try {
            WebElement userIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    ikon
            ));
            userIcon.click();
        } catch (Exception e) {
            throw e;
        }
    }
    public void enterCredentials(String login, String password) {
        try {
            // Локаторы нужно уточнить для конкретного сайта
            WebElement loginField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    LoginField

            ));
            WebElement passwordField = driver.findElement(
                    PasswordField

            );
            WebElement submitButton = driver.findElement(
                    SubmitButton

            );

            loginField.clear();
            loginField.sendKeys(login);
            passwordField.clear();
            passwordField.sendKeys(password);
            submitButton.click();

        } catch (Exception e) {
            throw e;
        }
    }
    public boolean searchForProduct(String productName) {
        try {
            //находим основной контейнер
            WebElement header = driver.findElement(By.xpath("//header"));

            // Ищем все кнопки в хедере
            List<WebElement> buttons = header.findElements(By.tagName("button"));

            //находим кнопку поиска (лупу)
            WebElement searchToggle = buttons.stream()
                    .filter(btn -> btn.getAttribute("class").contains("search"))
                    .findFirst()
                    .orElseThrow(() -> new NoSuchElementException("не нашли кнопку"));

            searchToggle.click();

            //находим поле ввода
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@class, 'search') and @type='text']")
            ));

            // вводим текст и нажимаем Enter
            searchInput.clear();
            searchInput.sendKeys(productName);
            searchInput.sendKeys(Keys.ENTER);

            System.out.println("искали " + productName);


            return true;


        } catch (Exception e) {
            System.err.println("ошибка поиска " + e.getMessage());
            return false;
        }
    }
}
