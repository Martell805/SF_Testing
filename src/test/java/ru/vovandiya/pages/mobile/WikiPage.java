package ru.vovandiya.pages.mobile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.vovandiya.pages.BasePage;

abstract class WikiPage extends BasePage {
    WikiPage(WebDriver driver) {
        super(driver, Long.getLong("mobile.timeout", 30));
    }

    protected static By id(String name) {
        return By.id("org.wikipedia:id/" + name);
    }
}
