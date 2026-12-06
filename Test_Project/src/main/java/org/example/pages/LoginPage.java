package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    public static final String URL = "https://www.opencart.com/index.php?route=account/login";
    public static final String REGISTER_URL =
            "https://www.opencart.com/index.php?route=account/register";
    public static final String FORGOTTEN_URL =
            "https://www.opencart.com/index.php?route=account/forgotten";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("account-login")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#account-login form")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getHeading() {
        return driver.findElement(By.cssSelector("#account-login .page-header h1"))
                .getText().trim();
    }

    public List<String> getLoginFieldTypes() {
        return driver.findElements(By.cssSelector("#account-login form input[name]"))
                .stream()
                .filter(input -> List.of("email", "password").contains(input.getAttribute("name")))
                .map(input -> input.getAttribute("type"))
                .toList();
    }

    public boolean loginFieldsAreLabeledAndVisible() {
        for (String id : List.of("input-email", "input-password")) {
            WebElement input = driver.findElement(By.id(id));
            List<WebElement> labels = driver.findElements(
                    By.cssSelector("#account-login label[for='" + id + "']"));
            if (!input.isDisplayed() || labels.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public boolean hasVisibleLoginButton() {
        return driver.findElements(By.cssSelector("#account-login form button[type='submit']"))
                .stream()
                .anyMatch(WebElement::isDisplayed);
    }

    public boolean loginFormUsesPost() {
        WebElement form = driver.findElement(By.cssSelector("#account-login form"));
        return "post".equalsIgnoreCase(form.getAttribute("method"))
                && form.getAttribute("action").contains("route=account/login");
    }

    public boolean hasForgotPasswordLink() {
        return driver.findElements(By.cssSelector("#account-login a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase("Forgot your password?")
                        && FORGOTTEN_URL.equals(link.getAttribute("href")));
    }

    public boolean hasCreateAccountLink() {
        return driver.findElements(By.cssSelector("#account-login a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase("Create an OpenCart account")
                        && REGISTER_URL.equals(link.getAttribute("href")));
    }

    public boolean hasNavigationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#navbar-collapse-header a"))
                .stream()
                .anyMatch(link -> link.getText().trim().equalsIgnoreCase(label)
                        && href.equals(link.getAttribute("href")));
    }
}
