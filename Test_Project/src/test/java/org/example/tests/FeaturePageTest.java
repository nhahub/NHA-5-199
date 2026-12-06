package org.example.tests;

import java.util.List;

import org.example.pages.FeaturePage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FeaturePageTest extends BaseTest {
    private FeaturePage featurePage;

    @BeforeClass
    public void openFeaturePage() {
        driver.get(FeaturePage.URL);
        featurePage = new FeaturePage(driver);
        featurePage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void featurePageRouteLoadsSuccessfully() {
        Assert.assertEquals(featurePage.getTitle(), "OpenCart - Features");
        Assert.assertTrue(featurePage.getCurrentUrl().contains("route=cms/feature"),
                "The browser should remain on the Features route.");
        Assert.assertEquals(featurePage.getPageHeading(), "OpenCart Features");
    }

    @Test(groups = {"critical"})
    public void allFeatureCategoriesAreAvailableAsTabs() {
        Assert.assertEquals(featurePage.getTabLabels(), List.of(
                "Admin",
                "Unlimited everything",
                "Customer",
                "Shipping, Payments and Reports",
                "Extensions",
                "Mobile & SEO",
                "Developer"));
        Assert.assertTrue(featurePage.hasTabLink("Admin", "#tab-admin"));
        Assert.assertTrue(featurePage.hasTabLink("Unlimited everything", "#tab-unlimited"));
        Assert.assertTrue(featurePage.hasTabLink("Customer", "#tab-customer"));
        Assert.assertTrue(featurePage.hasTabLink(
                "Shipping, Payments and Reports", "#tab-shipping"));
        Assert.assertTrue(featurePage.hasTabLink("Extensions", "#tab-extension"));
        Assert.assertTrue(featurePage.hasTabLink("Mobile & SEO", "#tab-mobile"));
        Assert.assertTrue(featurePage.hasTabLink("Developer", "#tab-developer"));
    }

    @Test(groups = {"happy"})
    public void pageIntroducesOpenCartFeatures() {
        Assert.assertTrue(featurePage.getIntroduction().contains("No monthly fees"));
        Assert.assertEquals(featurePage.getActiveTabId(), "tab-admin");
        Assert.assertTrue(featurePage.getActiveTabHeading().contains("Add products"));
    }

    @Test(groups = {"happy"})
    public void adminTabListsKeyStoreManagementCapabilities() {
        List<String> headings = featurePage.getHeadingsInTab("tab-admin", "h2, h3");
        Assert.assertTrue(headings.containsAll(List.of(
                "Administrator Dashboard",
                "User Management",
                "Multi-Store",
                "Options, attributes",
                "Affiliates",
                "Discounts, coupons, specials",
                "Back-up and restore")));
    }

    @Test(groups = {"regression"})
    public void featureTabsSwitchToTheExpectedContent() {
        featurePage.selectTab("Unlimited everything");
        Assert.assertEquals(featurePage.getActiveTabId(), "tab-unlimited");
        Assert.assertTrue(featurePage.getActiveTabHeading().contains("Unlimited Categories"));
        Assert.assertTrue(featurePage.hasVisibleDownloadLink(),
                "The unlimited tab should expose its Download Now action.");

        featurePage.selectTab("Customer");
        Assert.assertEquals(featurePage.getActiveTabId(), "tab-customer");
        Assert.assertEquals(featurePage.getActiveTabHeading(), "Easy find - Easy buy");

        featurePage.selectTab("Admin");
        Assert.assertEquals(featurePage.getActiveTabId(), "tab-admin");
    }

    @Test(groups = {"regression"})
    public void primaryNavigationStillLinksToFeaturesAndOtherSections() {
        Assert.assertTrue(featurePage.hasNavigationLink("Features", FeaturePage.URL));
        Assert.assertTrue(featurePage.hasNavigationLink(
                "Marketplace", "https://www.opencart.com/index.php?route=marketplace/extension"));
        Assert.assertTrue(featurePage.hasNavigationLink(
                "Download", "https://www.opencart.com/index.php?route=cms/download"));
    }
}
