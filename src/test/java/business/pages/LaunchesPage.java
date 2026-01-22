package business.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.bolnik.core.BasePage;
import business.enums.LaunchFilterField;
import business.enums.SortOption;

public class LaunchesPage extends BasePage {

    private final By logView = By.xpath("//div[contains(@class,'viewTabs__view-tabs')]/child::a[text()='Log view']");
    private final By addFilterButton = By.xpath("//span[text()='Add filter']/ancestor::button");
    private final By sortDropdownArrow = By.xpath("//span[contains(@class, 'inputDropdownSorting__arrow')]");
    private final By sortValue = By.xpath("//span[contains(@class, 'inputDropdownSorting__value')]");
    private final By nameInputLaunchName = By.cssSelector("input[placeholder='Enter name']");
    private final By clearButtonLaunchName = By.xpath("//i[contains(@class, 'inputConditional__clear')]");
    private final By moreButton = By.xpath("//div[contains(@class, 'entitiesSelector__toggler') and normalize-space(text())='More']");
    private final By firstLaunchRow = By.xpath("//div[contains(@class, 'gridHeader')]/following-sibling::*[@data-id]");

    public LaunchesPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        log.info("Создан Page Object LaunchesPage");
    }

    // Клик по конкретному запуску по id и имени
    public void clickSpecificLaunch(String launchId, String launchName) {
        log.info("Кликаем по запуску: id={}, name={}", launchId, launchName);
        wait.until(ExpectedConditions.elementToBeClickable(launchById(launchId, launchName))).click();
    }

    // Клик по кнопке Log view
    public void clickLogView() {
        log.info("Кликаем по кнопке 'Log view'");
        wait.until(ExpectedConditions.elementToBeClickable(logView)).click();
    }

    // Клик по кнопке Add filter
    public void clickAddFilter() {
        log.info("Кликаем по кнопке 'Add filter'");
        wait.until(ExpectedConditions.elementToBeClickable(addFilterButton)).click();
    }

    // Выбор сортировки из enum
    public void selectSortBy(SortOption option) {
        log.info("Открываем выпадающий список сортировки");
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdownArrow)).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[text()='" + option.getText() + "']"))).click();
        log.info("Выбрана сортировка: {}", option.getText());
    }

    // Получение текущей выбранной сортировки
    public String getSelectedSortValue() {
        String value = wait.until(ExpectedConditions.visibilityOfElementLocated(sortValue)).getText();
        log.info("Текущая выбранная сортировка: {}", value);
        return value;
    }

    // Ввод имени запуска в поле поиска
    public void enterLaunchName(String name) {
        log.info("Очищаем поле поиска по имени запуска");
        wait.until(ExpectedConditions.elementToBeClickable(clearButtonLaunchName)).click();
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(nameInputLaunchName));
        input.clear();
        input.sendKeys(name);
        log.info("Вводим имя запуска: {}", name);
    }

    // Локатор по имени запуска
    private By launchByName(String name) {
        return By.xpath("//a[contains(@class,'itemInfo__name-link')]//span[text()='" + name + "']");
    }

    // Проверка, что запуск с заданным именем отображается
    public boolean isLaunchWithNameDisplayed(String name) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(launchByName(name)));
            log.info("Запуск с именем '{}' отображается на странице", name);
            return true;
        } catch (TimeoutException e) {
            log.warn("Запуск с именем '{}' не найден на странице", name);
            return false;
        }
    }

    // Открыть More и выбрать поле фильтра
    public void openMoreAndSelectField(LaunchFilterField field) {
        log.info("Открываем 'More' для выбора поля фильтра");
        wait.until(ExpectedConditions.elementToBeClickable(moreButton)).click();
        By checkboxLocator = By.xpath("//label[contains(@class,'inputCheckbox__input-checkbox')]//span[text()='"
                                      + field.getDisplayName() + "']");
        wait.until(ExpectedConditions.elementToBeClickable(checkboxLocator)).click();
        log.info("Выбран фильтр: {}", field.getDisplayName());
    }

    // Проверка, что фильтр активен
    public boolean isFilterSelected(String filterName) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath(String.format("//span[contains(@class,'fieldFilterEntity__entity-name') and text()='%s']", filterName))
            ));
            log.info("Фильтр '{}' активен на странице", filterName);
            return true;
        } catch (Exception e) {
            log.warn("Фильтр '{}' не активен на странице", filterName);
            return false;
        }
    }

    // Локатор по id и имени запуска
    private By launchById(String launchId, String launchName) {
        return By.xpath("//div[@data-id='" + launchId + "']//span[text()='" + launchName + "']");
    }

    // Получить id первого запуска
    public String getFirstLaunchId() {
        log.info("Получаем ID первого запуска");
        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(firstLaunchRow));
        return row.getAttribute("data-id");
    }

    // Получить имя первого запуска
    public String getFirstLaunchName() {
        log.info("Получаем имя первого запуска");
        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(firstLaunchRow));

        return row.findElement(
                By.xpath(".//a[contains(@class,'itemInfo__name-link')]//span")
        ).getText();
    }
}
