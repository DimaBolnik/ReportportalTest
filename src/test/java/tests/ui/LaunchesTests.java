package tests.ui;

import ru.bolnik.core.enums.LaunchFilterField;
import business.pages.LaunchesPage;
import business.pages.LoginPage;
import ru.bolnik.core.enums.SortOption;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.bolnik.core.BaseTest;
import ru.bolnik.core.TestDataManager;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LaunchesTests extends BaseTest {

    private LaunchesPage launchesPage;
    private String launchName;
    private String launchCheckingId;

    // Логинимся перед каждым тестом
    @BeforeEach
    void login() {
        launchesPage = new LaunchesPage(driver, wait);

        log.info("Открываем страницу логина: {}", TestDataManager.get("login.url"));
        driver.get(TestDataManager.get("login.url"));

        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login();
        log.info("Успешно выполнен логин");

        launchName = launchesPage.getFirstLaunchName();
        launchCheckingId = launchesPage.getFirstLaunchId();
        log.info("Инициализирован LaunchesPage");
    }

    // Проверка открытия страницы логов для конкретного запуска
    @Test
    void checkingLogsTest() {
        log.info("Запуск теста checkingLogsTest для launchId={}", launchCheckingId);
        launchesPage.clickSpecificLaunch(launchCheckingId, launchName);
        launchesPage.clickLogView();

        assertTrue(driver.getCurrentUrl().contains("/launches/all/" + launchCheckingId + "/log"),
                "Страница логов не открылась");
        log.info("Страница логов успешно открыта для launchId={}", launchCheckingId);
    }

    // Фильтрация по имени запуска
    @Test
    void selectionByNameTest() {
        log.info("Запуск теста selectionByNameTest для launchName={}", launchName);
        launchesPage.clickAddFilter();
        launchesPage.enterLaunchName(launchName);

        boolean isDisplayed = launchesPage.isLaunchWithNameDisplayed(launchName);
        assertTrue(isDisplayed, "Запуск с названием '" + launchName + "' не отображается в таблице.");
        log.info("Запуск с названием '{}' найден в таблице", launchName);
    }

    // Проверка сортировки по имени запуска
    @Test
    void selectionByFilterTest() {
        log.info("Запуск теста selectionByFilterTest");
        launchesPage.clickAddFilter();
        launchesPage.selectSortBy(SortOption.LAUNCH_NAME);

        String selected = launchesPage.getSelectedSortValue();
        Assertions.assertEquals(SortOption.LAUNCH_NAME.getText(), selected,
                "Выбранная сортировка не совпадает с отображаемой");
        log.info("Сортировка успешно применена: {}", selected);
    }

    // Выбор поля через More
    @Test
    void selectFieldFromMoreTest() {
        log.info("Запуск теста selectFieldFromMoreTest");
        launchesPage.clickAddFilter();

        LaunchFilterField field = LaunchFilterField.LAUNCH_NUMBER;
        launchesPage.openMoreAndSelectField(field);

        boolean isDisplayed = launchesPage.isFilterSelected(field.getDisplayName());
        assertTrue(isDisplayed, "Фильтр с названием '" + field.getDisplayName() + "' не отображается на странице.");
        log.info("Фильтр '{}' успешно выбран через More", field.getDisplayName());
    }
}
