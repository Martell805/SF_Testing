package ru.vovandiya.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.*;
import ru.vovandiya.pages.mobile.ExplorePage;
import ru.vovandiya.pages.mobile.SearchPage;
import ru.vovandiya.pages.mobile.WelcomePage;

import java.net.URI;
import java.net.MalformedURLException;
import java.time.Duration;

import static org.testng.Assert.*;

public class WikipediaTest {
    private AndroidDriver driver;

    @BeforeMethod
    public void startWikipedia() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android")
                .setAppPackage("org.wikipedia")
                .setAppActivity("org.wikipedia.main.MainActivity")
                .setAppWaitActivity("org.wikipedia.*")
                .setAppWaitDuration(Duration.ofSeconds(120))
                .setAdbExecTimeout(Duration.ofSeconds(120))
                .setUiautomator2ServerInstallTimeout(Duration.ofSeconds(180))
                .setUiautomator2ServerLaunchTimeout(Duration.ofSeconds(180))
                .setNewCommandTimeout(Duration.ofSeconds(180));
        String udid = System.getProperty("mobile.udid");
        if (udid != null) {
            options.setUdid(udid);
        }
        URI server = URI.create(System.getProperty("mobile.server", "http://127.0.0.1:4723"));
        driver = new AndroidDriver(server.toURL(), options);
    }

    @Test
    public void skipWelcomeOpensExplore() {
        ExplorePage explore = new WelcomePage(driver).skip();
        assertTrue(explore.searchAvailable(), "Search must be enabled on Explore");
    }

    private SearchPage openSearch() {
        return new WelcomePage(driver).skip().openSearch();
    }

    @Test
    public void clearRestoresEmptySearch() {
        SearchPage search = openSearch();
        String hint = search.query();
        search.enter("Mars");
        assertEquals(search.query(), "Mars");
        assertEquals(search.clear().query(), hint);
    }

    @Test
    public void searchLanguageMatchesDevice() {
        assertEquals(openSearch().openLanguages().primaryLanguage(), "English");
    }

    @Test
    public void searchReturnsMatchingArticle() {
        assertEquals(openSearch().enter("Mount Everest").firstResult(), "Mount Everest");
    }

    @AfterMethod(alwaysRun = true)
    public void stopWikipedia() {
        if (driver != null) {
            driver.quit();
        }
    }
}
