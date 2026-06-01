package pages;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class MainPage extends BasePage {

    private final String CREATE_PROJECT_BUTTON = "CreateNewProject";
    private final String PROJECT_NAME = "#project-name";
    private final String PROJECT_CODE = "#project-code";
    private final String ACTION_MENU_BUTTON = "button[aria-label='open action menu']";
    private final String REMOVE_BUTTON = "[data-testid=remove]";


    public MainPage createNewProject(String name, String code) {
        $(byText(CREATE_PROJECT_BUTTON)).click();
        sleep(2000);
        $(PROJECT_NAME).setValue(name);
        $(PROJECT_CODE).setValue(code);
        $(byText("Create project")).click();
        sleep(5000);
        return this;
    }



    public MainPage deleteProject(String projectName) {
        open("/projects");
        $(byText(projectName))
                .ancestor("tr")
                .find(ACTION_MENU_BUTTON)
                .click();
        $(REMOVE_BUTTON).click();
        sleep(2000);
        $x("//span[text()='Delete project']").click();
        return this;
    }
}
