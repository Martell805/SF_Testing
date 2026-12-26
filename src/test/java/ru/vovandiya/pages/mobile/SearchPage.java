package ru.vovandiya.pages.mobile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchPage extends WikiPage {
    private static final By QUERY = id("search_src_text");
    private static final By CLEAR = id("search_close_btn");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public SearchPage enter(String text) {
        visible(QUERY).sendKeys(text);
        wait.until(ExpectedConditions.textToBe(QUERY, text));
        return this;
    }

    public String query() {
        return visible(QUERY).getText();
    }

    public SearchPage clear() {
        String previous = query();
        click(CLEAR);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(CLEAR));
        wait.until(ExpectedConditions.not(ExpectedConditions.textToBe(QUERY, previous)));
        return this;
    }

    public LanguagesPage openLanguages() {
        click(id("search_lang_button"));
        return new LanguagesPage(driver);
    }

    public String firstResult() {
        return visible(id("page_list_item_title")).getText();
    }
}
