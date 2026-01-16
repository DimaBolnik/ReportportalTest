package tests.api;

import business.api.LaunchesApi;
import io.restassured.response.Response;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import ru.bolnik.core.BaseApiTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LaunchesApiTests extends BaseApiTest {

    private final String projectName = "default_personal";

    private static String launchId;


    @Test
    @Order(1)
    void startLaunchTest() {
        LaunchesApi api = new LaunchesApi(apiToken);

        Response createResponse = api.createLaunch(projectName, "API Launch Test");
        launchId = createResponse.jsonPath().getString("id");

        assertEquals(201, createResponse.getStatusCode());
    }

    @Test
    @Order(2)
    void finishLaunchTest() {
        LaunchesApi api = new LaunchesApi(apiToken);

        Response response = api.finishLaunch(projectName, launchId);

        assertEquals(200, response.getStatusCode());
    }

    @Test
    void getLaunchTest() {
        LaunchesApi api = new LaunchesApi(apiToken);
        String launchId = "8";
        Response response = api.getLaunch(projectName, launchId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void updateLaunchTest() {
        LaunchesApi api = new LaunchesApi(apiToken);
        String launchId = "8";
        Response response = api.updateLaunch(projectName, launchId, "Updated Launch Name");
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void deleteLaunchTest() {
        LaunchesApi api = new LaunchesApi(apiToken);
        String launchId = "7";
        Response response = api.deleteLaunch(projectName, launchId);
        assertEquals(200, response.getStatusCode());
    }

    @Test
    void listLaunchesTest() {
        LaunchesApi api = new LaunchesApi(apiToken);
        Response response = api.listLaunches(projectName);
        assertEquals(200, response.getStatusCode());
        assertTrue(response.jsonPath().getList("content").size() >= 0);
    }


}
