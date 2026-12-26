package ru.vovandiya.pages.mobile;

import org.openqa.selenium.WebDriver;

public class ExplorePage extends WikiPage {
    public ExplorePage(WebDriver driver) {
        super(driver);
    }

    public boolean searchAvailable() {
        return visible(id("search_container")).isEnabled();
    }

    public SearchPage openSearch() {
        click(id("search_container"));
        return new SearchPage(driver);
    }
}
