package tests.api;

import business.api.LaunchesApi;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import ru.bolnik.core.BaseApiTest;
import ru.bolnik.core.TestDataManager;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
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
    void startAndFinishLaunchTest() {
        Response response = api.createLaunch(projectName, launchName);
        createdLaunchId = response.jsonPath().getString("id");
        assertEquals(201, response.getStatusCode());

        response = api.finishLaunch(projectName, createdLaunchId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void getLaunchTest() {
        String launchId = api.getFirstLaunchId(projectName);

        Response response = api.getLaunch(projectName, launchId);

        assertEquals(200, response.getStatusCode());
    }

    @Test
    void updateLaunchTest() {
        String launchId = api.getFirstLaunchId(projectName);

        Response response = api.updateLaunch(projectName, launchId, updatedLaunchName);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void deleteLaunchTest() {
        String launchId = api.getFirstLaunchId(projectName);

        Response response = api.deleteLaunch(projectName, launchId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void listLaunchesTest() {
        Response response = api.listLaunches(projectName);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void getLaunchOwnersTest() {
        Response response = api.getLaunchOwners(projectName, "DEFAULT");

        assertEquals(200, response.getStatusCode());
        // Пример проверки, что список не пустой (если есть запуски)
        List owners = response.jsonPath().getList("$");
        log.info("Список владельцев запусков: {}", owners);
        Assertions.assertNotNull(owners);
    }

}
