package tests.api;

import business.api.LaunchesApi;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import ru.bolnik.core.BaseApiTest;
import ru.bolnik.core.TestDataManager;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LaunchesApiTests extends BaseApiTest {

    private final String projectName = TestDataManager.get("project.name");
    private final String existingLaunchId = TestDataManager.get("launch.checkingId");
    private final String deleteLaunchId = TestDataManager.get("launch.deleteId");
    private final String launchName = TestDataManager.get("launch.name");
    private final String updatedLaunchName = TestDataManager.get("launch.updatedName");

    private static String createdLaunchId;


    private LaunchesApi api;


    @BeforeEach
     void beforeEach() {
        api = new LaunchesApi(apiToken);
    }


    @Test
    @Order(1)
    void startLaunchTest() {
        Response response = api.createLaunch(projectName, launchName);
        createdLaunchId = response.jsonPath().getString("id");
        assertEquals(201, response.getStatusCode());
    }

    @Test
    @Order(2)
    void finishLaunchTest() {
        Response response = api.finishLaunch(projectName, createdLaunchId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void getLaunchTest() {
        Response response = api.getLaunch(projectName, existingLaunchId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void updateLaunchTest() {
        Response response = api.updateLaunch(projectName, existingLaunchId, updatedLaunchName);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void deleteLaunchTest() {
        Response response = api.deleteLaunch(projectName, deleteLaunchId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void listLaunchesTest() {
        Response response = api.listLaunches(projectName);
        assertEquals(200, response.getStatusCode());
    }
}
