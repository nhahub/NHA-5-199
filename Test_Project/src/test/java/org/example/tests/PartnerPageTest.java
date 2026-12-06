package org.example.tests;

import java.util.List;

import org.example.pages.PartnerPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PartnerPageTest extends BaseTest {
    private PartnerPage partnerPage;

    @BeforeClass
    public void openPartnerPage() {
        driver.get(PartnerPage.URL);
        partnerPage = new PartnerPage(driver);
        partnerPage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void partnerDirectoryRouteLoadsSuccessfully() {
        Assert.assertEquals(partnerPage.getTitle(), "OpenCart - Partners");
        Assert.assertTrue(partnerPage.getCurrentUrl().contains("route=support/partner"),
                "The browser should remain on the Partners route.");
        Assert.assertEquals(partnerPage.getHeading(),
                "Your eCommerce success delivered by seasoned OpenCart experts");
    }

    @Test(groups = {"critical"})
    public void partnerDirectoryContainsPartnerListings() {
        Assert.assertTrue(partnerPage.getPartnerCardCount() > 0,
                "The partner directory should list at least one partner.");
        Assert.assertTrue(partnerPage.hasValidPartnerCards(),
                "Each partner listing should include its name, country, and View Partner link.");
    }

    @Test(groups = {"happy"})
    public void partnerPageExplainsItsProfessionalService() {
        Assert.assertTrue(partnerPage.getSubheading()
                .contains("design, develop and build your eCommerce store"));
        Assert.assertTrue(partnerPage.getCountryOptions().contains("All"));
    }

    @Test(groups = {"happy"})
    public void partnerApplicationCallToActionIsAvailable() {
        Assert.assertTrue(partnerPage.hasApplyNowLink(),
                "The professional partner programme should provide an Apply Now link.");
    }

    @Test(groups = {"regression"})
    public void countryTypeAndStatusFiltersRemainAvailable() {
        List<String> countries = partnerPage.getCountryOptions();
        Assert.assertTrue(countries.contains("All"));
        Assert.assertTrue(countries.stream().anyMatch(country -> country.startsWith("United States ")));
        Assert.assertTrue(countries.stream().anyMatch(country -> country.startsWith("United Kingdom ")));
        Assert.assertTrue(partnerPage.getFilterLabels("type").containsAll(
                List.of("All", "Development Partner", "Hosting Partner", "Payment Partner")));
        Assert.assertTrue(partnerPage.getFilterLabels("status").containsAll(
                List.of("All", "OpenCart Certified", "Premium Partner", "Partner")));
    }

    @Test(groups = {"regression"})
    public void directoryPaginationAndSiteNavigationRemainAvailable() {
        Assert.assertTrue(partnerPage.hasPaginationLink(
                "2", PartnerPage.URL + "&page=2"));
        Assert.assertTrue(partnerPage.hasNavigationLink("OpenCart Partners", PartnerPage.URL));
        Assert.assertTrue(partnerPage.hasNavigationLink(
                "Contact Us", "https://www.opencart.com/index.php?route=support/contact"));
    }
}
