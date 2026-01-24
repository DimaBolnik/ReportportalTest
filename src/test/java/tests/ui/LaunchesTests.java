package tests.ui;

import business.enums.LaunchFilterField;
import business.enums.SortOption;
import business.pages.LaunchesPage;
import business.pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ru.bolnik.core.BaseTest;
import ru.bolnik.core.TestDataManager;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

@Epic("UI тесты Report Portal")
@Feature("Launches UI")
@Owner("Bolnik")
@Tag("ui")
public class LaunchesTests extends BaseTest {

    private LaunchesPage launchesPage;
    private String launchName;
    private String launchCheckingId;

    @BeforeEach
    @Step("Авторизация пользователя и инициализация LaunchesPage")
    void login() {
        log.info("Открываем страницу логина");
        open(TestDataManager.get("login.url"));

        LoginPage loginPage = new LoginPage();
        loginPage.login();

        launchesPage = new LaunchesPage();

        launchName = launchesPage.getFirstLaunchName();
        launchCheckingId = launchesPage.getFirstLaunchId();
    }

    @Test
    @DisplayName("Проверка открытия страницы логов конкретного запуска")
    @Story("Просмотр логов запуска")
    @Description("Проверка открытия страницы логов для конкретного запуска из списка")
    void checkingLogsTest() {
        launchesPage.clickSpecificLaunch(launchCheckingId, launchName);
        launchesPage.clickLogView();

        String currentUrl = webdriver().driver().url();
        assertTrue(currentUrl.contains("/launches/all/" + launchCheckingId + "/log"),
                "Страница логов не открылась");
    }

    @Test
    @DisplayName("Фильтрация запусков по имени")
    @Story("Фильтрация запусков")
    @Description("Проверка фильтрации запусков по имени")
    void selectionByNameTest() {
        launchesPage.clickAddFilter();
        launchesPage.enterLaunchName(launchName);

        assertTrue(
                launchesPage.isLaunchWithNameDisplayed(launchName),
                "Запуск с названием '" + launchName + "' не отображается"
        );
    }

    @Test
    @DisplayName("Сортировка запусков по имени")
    @Story("Сортировка запусков")
    @Description("Проверка сортировки запусков по имени")
    void selectionByFilterTest() {
        launchesPage.clickAddFilter();
        launchesPage.selectSortBy(SortOption.LAUNCH_NAME);

        assertEquals(
                SortOption.LAUNCH_NAME.getText(),
                launchesPage.getSelectedSortValue(),
                "Сортировка не совпадает"
        );
    }

    @Test
    @DisplayName("Выбор поля фильтра")
    @Story("Выбор полей фильтра")
    @Description("Проверка выбора поля фильтра через кнопку More")
    void selectFieldFromMoreTest() {
        launchesPage.clickAddFilter();

        LaunchFilterField field = LaunchFilterField.LAUNCH_NUMBER;
        launchesPage.openMoreAndSelectField(field);

        assertTrue(
                launchesPage.isFilterSelected(field.getDisplayName()),
                "Фильтр не отображается"
        );
    }
}
