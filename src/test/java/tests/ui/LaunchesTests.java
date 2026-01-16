package tests.ui;

import business.pages.LaunchFilterField;
import business.pages.LaunchesPage;
import business.pages.LoginPage;
import business.pages.SortOption;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.bolnik.core.BaseTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LaunchesTests extends BaseTest {

    @BeforeEach
    void login() {
        driver.get("https://demo.reportportal.io/");

        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.clickLogin();
    }

    @Test
    void checkingLogsTest() {

        LaunchesPage launchesPage = new LaunchesPage(driver, wait);
        launchesPage.clickSpecificLaunch();
        launchesPage.clickLogView();

        assertTrue(driver.getCurrentUrl().contains("/launches/all/17/log"), "Страница логов не открылась");
    }

    @Test
    void selectionByNameTest() {
        LaunchesPage launchesPage = new LaunchesPage(driver, wait);
        launchesPage.clickAddFilter();
        // Вводим название запуска
        String launchName = "Demo Api Tests";
        launchesPage.enterLaunchName(launchName);

        // Проверяем, что запуск с таким названием появился
        boolean isDisplayed = launchesPage.isLaunchWithNameDisplayed(launchName);
        assertTrue(isDisplayed, "Запуск с названием '" + launchName + "' не отображается в таблице.");
    }

    @Test
    void selectionByFilterTest() {
        LaunchesPage launchesPage = new LaunchesPage(driver, wait);
        launchesPage.clickAddFilter();
        launchesPage.selectSortBy(SortOption.LAUNCH_NAME);
        // Проверяем, что выбранная опция отобразилась рядом с "Sort by:"
        String selected = launchesPage.getSelectedSortValue();
        Assertions.assertEquals(SortOption.LAUNCH_NAME.getText(), selected, "Выбранная сортировка не совпадает с отображаемой");

    }

    @Test
    void selectFieldFromMoreTest() {
        LaunchesPage launchesPage = new LaunchesPage(driver, wait);
        launchesPage.clickAddFilter();

        LaunchFilterField field = LaunchFilterField.LAUNCH_NUMBER;
        launchesPage.openMoreAndSelectField(field);
        boolean isDisplayed = launchesPage.isFilterSelected(field.getDisplayName());
        assertTrue(isDisplayed, "Фильтр с названием '" + field.getDisplayName() + "' не отображается на странице.");
    }


}
