package ru.vovandiya.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.vovandiya.pages.BasePage;

import java.util.List;

public class CatalogPage extends BasePage {
    private static final By BOOKS = By.cssSelector(".product_pod h3 a");
    private static final By CATEGORY = By.cssSelector(".page-header h1");
    private static final By CURRENT = By.cssSelector(".pager .current");
    private static final By NEXT = By.cssSelector(".next a");
    private static final By PREVIOUS = By.cssSelector(".previous a");

    public CatalogPage(WebDriver driver) {
        super(driver, 10);
    }

    public String category() {
        return visible(CATEGORY).getText();
    }

    public List<String> titles() {
        visible(BOOKS);
        return driver.findElements(BOOKS).stream().map(book -> book.getDomAttribute("title")).toList();
    }

    public CatalogPage selectCategory(String name) {
        click(By.linkText(name));
        return this;
    }

    public String position() {
        return visible(CURRENT).getText();
    }

    public CatalogPage next() {
        click(NEXT);
        return this;
    }

    public CatalogPage previous() {
        click(PREVIOUS);
        return this;
    }

    public BookPage openFirstBook() {
        click(BOOKS);
        return new BookPage(driver);
    }
}
