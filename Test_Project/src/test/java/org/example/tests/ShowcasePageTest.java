package org.example.tests;

import java.util.List;

import org.example.pages.ShowcasePage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ShowcasePageTest extends BaseTest {
    private ShowcasePage showcasePage;

    @BeforeClass
    public void openShowcasePage() {
        driver.get(ShowcasePage.URL);
        showcasePage = new ShowcasePage(driver);
        showcasePage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void showcaseRouteLoadsSuccessfully() {
        Assert.assertEquals(showcasePage.getTitle(), "OpenCart - Showcase");
        Assert.assertTrue(showcasePage.getCurrentUrl().contains("route=cms/showcase"),
                "The browser should remain on the Showcase route.");
        Assert.assertEquals(showcasePage.getHeading(), "OpenCart Success Stories");
    }

    @Test(groups = {"critical"})
    public void featuredStoriesAndStoreGalleryAreAvailable() {
        Assert.assertTrue(showcasePage.getStoryCount() > 0,
                "At least one featured success story should be displayed.");
        Assert.assertEquals(showcasePage.getStoryIndicatorCount(), showcasePage.getStoryCount(),
                "Each carousel story should have a corresponding indicator.");
        Assert.assertTrue(showcasePage.getStoreCardCount() > 0,
                "The store showcase gallery should contain at least one store.");
    }

    @Test(groups = {"happy"})
    public void showcaseExplainsOpenCartSuccessStories() {
        Assert.assertTrue(showcasePage.getSubheading().contains("rapid growth"));
        Assert.assertFalse(showcasePage.getActiveStoryQuote().isBlank(),
                "The active featured story should contain testimonial text.");
        Assert.assertTrue(showcasePage.activeStoryHasVisitWebsiteLink(),
                "The active story should provide a Visit Website link.");
    }

    @Test(groups = {"happy"})
    public void storeGalleryCardsHaveNamesImagesAndExternalProjectLinks() {
        Assert.assertTrue(showcasePage.hasValidStoreCards(),
                "Each store card should have a name, image, and HTTP(S) project links opening separately.");
    }

    @Test(groups = {"regression"})
    public void showcaseCategoriesRemainAvailable() {
        Assert.assertTrue(showcasePage.getCategoryLabels().containsAll(List.of(
                "All Stores",
                "Toys - Hobbies and Collectables",
                "Clothes & Apparel",
                "Tech & Gadgets",
                "Food & Beverages",
                "Automotive",
                "Themes and Templates",
                "Furniture & Home accessories")));
        Assert.assertTrue(showcasePage.hasCategoryLink("All Stores", ShowcasePage.URL));
    }

    @Test(groups = {"regression"})
    public void showcaseNavigationLinksRemainCorrect() {
        Assert.assertTrue(showcasePage.hasNavigationLink("Showcase", ShowcasePage.URL));
        Assert.assertTrue(showcasePage.hasNavigationLink(
                "Marketplace", "https://www.opencart.com/index.php?route=marketplace/extension"));
    }
}
