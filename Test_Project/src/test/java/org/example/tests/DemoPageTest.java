package org.example.tests;

import java.util.List;

import org.example.pages.DemoPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DemoPageTest extends BaseTest {
    private DemoPage demoPage;

    @BeforeClass
    public void openDemoPage() {
        driver.get(DemoPage.URL);
        demoPage = new DemoPage(driver);
        demoPage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void demoPageRouteLoadsSuccessfully() {
        Assert.assertEquals(demoPage.getTitle(), "OpenCart - Demo");
        Assert.assertTrue(demoPage.getCurrentUrl().contains("route=cms/demo"),
                "The browser should remain on the Demo route.");
        Assert.assertEquals(demoPage.getPageHeading(), "OpenCart Demonstration");
    }

    @Test(groups = {"critical"})
    public void storeAndAdministrationDemoLinksHaveExpectedSecureDestinations() {
        Assert.assertTrue(demoPage.hasDemoLink("Store Front", DemoPage.STORE_FRONT_URL),
                "The Store Front link should point to the HTTPS demo store and open in a new tab.");
        Assert.assertTrue(demoPage.hasDemoLink("Administration", DemoPage.ADMIN_DEMO_URL),
                "The Administration link should point to the HTTPS demo route and open in a new tab.");
    }

    @Test(groups = {"happy"})
    public void pageExplainsTheFrontendAndAdministrationDemos() {
        Assert.assertTrue(demoPage.getIntroduction().contains("frontend"));
        Assert.assertTrue(demoPage.getIntroduction().contains("adminstration demo"));
        Assert.assertEquals(demoPage.getDemoCardTitles(),
                List.of("Store Front", "Administration"));
    }

    @Test(groups = {"happy"})
    public void administrationCardShowsDemoAccessNotice() {
        Assert.assertTrue(demoPage.hasAdministrationDemoCredentialsNotice(),
                "The Administration demo card should disclose its demo-only access credentials.");
    }

    @Test(groups = {"regression"})
    public void documentationLinkRemainsAvailableAndOpensSeparately() {
        Assert.assertTrue(demoPage.hasDocumentationLink(),
                "The official documentation link should keep its HTTPS URL and open in a new tab.");
    }

    @Test(groups = {"regression"})
    public void siteNavigationKeepsDemoAndFeatureDestinations() {
        Assert.assertTrue(demoPage.hasNavigationLink("Demo", DemoPage.URL));
        Assert.assertTrue(demoPage.hasNavigationLink(
                "Features", "https://www.opencart.com/index.php?route=cms/feature"));
    }
}
