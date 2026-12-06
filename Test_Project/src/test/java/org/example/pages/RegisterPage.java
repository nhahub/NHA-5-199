package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {
    public static final String URL = "https://www.opencart.com/index.php?route=account/register";
    private static final List<String> REQUIRED_FIELDS =
            List.of("username", "firstname", "lastname", "email", "country_id", "password");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("account-register")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#account-register form")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getHeading() {
        return driver.findElement(By.cssSelector("#account-register #register h3"))
                .getText().trim();
    }

    public boolean hasRegistrationFields() {
        for (String field : REQUIRED_FIELDS) {
            List<WebElement> inputs = driver.findElements(
                    By.cssSelector("#account-register form [name='" + field + "']"));
            if (inputs.size() != 1 || !inputs.get(0).isDisplayed()) {
                return false;
            }
        }
        return true;
    }

    public boolean requiredFieldsHaveLabelsAndRequiredMarkers() {
        for (String field : REQUIRED_FIELDS) {
            WebElement input = driver.findElement(
                    By.cssSelector("#account-register form [name='" + field + "']"));
            String id = input.getAttribute("id");
            if (id == null || id.isBlank()) {
                return false;
            }
            List<WebElement> labels = driver.findElements(
                    By.cssSelector("#account-register label[for='" + id + "']"));
            if (labels.isEmpty()
                    || !input.findElement(By.xpath("./ancestor::div[contains"
                            + "(concat(' ', normalize-space(@class), ' '), ' required ')]"))
                            .isDisplayed()) {
                return false;
            }
        }
        return true;
    }

    public List<String> getCountryNames() {
        return driver.findElements(By.cssSelector("#input-country option"))
                .stream()
                .map(option -> option.getText().trim())
                .filter(name -> !name.isBlank())
                .toList();
    }

    public boolean hasVisibleRegisterButton() {
        return driver.findElements(By.cssSelector("#account-register form button[type='submit']"))
                .stream()
                .anyMatch(WebElement::isDisplayed);
    }

    public boolean registrationFormUsesPost() {
        WebElement form = driver.findElement(By.cssSelector("#account-register form"));
        return "post".equalsIgnoreCase(form.getAttribute("method"))
                && form.getAttribute("action").contains("route=account/register");
    }

    public boolean hasMarketplaceBenefitLink() {
        return driver.findElements(By.cssSelector("#account-register .well a"))
                .stream()
                .anyMatch(link -> link.getText().contains("OpenCart Marketplace")
                        && "https://www.opencart.com/index.php?route=marketplace/extension"
                                .equals(link.getAttribute("href")));
    }

    public boolean hasNavigationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#navbar-collapse-header a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase(label)
                        && href.equals(link.getAttribute("href")));
    }
}
