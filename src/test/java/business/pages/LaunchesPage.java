package business.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.bolnik.core.BasePage;

public class LaunchesPage extends BasePage {

    private final By logView = By.xpath("//a[normalize-space(text())='Log view']");
    private final By addFilterButton = By.xpath("//button[.//span[text()='Add filter']]");
    private final By sortDropdownArrow = By.cssSelector("span.inputDropdownSorting__arrow--bdJxK");

    private final By sortValue = By.cssSelector("div.inputDropdownSorting__select-block--zFyT7 span.inputDropdownSorting__value--TS0Qo");

    private final By nameInputLaunchName = By.cssSelector("input[placeholder='Enter name']");
    private final By clearButtonLaunchName = By.cssSelector(".inputConditional__clear-icon--WlhUb");

    private final By moreButton = By.cssSelector(".entitiesSelector__toggler--_p1QT");


    public LaunchesPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void clickSpecificLaunch(String launchId, String launchName) {
        wait.until(ExpectedConditions.elementToBeClickable(launchById(launchId, launchName))).click();
    }

    public void clickLogView() {
        wait.until(ExpectedConditions.elementToBeClickable(logView)).click();
    }

    public void clickAddFilter() {
        wait.until(ExpectedConditions.elementToBeClickable(addFilterButton)).click();
    }

    public void selectSortBy(SortOption option) {

        wait.until(ExpectedConditions.elementToBeClickable(sortDropdownArrow)).click();

        // Кликаем по опции, динамически по тексту из enum
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[text()='" + option.getText() + "']")
        )).click();
    }

    // Метод для получения текущего выбранного текста сортировки
    public String getSelectedSortValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(sortValue)).getText();
    }

    // Метод для работы с полем
    public void enterLaunchName(String name) {
        // Очистка поля перед вводом
        wait.until(ExpectedConditions.elementToBeClickable(clearButtonLaunchName)).click();

        // Ввод текста
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(nameInputLaunchName));
        input.clear();
        input.sendKeys(name);
    }

    // локатор по тексту запуска
    private By launchByName(String name) {
        return By.xpath("//a[contains(@class,'itemInfo__name-link')]//span[text()='" + name + "']");
    }

    public boolean isLaunchWithNameDisplayed(String name) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(launchByName(name)));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void openMoreAndSelectField(LaunchFilterField field) {
        // Кликаем по кнопке More
        wait.until(ExpectedConditions.elementToBeClickable(moreButton)).click();

        // Локатор чекбокса прямо внутри метода
        By checkboxLocator = By.xpath("//label[contains(@class,'inputCheckbox__input-checkbox')]//span[text()='"
                                      + field.getDisplayName() + "']");

        // Кликаем по нужному чекбоксу
        wait.until(ExpectedConditions.elementToBeClickable(checkboxLocator)).click();
    }

    public boolean isFilterSelected(String filterName) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath(String.format("//span[contains(@class,'fieldFilterEntity__entity-name') and text()='%s']", filterName))
            ));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private By launchById(String launchId, String launchName) {
        return By.xpath("//div[@data-id='" + launchId + "']//span[text()='" + launchName + "']");
    }

}
