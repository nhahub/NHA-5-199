package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FeaturePage {
    public static final String URL = "https://www.opencart.com/index.php?route=cms/feature";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public FeaturePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cms-feature")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#cms-feature > .page-header h1")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageHeading() {
        return driver.findElement(By.cssSelector("#cms-feature > .page-header h1"))
                .getText().trim();
    }

    public String getIntroduction() {
        return driver.findElement(By.cssSelector("#cms-feature > .page-header p"))
                .getText().trim();
    }

    public List<String> getTabLabels() {
        return driver.findElements(By.cssSelector("#cms-feature .nav-tabs a"))
                .stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public String getActiveTabId() {
        return driver.findElement(By.cssSelector("#cms-feature .tab-pane.active")).getAttribute("id");
    }

    public String getActiveTabHeading() {
        return driver.findElement(By.cssSelector("#cms-feature .tab-pane.active h1"))
                .getText().trim();
    }

    public List<String> getHeadingsInTab(String tabId, String headingSelector) {
        return driver.findElements(By.cssSelector("#" + tabId + " " + headingSelector))
                .stream()
                .map(element -> element.getAttribute("textContent"))
                .map(String::trim)
                .toList();
    }

    public boolean hasNavigationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#navbar-collapse-header a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase(label)
                        && link.getAttribute("href").endsWith(href));
    }

    public boolean hasTabLink(String label, String href) {
        return driver.findElements(By.cssSelector("#cms-feature .nav-tabs a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase(label)
                        && link.getAttribute("href").endsWith(href));
    }

    public void selectTab(String label) {
        WebElement tab = driver.findElements(By.cssSelector("#cms-feature .nav-tabs a"))
                .stream()
                .filter(link -> link.getText().trim().equalsIgnoreCase(label))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Feature tab not found: " + label));
        tab.click();
        wait.until(ExpectedConditions.attributeContains(
                By.cssSelector("#cms-feature .tab-pane.active"), "id", getTabId(label)));
    }

    public boolean hasVisibleDownloadLink() {
        return driver.findElements(By.cssSelector("#tab-unlimited a[href*='route=cms/download']"))
                .stream()
                .anyMatch(link -> link.isDisplayed()
                        && link.getText().trim().equalsIgnoreCase("Download Now"));
    }

    private String getTabId(String label) {
        return switch (label.toLowerCase()) {
            case "admin" -> "tab-admin";
            case "unlimited everything" -> "tab-unlimited";
            case "customer" -> "tab-customer";
            case "shipping, payments and reports" -> "tab-shipping";
            case "extensions" -> "tab-extension";
            case "mobile & seo" -> "tab-mobile";
            case "developer" -> "tab-developer";
            default -> throw new IllegalArgumentException("Feature tab not found: " + label);
        };
    }
}
