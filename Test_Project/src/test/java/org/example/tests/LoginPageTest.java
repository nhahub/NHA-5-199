package org.example.tests;

import java.util.List;

import org.example.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeClass
    public void openLoginPage() {
        driver.get(LoginPage.URL);
        loginPage = new LoginPage(driver);
        loginPage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void loginRouteLoadsSuccessfully() {
        Assert.assertEquals(loginPage.getTitle(), "OpenCart - Account Login");
        Assert.assertTrue(loginPage.getCurrentUrl().contains("route=account/login"),
                "The browser should remain on the account login route.");
        Assert.assertEquals(loginPage.getHeading(), "Log in to your OpenCart account");
    }

    @Test(groups = {"critical"})
    public void emailAndPasswordInputsArePresentAndLabeled() {
        Assert.assertEquals(loginPage.getLoginFieldTypes(), List.of("text", "password"));
        Assert.assertTrue(loginPage.loginFieldsAreLabeledAndVisible(),
                "Email and password fields should be visible and have associated labels.");
    }

    @Test(groups = {"happy"})
    public void loginActionIsAvailableWithoutSubmittingCredentials() {
        Assert.assertTrue(loginPage.hasVisibleLoginButton(),
                "A visible Login button should be available.");
        Assert.assertTrue(loginPage.loginFormUsesPost(),
                "The login form should use POST to the login route.");
    }

    @Test(groups = {"regression"})
    public void accountRecoveryAndRegistrationLinksKeepTheirDestinations() {
        Assert.assertTrue(loginPage.hasForgotPasswordLink(),
                "The password recovery link should point to the forgotten-password page.");
        Assert.assertTrue(loginPage.hasCreateAccountLink(),
                "The account creation link should point to the registration page.");
    }

    @Test(groups = {"regression"})
    public void loginAndRegisterNavigationLinksRemainAvailable() {
        Assert.assertTrue(loginPage.hasNavigationLink("Login", LoginPage.URL));
        Assert.assertTrue(loginPage.hasNavigationLink("Register", LoginPage.REGISTER_URL));
    }
}
