package ru.vovandiya.pages.mobile;

import org.openqa.selenium.WebDriver;

public class WelcomePage extends WikiPage {
    public WelcomePage(WebDriver driver) {
        super(driver);
    }

    public ExplorePage skip() {
        click(id("fragment_onboarding_skip_button"));
        return new ExplorePage(driver);
    }
}
