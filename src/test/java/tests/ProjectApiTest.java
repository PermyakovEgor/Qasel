package tests;

import adapters.ProjectAdapter;
import models.*;
import org.junit.jupiter.api.Test;

import static adapters.CaseAdapter.createTestCase;
import static adapters.ProjectAdapter.createProject;
import static adapters.ProjectAdapter.getProject;
import static org.junit.jupiter.api.Assertions.*;

public class ProjectApiTest {

    CreateTestCaseRq rqCase = CreateTestCaseRq.builder()
            .stepsType("classic")
            .description("description")
            .preconditions("preconditions")
            .postconditions("postconditions")
            .title("title")
            .severity(1)
            .priority(1)
            .behavior(3)
            .type(2)
            .layer(3)
            .isFlaky(0)
            .automation(1)
            .status(1)
            .createdAt("12.06.2026")
            .updatedAt("12.06.2026")
            .build();

    CreateProjectRq rq = CreateProjectRq.builder()
            .title("EgorTest1")
            .code("qaselEgor")
            .description("test")
            .access("test")
            .group("all")
            .build();

    @Test
    public void checkProjectCRUD() {
        //Создание
        CreateProjectRs rs = createProject(rq);
        assertTrue(rs.status);
        assertEquals("qaselEgor", rs.result.code);
        //Проверка созданного проекта
        GetProjectRs getProject = getProject(rq.getCode());
        assertTrue(getProject.status);
        assertEquals(rq.getCode(), getProject.result.code);
        //Удаление
        ProjectAdapter.deleteProject(rq.getCode());
        assertTrue(rs.status);
        //Проверка удаления проекта
        GetProjectRs getDeleteProject = getProject(rq.getCode());
        assertEquals(getDeleteProject.status, 404);
    }

    @Test
    public void checkCreateTestCase() {
        //создание тест-кейса
        CreateTestCaseRs response = createTestCase(rqCase, rq.getCode(), 200);
        assertTrue(response.status);
    }
}
