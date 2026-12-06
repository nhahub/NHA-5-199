package org.example.tests;

import java.util.List;

import org.example.pages.ContactPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ContactPageTest extends BaseTest {
    private ContactPage contactPage;

    @BeforeClass
    public void openContactPage() {
        driver.get(ContactPage.URL);
        contactPage = new ContactPage(driver);
        contactPage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void contactRouteLoadsSuccessfully() {
        Assert.assertEquals(contactPage.getTitle(), "OpenCart - Contact");
        Assert.assertTrue(contactPage.getCurrentUrl().contains("route=support/contact"),
                "The browser should remain on the Contact route.");
        Assert.assertEquals(contactPage.getHeading(), "Contact Us");
    }

    @Test(groups = {"critical"})
    public void contactRequestFieldsAreVisibleAndLabeled() {
        Assert.assertTrue(contactPage.contactFieldsAreVisibleAndLabeled(),
                "Reason, name, email, and message fields should be visible and labeled.");
        Assert.assertTrue(contactPage.sendMessageButtonIsAvailableWithoutFormSubmission(),
                "The Send Message control should be available as a non-submit button.");
    }

    @Test(groups = {"happy"})
    public void contactPageExplainsSupportRequestOptions() {
        Assert.assertEquals(contactPage.getSubheading(), "Stay connected with us");
        Assert.assertEquals(contactPage.getReasonOptions(), List.of(
                "I would like to report an account issue",
                "I would like to report an order issue",
                "I have a partnership question",
                "I want to report a fraudulent extension",
                "I am experiencing technical issues",
                "I would like to report a quality assurance policy ticket"));
    }

    @Test(groups = {"happy"})
    public void supportEmailAndOfficeInformationAreAvailable() {
        Assert.assertTrue(contactPage.hasSupportEmailLink(),
                "The support email address should be available as a mailto link.");
        Assert.assertTrue(contactPage.officeInformationIsAvailable(),
                "Office location and opening hours should be displayed.");
    }

    @Test(groups = {"regression"})
    public void supportFeedbackAndSiteNavigationLinksKeepTheirDestinations() {
        Assert.assertTrue(contactPage.hasExternalSupportFeedbackLinks(),
                "Support and extension feedback links should point to the official support portal.");
        Assert.assertTrue(contactPage.hasNavigationLink("Contact Us", ContactPage.URL));
        Assert.assertTrue(contactPage.hasNavigationLink(
                "Showcase", "https://www.opencart.com/index.php?route=cms/showcase"));
    }
}
