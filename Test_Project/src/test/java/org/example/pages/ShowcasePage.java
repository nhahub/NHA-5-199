package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShowcasePage {
    public static final String URL = "https://www.opencart.com/index.php?route=cms/showcase";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ShowcasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cms-showcase")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#cms-showcase .page-header h1")));
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("#cms-showcase .showcase-link")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getHeading() {
        return driver.findElement(By.cssSelector("#cms-showcase .page-header h1"))
                .getText().trim();
    }

    public String getSubheading() {
        return driver.findElement(By.cssSelector("#cms-showcase .page-header h2"))
                .getText().trim();
    }

    public int getStoryCount() {
        return driver.findElements(By.cssSelector("#carousel-show-case .carousel-inner > .item"))
                .size();
    }

    public int getStoryIndicatorCount() {
        return driver.findElements(By.cssSelector("#carousel-show-case .carousel-indicators li"))
                .size();
    }

    public String getActiveStoryQuote() {
        return driver.findElement(By.cssSelector(
                "#carousel-show-case .carousel-inner > .item.active .showcase-story-about h4"))
                .getText().trim();
    }

    public boolean activeStoryHasVisitWebsiteLink() {
        return driver.findElements(By.cssSelector(
                        "#carousel-show-case .carousel-inner > .item.active "
                                + ".showcase-story-link a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase("Visit Website")
                        && link.getAttribute("href").startsWith("https://"));
    }

    public List<String> getCategoryLabels() {
        return driver.findElements(By.cssSelector("#cms-showcase .nav-tabs a"))
                .stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public int getStoreCardCount() {
        return driver.findElements(By.cssSelector("#cms-showcase .showcase-link"))
                .size();
    }

    public boolean hasValidStoreCards() {
        List<WebElement> cards = driver.findElements(By.cssSelector("#cms-showcase .showcase-link"));
        return !cards.isEmpty() && cards.stream().allMatch(card -> {
            List<WebElement> links = card.findElements(By.cssSelector("a[href]"));
            List<WebElement> images = card.findElements(By.cssSelector("img"));
            WebElement parent = card.findElement(By.xpath("./following-sibling::h4[1]"));
            return !parent.getText().trim().isEmpty()
                    && !links.isEmpty()
                    && links.stream().allMatch(link ->
                            "_blank".equals(link.getAttribute("target"))
                                    && (link.getAttribute("href").startsWith("https://")
                                            || link.getAttribute("href").startsWith("http://")))
                    && !images.isEmpty()
                    && !images.get(0).getAttribute("src").isBlank();
        });
    }

    public boolean hasCategoryLink(String label, String href) {
        return driver.findElements(By.cssSelector("#cms-showcase .nav-tabs a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase(label)
                        && href.equals(link.getAttribute("href")));
    }

    public boolean hasNavigationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#navbar-collapse-header a"))
                .stream()
                .anyMatch(link -> link.getAttribute("textContent").trim().equalsIgnoreCase(label)
                        && href.equals(link.getAttribute("href")));
    }
}
