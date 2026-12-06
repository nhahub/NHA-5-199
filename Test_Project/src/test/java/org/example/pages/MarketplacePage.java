package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MarketplacePage {
    public static final String URL =
            "https://www.opencart.com/index.php?route=marketplace/extension";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public MarketplacePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("marketplace-extension")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("extension-list")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageHeading() {
        return driver.findElement(By.cssSelector("#marketplace-extension > .page-header h1"))
                .getText().trim();
    }

    public String getIntroduction() {
        return driver.findElement(By.cssSelector("#marketplace-extension > .page-header p"))
                .getText().trim();
    }

    public boolean hasSearchControl() {
        return driver.findElement(By.cssSelector("#extension-search input[name='filter_search']"))
                .isDisplayed()
                && driver.findElement(By.id("button-search")).isDisplayed();
    }

    public List<String> getCategoryLabels() {
        return driver.findElements(By.cssSelector("#extension-category li a"))
                .stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public boolean hasLicenseFilter(String label, String expectedHref) {
        return driver.findElements(By.cssSelector("#marketplace-extension .btn-group a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase(label)
                        && expectedHref.equals(link.getAttribute("href")));
    }

    public List<String> getSortOptions() {
        return driver.findElements(By.cssSelector("#input-sort option"))
                .stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public List<String> getVersionOptions() {
        return driver.findElements(By.cssSelector("#extension-opencart-version select option"))
                .stream()
                .map(element -> element.getText().trim())
                .filter(label -> !label.isBlank())
                .toList();
    }

    public int getExtensionCardCount() {
        return driver.findElements(By.cssSelector("#extension-list .extension-name")).size();
    }

    public boolean hasValidExtensionCards() {
        List<org.openqa.selenium.WebElement> cards =
                driver.findElements(By.cssSelector("#extension-list .extension-name"));
        return !cards.isEmpty() && cards.stream().allMatch(card -> {
            List<org.openqa.selenium.WebElement> links = card.findElements(By.cssSelector("p a"));
            List<org.openqa.selenium.WebElement> prices = card.findElements(By.cssSelector("p span"));
            return !links.isEmpty()
                    && !links.get(0).getText().trim().isEmpty()
                    && links.get(0).getAttribute("href").contains("route=marketplace/extension/info")
                    && !prices.isEmpty()
                    && !prices.get(0).getText().trim().isEmpty();
        });
    }

    public boolean hasNavigationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#navbar-collapse-header a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase(label)
                        && href.equals(link.getAttribute("href")));
    }
}
