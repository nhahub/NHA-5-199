package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PartnerPage {
    public static final String URL = "https://www.opencart.com/index.php?route=support/partner";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public PartnerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("support-partner")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#support-partner > .page-header h1")));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("partner-list")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getHeading() {
        return driver.findElement(By.cssSelector("#support-partner > .page-header h1"))
                .getText().trim();
    }

    public String getSubheading() {
        return driver.findElement(By.cssSelector("#support-partner > .page-header p"))
                .getText().trim();
    }

    public List<String> getCountryOptions() {
        return driver.findElements(By.cssSelector("#partner-country select option"))
                .stream()
                .map(option -> option.getText().trim())
                .filter(country -> !country.isBlank())
                .toList();
    }

    public List<String> getFilterLabels(String filterName) {
        return driver.findElements(By.cssSelector(
                        "#partner-" + filterName + " input[type='radio']"))
                .stream()
                .map(input -> input.findElement(By.xpath("./ancestor::label"))
                        .getAttribute("textContent").trim())
                .toList();
    }

    public int getPartnerCardCount() {
        return driver.findElements(By.cssSelector("#support-partner #partner-list")).size();
    }

    public boolean hasValidPartnerCards() {
        List<WebElement> cards =
                driver.findElements(By.cssSelector("#support-partner #partner-list"));
        return !cards.isEmpty() && cards.stream().allMatch(card -> {
            List<WebElement> names = card.findElements(By.cssSelector(".media-body h4"));
            List<WebElement> countries = card.findElements(By.cssSelector(".media-body h6"));
            List<WebElement> links = card.findElements(By.cssSelector("a[href*='partner/info']"));
            return !names.isEmpty()
                    && !names.get(0).getText().trim().isEmpty()
                    && !countries.isEmpty()
                    && !countries.get(0).getText().trim().isEmpty()
                    && !links.isEmpty()
                    && links.get(0).getText().trim().equalsIgnoreCase("View Partner");
        });
    }

    public boolean hasApplyNowLink() {
        return driver.findElements(By.cssSelector("#support-partner a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase("Apply Now")
                        && "https://www.opencart.com/index.php?route=account/partner/add"
                                .equals(link.getAttribute("href")));
    }

    public boolean hasPaginationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#support-partner .pagination a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equals(label)
                        && href.equals(link.getAttribute("href")));
    }

    public boolean hasNavigationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#navbar-collapse-header a"))
                .stream()
                .anyMatch(link -> link.getAttribute("textContent").trim().equalsIgnoreCase(label)
                        && href.equals(link.getAttribute("href")));
    }
}
