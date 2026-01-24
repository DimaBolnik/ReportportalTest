package tests.api;

import business.api.LaunchesApi;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ru.bolnik.core.BaseApiTest;
import ru.bolnik.core.TestDataManager;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Epic("API тесты Report Portal")
@Feature("Launches API")
@Owner("Bolnik")
@Tag("api")
public class LaunchesApiTests extends BaseApiTest {

    private final String projectName = TestDataManager.get("project.name");
    private final String launchName = TestDataManager.get("launch.name");
    private final String updatedLaunchName = TestDataManager.get("launch.updatedName");

    private static String createdLaunchId;

    private LaunchesApi api;

    @BeforeEach
     void beforeEach() {
        api = new LaunchesApi(apiToken);
    }

    @Test
    @Story("Создание и завершение запуска")
    @DisplayName("Создание и успешное завершение запуска")
    void startAndFinishLaunchTest() {
        Response response = api.createLaunch(projectName, launchName);
        createdLaunchId = response.jsonPath().getString("id");

        response = api.finishLaunch(projectName, createdLaunchId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    @Story("Получение запуска")
    @DisplayName("Получение запуска по id")
    void getLaunchTest() {
        String launchId = api.getFirstLaunchId(projectName);

        Response response = api.getLaunch(projectName, launchId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    @Story("Обновление запуска")
    @DisplayName("Обновление описания запуска")
    void updateLaunchTest() {
        String launchId = api.getFirstLaunchId(projectName);

        Response response = api.updateLaunch(projectName, launchId, updatedLaunchName);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    @Story("Удаление запуска")
    @DisplayName("Удаление запуска")
    void deleteLaunchTest() {
        String launchId = api.getFirstLaunchId(projectName);

        Response response = api.deleteLaunch(projectName, launchId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    @Story("Список запусков")
    @DisplayName("Получение списка запусков")
    void listLaunchesTest() {
        Response response = api.listLaunches(projectName);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    @Story("Владельцы запусков")
    @DisplayName("Получение списка владельцев запусков")
    void getLaunchOwnersTest() {
        Response response = api.getLaunchOwners(projectName, "DEFAULT");

        List<Object> owners = response.jsonPath().getList("$");
        assertNotNull(owners);
    }

}
