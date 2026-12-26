package ru.vovandiya.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.vovandiya.pages.BasePage;

public class BookPage extends BasePage {
    private static final By TITLE = By.cssSelector(".product_main h1");
    private static final By UPC = By.xpath("//th[.='UPC']/following-sibling::td");
    private static final By CATEGORY = By.cssSelector(".breadcrumb li:nth-child(3) a");

    public BookPage(WebDriver driver) {
        super(driver, 10);
    }

    public String title() {
        return visible(TITLE).getText();
    }

    public String upc() {
        return visible(UPC).getText();
    }

    public CatalogPage followCategory() {
        click(CATEGORY);
        return new CatalogPage(driver);
    }
}
