package tests.ui;

import business.pages.LaunchFilterField;
import business.pages.LaunchesPage;
import business.pages.LoginPage;
import business.pages.SortOption;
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

    @BeforeEach
    void login() {
        launchName = TestDataManager.get("launch.name");
        launchCheckingId = TestDataManager.get("launch.checkingId");

        driver.get(TestDataManager.get("login.url"));

        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login();

        launchesPage = new LaunchesPage(driver, wait);
    }

    @Test
    void checkingLogsTest() {
        launchesPage.clickSpecificLaunch(launchCheckingId, launchName);
        launchesPage.clickLogView();

        // Используем launchId из пропертей
        assertTrue(driver.getCurrentUrl().contains("/launches/all/" + launchCheckingId + "/log"),
                "Страница логов не открылась");
    }

    @Test
    void selectionByNameTest() {
        launchesPage.clickAddFilter();
        launchesPage.enterLaunchName(launchName);

        boolean isDisplayed = launchesPage.isLaunchWithNameDisplayed(launchName);
        assertTrue(isDisplayed, "Запуск с названием '" + launchName + "' не отображается в таблице.");
    }

    @Test
    void selectionByFilterTest() {
        launchesPage.clickAddFilter();
        launchesPage.selectSortBy(SortOption.LAUNCH_NAME);

        String selected = launchesPage.getSelectedSortValue();
        Assertions.assertEquals(SortOption.LAUNCH_NAME.getText(), selected,
                "Выбранная сортировка не совпадает с отображаемой");
    }

    @Test
    void selectFieldFromMoreTest() {
        launchesPage.clickAddFilter();

        LaunchFilterField field = LaunchFilterField.LAUNCH_NUMBER;
        launchesPage.openMoreAndSelectField(field);

        boolean isDisplayed = launchesPage.isFilterSelected(field.getDisplayName());
        assertTrue(isDisplayed, "Фильтр с названием '" + field.getDisplayName() + "' не отображается на странице.");
    }
}
