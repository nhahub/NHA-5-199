package org.example.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BlogPage {
    public static final String URL = "https://www.opencart.com/blog";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public BlogPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cms-blog")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#cms-blog > .page-header h1")));
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("#cms-blog .blog-item")));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getHeading() {
        return driver.findElement(By.cssSelector("#cms-blog > .page-header h1"))
                .getText().trim();
    }

    public String getSubheading() {
        return driver.findElement(By.cssSelector("#cms-blog > .page-header p"))
                .getText().trim();
    }

    public List<String> getCategoryLabels() {
        return driver.findElements(By.cssSelector("#category a"))
                .stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public int getArticleCount() {
        return driver.findElements(By.cssSelector("#cms-blog .blog-item")).size();
    }

    public boolean hasValidArticleCards() {
        List<WebElement> articles = driver.findElements(By.cssSelector("#cms-blog .blog-item"));
        return !articles.isEmpty() && articles.stream().allMatch(article -> {
            List<WebElement> titles = article.findElements(By.cssSelector("h2.blog-title"));
            List<WebElement> readingLinks =
                    article.findElements(By.cssSelector("a.btn-primary[href*='/blog/']"));
            List<WebElement> excerpts = article.findElements(By.cssSelector(".blog-excerpt"));
            return !titles.isEmpty()
                    && !titles.get(0).getAttribute("textContent").trim().isEmpty()
                    && !titles.get(0).findElements(By.xpath("./ancestor::a")).isEmpty()
                    && !readingLinks.isEmpty()
                    && readingLinks.stream().allMatch(link ->
                            link.getAttribute("textContent").trim()
                                    .equalsIgnoreCase("Continue Reading"))
                    && !excerpts.isEmpty()
                    && !excerpts.get(0).getAttribute("textContent").trim().isEmpty();
        });
    }

    public boolean hasSearchControls() {
        return driver.findElement(By.cssSelector("#blog-search input[name='filter_search']"))
                .isDisplayed()
                && driver.findElement(By.id("button-search")).isDisplayed();
    }

    public boolean hasNewsletterSection() {
        return driver.findElement(By.id("blog-newsletter")).isDisplayed()
                && driver.findElement(By.cssSelector("#blog-newsletter input[name='newsletter']"))
                        .isDisplayed();
    }

    public boolean hasTrendingArticles() {
        return driver.findElements(By.cssSelector("#blog-trending li a"))
                .stream()
                .anyMatch(link -> !link.getText().trim().isEmpty()
                        && link.getAttribute("href").startsWith("https://www.opencart.com/blog"));
    }

    public boolean hasPaginationLink(String label, String href) {
        return driver.findElements(By.cssSelector("#cms-blog .pagination a"))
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
