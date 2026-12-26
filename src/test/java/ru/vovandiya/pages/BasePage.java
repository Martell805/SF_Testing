package ru.vovandiya.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver, long seconds) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    protected WebElement visible(By locator) {
        return wait.until(visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(elementToBeClickable(locator)).click();
    }
}
