package business.api;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class LaunchesApi {

    private final String apiToken;

    public LaunchesApi(String apiToken) {
        this.apiToken = apiToken;
    }

    // Create launch
    public Response createLaunch(String projectName, String launchName) {
        String body = """
        {
          "name": "%s",
          "startTime": "%s"
        }
        """.formatted(
                launchName,
                java.time.Instant.now().toString()
        );

        return given()
                .header("Authorization", "Bearer " + apiToken)
                .contentType("application/json")
                .body(body)
                .post("/" + projectName + "/launch");
    }

    // Get launch by ID
    public Response getLaunch(String projectName, String launchId) {
        return given()
                .header("Authorization", "Bearer " + apiToken)
                .get("/" + projectName + "/launch/" + launchId);
    }

    // Update launch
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

    // Delete launch
    public Response deleteLaunch(String projectName, String launchId) {
        return given()
                .header("Authorization", "Bearer " + apiToken)
                .delete("/" + projectName + "/launch/" + launchId);
    }

    // List launches
    public Response listLaunches(String projectName) {
        return given()
                .header("Authorization", "Bearer " + apiToken)
                .get("/" + projectName + "/launch");
    }

    public Response finishLaunch(String projectName, String launchId) {
        String body = """
    {
      "endTime": "%s",
      "status": "PASSED"
    }
    """.formatted(java.time.Instant.now().toString());

        return given()
                .header("Authorization", "Bearer " + apiToken)
                .contentType("application/json")
                .body(body)
                .put("/" + projectName + "/launch/" + launchId + "/finish");
    }


}
