package ru.vovandiya.tests.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;
import ru.vovandiya.pages.web.BookPage;
import ru.vovandiya.pages.web.CatalogPage;

import static org.testng.Assert.*;

public class CatalogTest {
    private WebDriver driver;
    private CatalogPage catalog;

    @BeforeClass
    public void startBrowser() {
        ChromeOptions options = new ChromeOptions().addArguments("--window-size=1440,1000");
        if (Boolean.parseBoolean(System.getProperty("web.headless", "true"))) {
            options.addArguments("--headless=new");
        }
        options.setPageLoadStrategy(org.openqa.selenium.PageLoadStrategy.EAGER);
        driver = new ChromeDriver(options);
    }

    @BeforeMethod
    public void openCatalog() {
        driver.get(System.getProperty("web.url", "https://books.toscrape.com/"));
        catalog = new CatalogPage(driver);
    }

    @Test
    public void homeShowsTwentyDistinctBooks() {
        assertEquals(catalog.category(), "All products");
        var titles = catalog.titles();
        assertEquals(titles.size(), 20);
        assertEquals(titles.stream().distinct().count(), 20L);
    }

    @DataProvider
    public Object[][] categories() {
        return new Object[][] {
                {"Travel", 11, "It's Only the Himalayas"},
                {"Poetry", 19, "A Light in the Attic"}
        };
    }

    @Test(dataProvider = "categories")
    public void categoryFiltersBooks(String category, int count, String expectedBook) {
        catalog.selectCategory(category);
        assertEquals(catalog.category(), category);
        var titles = catalog.titles();
        assertEquals(titles.size(), count);
        assertTrue(titles.contains(expectedBook), "Missing " + expectedBook);
    }

    @Test
    public void nextPageLoadsDifferentBooks() {
        var first = catalog.titles();
        catalog.next();
        assertEquals(catalog.position(), "Page 2 of 50");
        assertTrue(java.util.Collections.disjoint(first, catalog.titles()), "Repeated books");
    }

    @Test
    public void previousRestoresOriginalOrder() {
        var first = catalog.titles();
        catalog.next();
        assertEquals(catalog.position(), "Page 2 of 50");
        catalog.previous();
        assertEquals(catalog.position(), "Page 1 of 50");
        assertEquals(catalog.titles(), first);
    }

    @Test
    public void bookDetailsIdentifySelectedProduct() {
        BookPage book = catalog.openFirstBook();
        assertEquals(book.title(), "A Light in the Attic");
        assertEquals(book.upc(), "a897fe39b1053632");
    }

    @Test
    public void breadcrumbLeadsToBooksInSameCategory() {
        BookPage book = catalog.openFirstBook();
        String title = book.title();
        CatalogPage related = book.followCategory();
        assertEquals(related.category(), "Poetry");
        assertTrue(related.titles().contains(title), "Missing " + title);
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
