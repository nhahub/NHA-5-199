package org.example.tests;

import java.util.List;

import org.example.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
    private HomePage homePage;

    private static final String DOWNLOAD_URL =
            "https://www.opencart.com/index.php?route=cms/download";
    private static final String DEMO_URL =
            "https://www.opencart.com/index.php?route=cms/demo";
    private static final String MARKETPLACE_URL =
            "https://www.opencart.com/index.php?route=marketplace/extension";

    @BeforeClass
    public void openHomePage() {
        driver.get(HomePage.URL);
        homePage = new HomePage(driver);
        homePage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void homepageRouteLoadsSuccessfully() {
        Assert.assertEquals(homePage.getTitle(), "OpenCart - Open Source Shopping Cart Solution");
        Assert.assertTrue(homePage.getCurrentUrl().contains("route=common/home"),
                "The browser should remain on the OpenCart homepage route.");
        Assert.assertTrue(homePage.isSectionVisible("common-home"),
                "The homepage content should be visible.");
    }

    @Test(groups = {"critical"})
    public void heroPrimaryLinksPointToDownloadAndDemo() {
        Assert.assertTrue(homePage.hasVisibleHeroLink("Free Download", DOWNLOAD_URL),
                "The hero should expose a visible Free Download link with the correct destination.");
        Assert.assertTrue(homePage.hasVisibleHeroLink("View Demo", DEMO_URL),
                "The hero should expose a visible View Demo link with the correct destination.");
    }

    @Test(groups = {"happy"})
    public void heroShowsMainValueProposition() {
        Assert.assertEquals(homePage.getHeroHeading(),
                "The best open-source and FREE eCommerce platform");
        Assert.assertEquals(homePage.getHeroSubtitle(),
                "Everything you need to create, scale and run your business");
    }

    @Test(groups = {"happy"})
    public void featureSectionListsCoreOpenCartBenefits() {
        Assert.assertTrue(homePage.isSectionVisible("feature"),
                "The feature section should be visible.");
        Assert.assertTrue(homePage.getSectionHeading("feature").contains("Simple to start. Easy to run."),
                "The feature section should show its expected heading.");
        Assert.assertEquals(homePage.getFeatureTitles(), List.of(
                "Open-Source and Free",
                "Powerful Store Management",
                "Extensions and Themes",
                "Support You Can Trust"));
    }

    @Test(groups = {"regression"})
    public void primaryNavigationKeepsExpectedDestinations() {
        Assert.assertTrue(homePage.hasNavigationLink("Features",
                "https://www.opencart.com/index.php?route=cms/feature"));
        Assert.assertTrue(homePage.hasNavigationLink("Demo", DEMO_URL));
        Assert.assertTrue(homePage.hasNavigationLink("Marketplace", MARKETPLACE_URL));
        Assert.assertTrue(homePage.hasNavigationLink("Blog", "https://www.opencart.com/blog"));
        Assert.assertTrue(homePage.hasNavigationLink("Download", DOWNLOAD_URL));
    }

    @Test(groups = {"regression"})
    public void cloudAndMarketplaceSectionsKeepTheirPrimaryLinks() {
        Assert.assertTrue(homePage.isSectionVisible("cloud"));
        Assert.assertTrue(homePage.getSectionHeading("cloud").contains("OpenCart Cloud"));

        Assert.assertTrue(homePage.isSectionVisible("marketplace"));
        Assert.assertTrue(homePage.getSectionHeading("marketplace").contains("Marketplace for all your needs."));
        Assert.assertTrue(homePage.hasVisibleSectionLink(
                "marketplace", "Visit Marketplace", MARKETPLACE_URL));
    }

    @Test(groups = {"regression"})
    public void awardsSectionRetainsItsHeadingAndAwardImages() {
        Assert.assertTrue(homePage.isSectionVisible("awards"));
        Assert.assertTrue(homePage.getSectionHeading("awards").contains("Significant Achievements"));
        Assert.assertEquals(homePage.getAwardImageCount(), 5,
                "The achievements section should display all five award images.");
    }
}
