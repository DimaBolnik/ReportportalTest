package business.pages;

import business.enums.LaunchFilterField;
import business.enums.SortOption;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import ru.bolnik.core.BasePage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Selenide.$;
import static io.qameta.allure.Allure.step;

public class LaunchesPage extends BasePage {

    private final SelenideElement logView =
            $(By.xpath("//div[contains(@class,'viewTabs__view-tabs')]/child::a[text()='Log view']"));

    private final SelenideElement addFilterButton =
            $(By.xpath("//span[text()='Add filter']/ancestor::button"));

    private final SelenideElement sortDropdownArrow =
            $(By.xpath("//span[contains(@class, 'inputDropdownSorting__arrow')]"));

    private final SelenideElement sortValue =
            $(By.xpath("//span[contains(@class, 'inputDropdownSorting__value')]"));

    private final SelenideElement nameInputLaunchName =
            $(By.cssSelector("input[placeholder='Enter name']"));

    private final SelenideElement clearButtonLaunchName =
            $(By.xpath("//i[contains(@class, 'inputConditional__clear')]"));

    private final SelenideElement moreButton =
            $(By.xpath("//div[contains(@class, 'entitiesSelector__toggler') and normalize-space(text())='More']"));

    private final SelenideElement firstLaunchRow =
            $(By.xpath("//div[contains(@class, 'gridHeader')]/following-sibling::*[@data-id]"));

    public LaunchesPage() {
        super();
        log.info("Создан Page Object LaunchesPage");
    }

    @Step("Клик по запуску с ID {launchId} и именем '{launchName}'")
    public void clickSpecificLaunch(String launchId, String launchName) {
        step("Ожидание видимости и клик по запуску", () -> {
            launchById(launchId, launchName).shouldBe(visible).click();
        });
    }

    @Step("Клик по кнопке 'Log view'")
    public void clickLogView() {
        step("Ожидание кликабельности и нажатие кнопки 'Log view'", () -> {
            logView.shouldBe(clickable).click();
        });
    }

    @Step("Клик по кнопке 'Add filter'")
    public void clickAddFilter() {
        step("Ожидание кликабельности и нажатие кнопки 'Add filter'", () -> {
            addFilterButton.shouldBe(clickable).click();
        });
    }

    @Step("Выбор сортировки: {option}")
    public void selectSortBy(SortOption option) {
        step("Открытие выпадающего списка сортировки", () -> {
            sortDropdownArrow.shouldBe(clickable).click();
        });
        step("Выбор опции: " + option.getText(), () -> {
            $(By.xpath("//div[text()='" + option.getText() + "']")).shouldBe(clickable).click();
        });
    }

    @Step("Получение текущей выбранной сортировки")
    public String getSelectedSortValue() {
        return step("Получение текста выбранной сортировки", () -> {
            return sortValue.shouldBe(visible).getText();
        });
    }

    @Step("Ввод имени запуска: '{name}'")
    public void enterLaunchName(String name) {
        step("Очистка поля ввода", () -> {
            clearButtonLaunchName.shouldBe(clickable).click();
        });
        step("Ввод имени: " + name, () -> {
            nameInputLaunchName.shouldBe(visible).setValue(name);
        });
    }

    // Внутренний метод — не шаг
    private SelenideElement launchByName(String name) {
        return $(By.xpath("//a[contains(@class,'itemInfo__name-link')]//span[text()='" + name + "']"));
    }

    @Step("Проверка, что запуск с именем '{name}' отображается на странице")
    public boolean isLaunchWithNameDisplayed(String name) {
        return step("Проверка видимости запуска с именем: " + name, () -> {
            try {
                launchByName(name).shouldBe(visible);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    @Step("Открыть 'More' и выбрать фильтр: '{field}'")
    public void openMoreAndSelectField(LaunchFilterField field) {
        step("Открытие меню 'More'", () -> {
            moreButton.shouldBe(clickable).click();
        });
        step("Выбор фильтра: " + field.getDisplayName(), () -> {
            $(By.xpath(
                    "//label[contains(@class,'inputCheckbox__input-checkbox')]//span[text()='"
                    + field.getDisplayName() + "']"))
                    .shouldBe(clickable)
                    .click();
        });
    }

    @Step("Проверка, что фильтр '{filterName}' активен")
    public boolean isFilterSelected(String filterName) {
        return step("Проверка активности фильтра: " + filterName, () -> {
            try {
                $(By.xpath(
                        "//span[contains(@class,'fieldFilterEntity__entity-name') and text()='" + filterName + "']"))
                        .shouldBe(visible);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    // Внутренний метод — не шаг
    private SelenideElement launchById(String launchId, String launchName) {
        return $(By.xpath("//div[@data-id='" + launchId + "']//span[text()='" + launchName + "']"));
    }

    @Step("Получить ID первого запуска в списке")
    public String getFirstLaunchId() {
        return step("Получение атрибута 'data-id' первой строки", () -> {
            return firstLaunchRow.shouldBe(visible).getAttribute("data-id");
        });
    }

    @Step("Получить имя первого запуска в списке")
    public String getFirstLaunchName() {
        return step("Получение имени первого запуска", () -> {
            return firstLaunchRow
                    .$(By.xpath(".//a[contains(@class,'itemInfo__name-link')]//span"))
                    .shouldBe(visible)
                    .getText();
        });
    }
}