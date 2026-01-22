package business.api;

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

    // Создание запуска
    public Response createLaunch(String projectName, String launchName) {
        log.info("Создаём запуск: project={}, name={}", projectName, launchName);

        String body = """
        {
          "name": "%s",
          "startTime": "%s"
        }
        """.formatted(
                launchName,
                Instant.now().toString()
        );

        Response response = given()
                .header("Authorization", "Bearer " + apiToken)
                .contentType("application/json")
                .body(body)
                .post("/" + projectName + "/launch");

        log.info("Запуск создан, status={}, id={}",
                response.getStatusCode(),
                response.jsonPath().getString("id"));

        return response;
    }

    // Получение запуска по id
    public Response getLaunch(String projectName, String launchId) {
        log.info("Получаем запуск: project={}, launchId={}", projectName, launchId);

        Response response = given()
                .header("Authorization", "Bearer " + apiToken)
                .get("/" + projectName + "/launch/" + launchId);

        log.info("Ответ getLaunch: status={}", response.getStatusCode());
        return response;
    }

    // Обновление описания запуска
    public Response updateLaunch(String projectName, String launchId, String description) {
        log.info("Обновляем запуск: id={}, description={}", launchId, description);

        Response response = given()
                .header("Authorization", "Bearer " + apiToken)
                .contentType("application/json")
                .body("""
                {
                  "description": "%s"
                }
                """.formatted(description))
                .put("/" + projectName + "/launch/" + launchId + "/update");

        log.info("Ответ updateLaunch: status={}", response.getStatusCode());
        return response;
    }

    // Удаление запуска
    public Response deleteLaunch(String projectName, String launchId) {
        log.info("Удаляем запуск: id={}", launchId);

        Response response = given()
                .header("Authorization", "Bearer " + apiToken)
                .delete("/" + projectName + "/launch/" + launchId);

        log.info("Ответ deleteLaunch: status={}", response.getStatusCode());
        return response;
    }

    // Получение списка запусков
    public Response listLaunches(String projectName) {
        log.info("Получаем список запусков: project={}", projectName);

        Response response = given()
                .header("Authorization", "Bearer " + apiToken)
                .get("/" + projectName + "/launch");

        log.info("Ответ listLaunches: status={}", response.getStatusCode());
        return response;
    }

    // Завершение запуска
    public Response finishLaunch(String projectName, String launchId) {
        log.info("Завершаем запуск: id={}", launchId);

        String body = """
        {
          "endTime": "%s",
          "status": "PASSED"
        }
        """.formatted(Instant.now().toString());

        Response response = given()
                .header("Authorization", "Bearer " + apiToken)
                .contentType("application/json")
                .body(body)
                .put("/" + projectName + "/launch/" + launchId + "/finish");

        log.info("Ответ finishLaunch: status={}", response.getStatusCode());
        return response;
    }

    // Получение всех уникальных владельцев запусков проекта
    public Response getLaunchOwners(String projectName, String mode) {
        log.info("Получаем список владельцев запусков проекта: project={}, mode={}", projectName, mode);

        Response response = given()
                .header("Authorization", "Bearer " + apiToken)
                .queryParam("filter.cnt.user", mode) // передаём mode, по умолчанию "DEFAULT"
                .get("/" + projectName + "/launch/owners");

        log.info("Ответ getLaunchOwners: status={}, body={}", response.getStatusCode(), response.asString());
        return response;
    }


    public String getFirstLaunchId(String projectName) {
        log.info("Получаем id первого запуска");

        Response response = listLaunches(projectName);
        response.then().statusCode(200);

        return response.jsonPath().getString("content[0].id");
    }

}
