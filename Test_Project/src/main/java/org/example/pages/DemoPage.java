package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DemoPage {
    public static final String URL = "https://www.opencart.com/index.php?route=cms/demo";
    public static final String STORE_FRONT_URL = "https://demo.opencart.com/";
    public static final String ADMIN_DEMO_URL = "https://demo.opencart.com/TlbeVW/";
    public static final String DOCUMENTATION_URL = "https://docs.opencart.com/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public DemoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cms-demo")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#cms-demo > .page-header h1")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageHeading() {
        return driver.findElement(By.cssSelector("#cms-demo > .page-header h1"))
                .getText().trim();
    }

    public String getIntroduction() {
        return driver.findElement(By.cssSelector("#cms-demo > .page-header p"))
                .getText().trim();
    }

    public List<String> getDemoCardTitles() {
        return driver.findElements(By.cssSelector("#cms-demo .demonstration-box h2"))
                .stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public boolean hasDemoLink(String cardTitle, String expectedUrl) {
        By card = By.xpath("//div[contains(@class,'demonstration-box')][.//h2[normalize-space()="
                + xpathLiteral(cardTitle) + "]]");
        return driver.findElements(card).stream().anyMatch(element -> {
            WebElement link = element.findElement(By.cssSelector("a"));
            return expectedUrl.equals(link.getAttribute("href"))
                    && "_blank".equals(link.getAttribute("target"));
        });
    }

    public boolean hasDocumentationLink() {
        return driver.findElements(By.cssSelector("#cms-demo a"))
                .stream()
                .anyMatch(link -> link.isDisplayed()
                        && link.getText().trim().equalsIgnoreCase("Official Documentation")
                        && DOCUMENTATION_URL.equals(link.getAttribute("href"))
                        && "_blank".equals(link.getAttribute("target")));
    }

    public boolean hasAdministrationDemoCredentialsNotice() {
        return driver.findElements(By.cssSelector("#cms-demo .demonstration-box"))
                .stream()
                .filter(box -> box.findElements(By.cssSelector("h2")).stream()
                        .anyMatch(heading -> heading.getText().trim().equals("Administration")))
                .anyMatch(box -> box.getAttribute("textContent")
                        .contains("Login & Password: demo"));
    }

    public boolean hasNavigationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#navbar-collapse-header a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase(label)
                        && href.equals(link.getAttribute("href")));
    }

    private String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        return "concat('" + value.replace("'", "',\"'\",'") + "')";
    }
}
