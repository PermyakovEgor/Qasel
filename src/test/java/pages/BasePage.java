package pages;

import com.codeborne.selenide.Configuration;

public class BasePage {

    public final String BASE_URL = "https://app.qase.io";

    public BasePage() {
        Configuration.baseUrl = BASE_URL;
    }
}
