package org.example.tests;

import java.util.List;

import org.example.pages.DownloadPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DownloadPageTest extends BaseTest {
    private DownloadPage downloadPage;

    @BeforeClass
    public void openDownloadPage() {
        driver.get(DownloadPage.URL);
        downloadPage = new DownloadPage(driver);
        downloadPage.waitUntilLoaded();
    }

    @Test(groups = {"critical"})
    public void downloadPageRouteLoadsSuccessfully() {
        Assert.assertEquals(downloadPage.getTitle(), "OpenCart - Downloads");
        Assert.assertTrue(downloadPage.getCurrentUrl().contains("route=cms/download"));
        Assert.assertEquals(downloadPage.getHostingDownloadHeading(),
                "Download & host your own");
    }

    @Test(groups = {"critical"})
    public void latestOpenCartDownloadLinkHasValidDestination() {
        Assert.assertTrue(downloadPage.getDownloadUrl().startsWith(
                        "https://www.opencart.com/index.php?route=cms/download/download&download_id="),
                "The latest OpenCart download should link to the site's download endpoint.");
        Assert.assertTrue(downloadPage.getLatestVersionDetails().contains("Download OpenCart"));
    }

    @Test(groups = {"happy"})
    public void latestVersionAndReleaseNotesAreDisplayed() {
        String details = downloadPage.getLatestVersionDetails();
        Assert.assertTrue(details.matches("(?s).*v\\d+\\.\\d+\\.\\d+.*"),
                "The latest release version should be displayed.");
        Assert.assertTrue(downloadPage.hasReleaseHistoryLinks(),
                "Release notes and previous releases should link to the release history.");
    }

    @Test(groups = {"happy"})
    public void installationGuideShowsAllStepsAndTutorialVideo() {
        Assert.assertEquals(downloadPage.getInstallationSteps(), List.of(
                "Download OpenCart",
                "Upload files to your server",
                "Run automatic installer"));
        Assert.assertTrue(downloadPage.hasInstallationVideo(),
                "The installation guide should include its tutorial video.");
    }

    @Test(groups = {"regression"})
    public void suggestedExtensionsRemainAvailable() {
        Assert.assertTrue(downloadPage.getSuggestedExtensionCount() > 0,
                "The download page should list suggested marketplace extensions.");
    }

    @Test(groups = {"regression"})
    public void downloadNavigationLinkKeepsItsDestination() {
        Assert.assertTrue(downloadPage.hasNavigationLink("Download", DownloadPage.URL));
        Assert.assertTrue(downloadPage.hasNavigationLink(
                "Marketplace", "https://www.opencart.com/index.php?route=marketplace/extension"));
    }
}
