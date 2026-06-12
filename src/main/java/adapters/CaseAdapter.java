package adapters;

import io.restassured.module.jsv.JsonSchemaValidator;
import models.CreateTestCaseRq;
import models.CreateTestCaseRs;

import static io.restassured.RestAssured.given;

public class CaseAdapter extends BaseAdapter{

    public static CreateTestCaseRs createTestCase(CreateTestCaseRq testCaseRequest, String code,
                                                      int expectedStatus) {
        return given()
                .spec(spec)
                .pathParam("code", code)
                .body(gson.toJson(testCaseRequest))
                .log().all()
                .when()
                .post("/case/{code}")
                .then()
                .body(JsonSchemaValidator.
                        matchesJsonSchemaInClasspath("schema/createTCSchemaRs.json"))
                .log().all()
                .spec(ok200)
                .extract()
                .as(CreateTestCaseRs.class);
        }
}
