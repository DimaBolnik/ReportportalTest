package business.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.bolnik.core.BasePage;
import ru.bolnik.core.ConfigManager;

public class LoginPage extends BasePage {

    private final By loginInput = By.name("login");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");

        public LoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        log.info("Создан Page Object LoginPage");
    }

    // Авторизация пользователя
    public void login() {
        log.info("Начинаем логин в систему");
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginInput)).clear();
        driver.findElement(loginInput).sendKeys(ConfigManager.get("rp.login"));

        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(ConfigManager.get("rp.password"));

        driver.findElement(loginButton).click();
        log.info("Нажата кнопка логина");
    }
}
