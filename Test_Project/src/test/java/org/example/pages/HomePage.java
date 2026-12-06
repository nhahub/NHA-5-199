package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    public static final String URL = "https://www.opencart.com/index.php?route=common/home";
    private static final String DOWNLOAD_URL =
            "https://www.opencart.com/index.php?route=cms/download";
    private static final String DEMO_URL =
            "https://www.opencart.com/index.php?route=cms/demo";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("common-home")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#hero h1")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getHeroHeading() {
        return driver.findElement(By.cssSelector("#hero h1")).getText().trim();
    }

    public String getHeroSubtitle() {
        return driver.findElement(By.cssSelector("#hero > .container p")).getText().trim();
    }

    public boolean hasVisibleHeroLink(String text, String href) {
        return hasVisibleLink(By.cssSelector("#hero a"), text, href);
    }

    public boolean hasNavigationLink(String text, String href) {
        List<WebElement> links =
                driver.findElements(By.cssSelector("#navbar-collapse-header a"));
        return links.stream().anyMatch(link ->
                link.getText().trim().equalsIgnoreCase(text)
                        && href.equals(link.getAttribute("href")));
    }

    public List<String> getFeatureTitles() {
        return driver.findElements(By.cssSelector("#feature h4 div"))
                .stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public boolean isSectionVisible(String id) {
        return driver.findElement(By.id(id)).isDisplayed();
    }

    public String getSectionHeading(String id) {
        return driver.findElement(By.cssSelector("#" + id + " h2")).getText().trim();
    }

    public boolean hasVisibleSectionLink(String sectionId, String text, String href) {
        return hasVisibleLink(By.cssSelector("#" + sectionId + " a"), text, href);
    }

    public int getAwardImageCount() {
        return driver.findElements(By.cssSelector("#awards img[alt='Opencart Awards']")).size();
    }

    private boolean hasVisibleLink(By locator, String text, String href) {
        return driver.findElements(locator).stream().anyMatch(link ->
                link.isDisplayed()
                        && link.getText().trim().equalsIgnoreCase(text)
                        && href.equals(link.getAttribute("href")));
    }
}
