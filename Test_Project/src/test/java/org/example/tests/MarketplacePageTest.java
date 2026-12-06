package org.example.tests;

import java.util.List;

import org.example.pages.MarketplacePage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class MarketplacePageTest extends BaseTest {
    private MarketplacePage marketplacePage;

    @BeforeClass
    public void openMarketplacePage() {
        driver.get(MarketplacePage.URL);
        marketplacePage = new MarketplacePage(driver);
        marketplacePage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void marketplaceRouteLoadsSuccessfully() {
        Assert.assertEquals(marketplacePage.getTitle(), "Opencart extensions");
        Assert.assertTrue(marketplacePage.getCurrentUrl().contains("route=marketplace/extension"),
                "The browser should remain on the Extensions Marketplace route.");
        Assert.assertEquals(marketplacePage.getPageHeading(),
                "Welcome to OpenCart Extension Store");
    }

    @Test(groups = {"critical"})
    public void searchAndMarketplaceCategoriesAreAvailable() {
        Assert.assertTrue(marketplacePage.hasSearchControl(),
                "The marketplace should expose a search field and search button.");
        Assert.assertTrue(marketplacePage.getCategoryLabels().containsAll(List.of(
                "All", "AI & Chat", "Marketplaces", "Themes", "Payment Gateways",
                "Shipping Methods", "Modules")),
                "Key marketplace categories should remain available.");
    }

    @Test(groups = {"happy"})
    public void marketplaceExplainsItsExtensionCatalog() {
        Assert.assertTrue(marketplacePage.getIntroduction().contains("13 000+ additional extensions"));
        Assert.assertTrue(marketplacePage.getCategoryLabels().contains("All"));
    }

    @Test(groups = {"happy"})
    public void extensionListingsShowTitlesPricesAndDetailsLinks() {
        Assert.assertTrue(marketplacePage.getExtensionCardCount() > 0,
                "At least one extension should be listed.");
        Assert.assertTrue(marketplacePage.hasValidExtensionCards(),
                "Each visible extension card should include a title, price, and details link.");
    }

    @Test(groups = {"regression"})
    public void freeAndCommercialFiltersRemainAvailable() {
        Assert.assertTrue(marketplacePage.hasLicenseFilter("All", MarketplacePage.URL));
        Assert.assertTrue(marketplacePage.hasLicenseFilter("Commercial",
                MarketplacePage.URL + "&filter_license=1"));
        Assert.assertTrue(marketplacePage.hasLicenseFilter("Free",
                MarketplacePage.URL + "&filter_license=0"));
    }

    @Test(groups = {"regression"})
    public void versionAndSortFiltersRetainExpectedOptions() {
        Assert.assertTrue(marketplacePage.getVersionOptions().contains("4.1.0.4"),
                "The version filter should include the current OpenCart version.");
        Assert.assertTrue(marketplacePage.getSortOptions().containsAll(List.of(
                "Recently Updated", "Recently Added", "Rating", "Name", "Price")));
    }

    @Test(groups = {"regression"})
    public void marketplaceNavigationLinksToTheMarketplace() {
        Assert.assertTrue(marketplacePage.hasNavigationLink("Marketplace", MarketplacePage.URL));
        Assert.assertTrue(marketplacePage.hasNavigationLink(
                "Features", "https://www.opencart.com/index.php?route=cms/feature"));
    }
}
