package business.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.Instant;

import static io.restassured.RestAssured.given;

public class LaunchesApi {

    private static final Logger log = LogManager.getLogger(LaunchesApi.class);
    private final String apiToken;

    public LaunchesApi(String apiToken) {
        this.apiToken = apiToken;
        log.info("LaunchesApi инициализирован");
    }

    @Step("Создать запуск: project={projectName}, name={launchName}")
    public Response createLaunch(String projectName, String launchName) {
        log.info("Создаём запуск: project={}, name={}", projectName, launchName);

        String body = """
        {
          "name": "%s",
          "startTime": "%s"
        }
        """.formatted(launchName, Instant.now().toString());

        return given()
                .header("Authorization", "Bearer " + apiToken)
                .contentType("application/json")
                .body(body)
                .post("/" + projectName + "/launch");
    }

    @Step("Получить запуск по id={launchId}")
    public Response getLaunch(String projectName, String launchId) {
        return given()
                .header("Authorization", "Bearer " + apiToken)
                .get("/" + projectName + "/launch/" + launchId);
    }

    @Step("Обновить запуск: id={launchId}")
    public Response updateLaunch(String projectName, String launchId, String description) {
        return given()
                .header("Authorization", "Bearer " + apiToken)
                .contentType("application/json")
                .body("""
                {
                  "description": "%s"
                }
                """.formatted(description))
                .put("/" + projectName + "/launch/" + launchId + "/update");
    }

    @Step("Удалить запуск: id={launchId}")
    public Response deleteLaunch(String projectName, String launchId) {
        return given()
                .header("Authorization", "Bearer " + apiToken)
                .delete("/" + projectName + "/launch/" + launchId);
    }

    @Step("Получить список запусков проекта {projectName}")
    public Response listLaunches(String projectName) {
        return given()
                .header("Authorization", "Bearer " + apiToken)
                .get("/" + projectName + "/launch");
    }

    @Step("Завершить запуск: id={launchId}")
    public Response finishLaunch(String projectName, String launchId) {
        String body = """
        {
          "endTime": "%s",
          "status": "PASSED"
        }
        """.formatted(Instant.now().toString());

        return given()
                .header("Authorization", "Bearer " + apiToken)
                .contentType("application/json")
                .body(body)
                .put("/" + projectName + "/launch/" + launchId + "/finish");
    }

    @Step("Получить владельцев запусков проекта {projectName}")
    public Response getLaunchOwners(String projectName, String mode) {
        return given()
                .header("Authorization", "Bearer " + apiToken)
                .queryParam("filter.cnt.user", mode)
                .get("/" + projectName + "/launch/owners");
    }

    @Step("Получить id первого запуска проекта {projectName}")
    public String getFirstLaunchId(String projectName) {
        Response response = listLaunches(projectName);
        response.then().statusCode(200);
        return response.jsonPath().getString("content[0].id");
    }
}
