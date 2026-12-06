package org.example.tests;

import java.util.List;

import org.example.pages.BlogPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BlogPageTest extends BaseTest {
    private BlogPage blogPage;

    @BeforeClass
    public void openBlogPage() {
        driver.get(BlogPage.URL);
        blogPage = new BlogPage(driver);
        blogPage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void blogRouteLoadsSuccessfully() {
        Assert.assertEquals(blogPage.getTitle(), "OpenCart - Blog");
        Assert.assertEquals(blogPage.getCurrentUrl(), BlogPage.URL);
        Assert.assertEquals(blogPage.getHeading(), "Welcome to OpenCart Ecommerce Blog");
    }

    @Test(groups = {"critical"})
    public void articleCardsContainTitlesExcerptsAndReadingLinks() {
        Assert.assertTrue(blogPage.getArticleCount() > 0,
                "The blog should display at least one article.");
        Assert.assertTrue(blogPage.hasValidArticleCards(),
                "Each article should contain a title, excerpt, and Continue Reading link.");
    }

    @Test(groups = {"happy"})
    public void blogIntroductionAndCategoriesAreDisplayed() {
        Assert.assertTrue(blogPage.getSubheading().contains("OpenCart latest news"));
        Assert.assertTrue(blogPage.getCategoryLabels().containsAll(List.of(
                "All Articles",
                "Tutorials",
                "Announcements",
                "Tips and Tricks",
                "Success Stories",
                "Video Tutorials")));
    }

    @Test(groups = {"happy"})
    public void searchNewsletterAndTrendingSectionsAreAvailable() {
        Assert.assertTrue(blogPage.hasSearchControls(),
                "The blog should provide a search input and button.");
        Assert.assertTrue(blogPage.hasNewsletterSection(),
                "The newsletter subscription section should be visible.");
        Assert.assertTrue(blogPage.hasTrendingArticles(),
                "The blog should show at least one trending article.");
    }

    @Test(groups = {"regression"})
    public void blogPaginationRemainsAvailable() {
        Assert.assertTrue(blogPage.hasPaginationLink("2", BlogPage.URL + "?page=2"),
                "The second page of blog articles should remain accessible.");
    }

    @Test(groups = {"regression"})
    public void blogNavigationLinkRemainsCorrect() {
        Assert.assertTrue(blogPage.hasNavigationLink("Blog", BlogPage.URL));
        Assert.assertTrue(blogPage.hasNavigationLink(
                "Marketplace", "https://www.opencart.com/index.php?route=marketplace/extension"));
    }
}
