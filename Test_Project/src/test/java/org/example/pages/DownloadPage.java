package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DownloadPage {
    public static final String URL =
            "https://www.opencart.com/index.php?route=cms/download";
    public static final String HISTORY_URL =
            "https://www.opencart.com/index.php?route=cms/download/history";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public DownloadPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cms-download")));
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("#cms-download a[title='Download OpenCart']")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getHostingDownloadHeading() {
        return driver.findElement(By.cssSelector(
                "#cms-download a[title='Download OpenCart']"))
                .findElement(By.xpath("./ancestor::div[contains(@class,'col-md-4')][1]"))
                .findElement(By.cssSelector("h4"))
                .getAttribute("textContent").trim();
    }

    public String getLatestVersionDetails() {
        return driver.findElement(By.cssSelector(
                "#cms-download a[title='Download OpenCart']"))
                .findElement(By.xpath("./ancestor::div[contains(@class,'col-md-4')][1]"))
                .getAttribute("textContent").trim();
    }

    public String getDownloadUrl() {
        return driver.findElement(By.cssSelector(
                "#cms-download a[title='Download OpenCart']"))
                .getAttribute("href");
    }

    public boolean hasReleaseHistoryLinks() {
        return hasHistoryLink("Release notes")
                && hasHistoryLink("previous releases");
    }

    public List<String> getInstallationSteps() {
        return driver.findElements(By.cssSelector("#steps > ul > li h4"))
                .stream()
                .map(element -> element.getAttribute("textContent").trim())
                .toList();
    }

    public boolean hasInstallationVideo() {
        return driver.findElements(By.cssSelector(
                "#steps .tutorial-video iframe[src*='youtube.com/embed/']")).size() == 1;
    }

    public int getSuggestedExtensionCount() {
        return driver.findElements(By.cssSelector("#extension-list .extension-name a")).size();
    }

    public boolean hasNavigationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#navbar-collapse-header a"))
                .stream()
                .anyMatch(link -> link.getAttribute("textContent").trim()
                        .equalsIgnoreCase(label)
                        && href.equals(link.getAttribute("href")));
    }

    private boolean hasHistoryLink(String label) {
        return driver.findElements(By.cssSelector("#cms-download a"))
                .stream()
                .anyMatch(link -> link.getAttribute("textContent").trim()
                        .equalsIgnoreCase(label)
                        && link.getAttribute("href") != null
                        && HISTORY_URL.equals(link.getAttribute("href").trim()));
    }
}
