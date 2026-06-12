package adapters;

import io.restassured.module.jsv.JsonSchemaValidator;
import models.CreateProjectRq;
import models.CreateProjectRs;
import models.GetProjectRs;

import static io.restassured.RestAssured.given;

public class ProjectAdapter extends BaseAdapter{

    public static CreateProjectRs createProject(CreateProjectRq projectRq) {
        return given()
                .spec(spec)
                .body(gson.toJson(projectRq))
                .log().all()
                .when()
                .post("/project")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/createProjectSchema.json"))
                .log().all()
                .spec(ok200)
                .extract()
                .as(CreateProjectRs.class);
    }

    public static GetProjectRs getProject(String code) {
        return given()
                .spec(spec)
                .pathParam("code", code)
                .log().all()
                .when()
                .get("/project/{code}")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/getProjectSchema.json"))
                .log().all()
                .spec(ok200)
                .extract()
                .as(GetProjectRs.class);
    }

    public static void deleteProject(String code) {
        given()
                .spec(spec)
                .pathParam("code", code)
                .log().all()
                .when()
                .delete("/project/{code}")
                .then()
                .log().all()
                .spec(ok200);
    }
}
