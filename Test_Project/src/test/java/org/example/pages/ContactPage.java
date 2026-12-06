package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactPage {
    public static final String URL = "https://www.opencart.com/index.php?route=support/contact";
    private static final List<String> CONTACT_FIELDS =
            List.of("input-reason", "input-name", "input-email", "input-enquiry");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ContactPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(
                "#support-contact > .page-header h1")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("button-send")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getHeading() {
        return driver.findElement(By.cssSelector("#support-contact > .page-header h1"))
                .getText().trim();
    }

    public String getSubheading() {
        return driver.findElement(By.cssSelector("#support-contact > .page-header p"))
                .getText().trim();
    }

    public boolean contactFieldsAreVisibleAndLabeled() {
        for (String id : CONTACT_FIELDS) {
            WebElement field = driver.findElement(By.id(id));
            List<WebElement> labels = driver.findElements(
                    By.cssSelector("#support-contact label[for='" + id + "']"));
            if (!field.isDisplayed() || labels.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public List<String> getReasonOptions() {
        return driver.findElements(By.cssSelector("#input-reason option"))
                .stream()
                .map(option -> option.getText().trim())
                .filter(reason -> !reason.isBlank())
                .toList();
    }

    public boolean sendMessageButtonIsAvailableWithoutFormSubmission() {
        WebElement button = driver.findElement(By.id("button-send"));
        return button.isDisplayed()
                && "button".equalsIgnoreCase(button.getAttribute("type"))
                && button.getText().trim().equalsIgnoreCase("Send Message");
    }

    public boolean hasSupportEmailLink() {
        return driver.findElements(By.cssSelector("#support-contact a[href^='mailto:']"))
                .stream()
                .anyMatch(link -> "support@opencart.com".equals(link.getText().trim())
                        && "mailto:support@opencart.com".equals(link.getAttribute("href")));
    }

    public boolean hasExternalSupportFeedbackLinks() {
        List<WebElement> links = driver.findElements(
                By.cssSelector("#support-contact a[target='_blank']"))
                .stream()
                .filter(link -> List.of("support", "extension").contains(link.getText().trim()))
                .toList();
        return links.size() == 2 && links.stream().allMatch(link ->
                "https://support.opencart.com/anonymous_requests/new"
                        .equals(link.getAttribute("href")));
    }

    public boolean officeInformationIsAvailable() {
        List<WebElement> office = driver.findElements(By.cssSelector("#address .office"));
        return !office.isEmpty()
                && office.get(0).getText().contains("Hong Kong")
                && office.get(0).getText().contains("Monday to Friday");
    }

    public boolean hasNavigationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#navbar-collapse-header a"))
                .stream()
                .anyMatch(link -> link.getAttribute("textContent").trim().equalsIgnoreCase(label)
                        && href.equals(link.getAttribute("href")));
    }
}
