package ru.vovandiya.pages.mobile;

import org.openqa.selenium.WebDriver;

public class LanguagesPage extends WikiPage {
    public LanguagesPage(WebDriver driver) {
        super(driver);
    }

    public String primaryLanguage() {
        return visible(id("wiki_language_title")).getText();
    }
}
