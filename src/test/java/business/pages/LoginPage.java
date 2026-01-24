package business.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.bolnik.core.BasePage;
import ru.bolnik.core.ConfigManager;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.visible;

public class LoginPage extends BasePage {

    private final SelenideElement loginInput = $("input[name='login']");
    private final SelenideElement passwordInput = $("input[name='password']");
    private final SelenideElement loginButton = $("button[type='submit']");

    public LoginPage() {
        super();
        pageOpened("LoginPage");
    }

    @Step("Логин в систему пользователем из config.properties")
    public void login() {
        log.info("Начинаем логин");

        loginInput.shouldBe(visible).setValue(ConfigManager.get("rp.login"));
        passwordInput.setValue(ConfigManager.get("rp.password"));
        loginButton.click();

        log.info("Кнопка логина нажата");
    }
}
