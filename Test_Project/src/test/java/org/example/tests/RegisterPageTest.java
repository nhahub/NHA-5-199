package org.example.tests;

import java.util.List;

import org.example.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RegisterPageTest extends BaseTest {
    private RegisterPage registerPage;

    @BeforeClass
    public void openRegisterPage() {
        driver.get(RegisterPage.URL);
        registerPage = new RegisterPage(driver);
        registerPage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void registrationRouteLoadsSuccessfully() {
        Assert.assertEquals(registerPage.getTitle(), "OpenCart - Account Register");
        Assert.assertTrue(registerPage.getCurrentUrl().contains("route=account/register"),
                "The browser should remain on the account registration route.");
        Assert.assertEquals(registerPage.getHeading(), "Register for OpenCart account");
    }

    @Test(groups = {"critical"})
    public void allRequiredRegistrationFieldsArePresentAndLabeled() {
        Assert.assertTrue(registerPage.hasRegistrationFields(),
                "Username, name, email, country, and password fields should be present.");
        Assert.assertTrue(registerPage.requiredFieldsHaveLabelsAndRequiredMarkers(),
                "Each registration field should have a label and required-field marker.");
    }

    @Test(groups = {"happy"})
    public void countrySelectorOffersCountryChoices() {
        List<String> countries = registerPage.getCountryNames();
        Assert.assertTrue(countries.size() > 200,
                "The country selector should contain a broad set of country options.");
        Assert.assertTrue(countries.contains("Egypt"));
        Assert.assertTrue(countries.contains("United States"));
    }

    @Test(groups = {"happy"})
    public void registerActionIsAvailableWithoutSubmittingTheForm() {
        Assert.assertTrue(registerPage.hasVisibleRegisterButton(),
                "A visible Register button should be available.");
        Assert.assertTrue(registerPage.registrationFormUsesPost(),
                "The registration form should use POST to the registration route.");
    }

    @Test(groups = {"regression"})
    public void registrationBenefitsAndMarketplaceLinkAreAvailable() {
        Assert.assertTrue(registerPage.hasMarketplaceBenefitLink(),
                "The registration benefits should link to the OpenCart Marketplace.");
        Assert.assertTrue(registerPage.hasNavigationLink(
                "Register", RegisterPage.URL));
        Assert.assertTrue(registerPage.hasNavigationLink(
                "Login", "https://www.opencart.com/index.php?route=account/login"));
    }
}
