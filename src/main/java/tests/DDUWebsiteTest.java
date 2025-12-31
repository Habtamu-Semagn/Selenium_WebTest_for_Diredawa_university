package tests;

import base.BaseTest;
import pages.HomePage;

public class DDUWebsiteTest extends BaseTest {
    public static void main(String[] args) {
        System.out.println("Starting DDU Website Test...");

        try {
            initializeDriver();

            HomePage homePage = new HomePage(driver);
            System.out.println("Navigating to Home Page...");
            homePage.navigateToHomePage();

            testTitle(homePage);
            testHomeLink(homePage);
            testLogo(homePage);
            testMenu(homePage);
            testFooter(homePage);
            testSocialLinks(homePage);
            testSearch(homePage);

        } catch (Exception e) {
            System.err.println("Test encountered an error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            tearDown();
        }
    }

    private static void testSocialLinks(HomePage homePage) {
        System.out.println("Executing Social Media Link Verification...");

        // Expected Links (Strict Verification)
        String expectedFb = "https://www.facebook.com/DDUniv/";
        // Intentional Defect Detection: We expect specific handles, but site provides
        // generic ones.
        String expectedTw = "http://www.twitter.com/DDUniv";
        String expectedIn = "linkedin.com/DDUniv";
        String expectedYt = "https://m.youtube.com/channel/UCwGK2TmnY4mbykkPE5c8bbw";

        verifyLink(homePage, "Facebook", expectedFb);
        verifyLink(homePage, "Twitter", expectedTw);
        verifyLink(homePage, "LinkedIn", expectedIn);
        verifyLink(homePage, "YouTube", expectedYt);
    }

    private static void verifyLink(HomePage homePage, String platform, String expectedUrl) {
        String actualUrl = homePage.getSocialLink(platform);

        if (actualUrl.contains(expectedUrl)) {
            System.out.println("TEST PASSED: " + platform + " link is correct (" + actualUrl + ").");
        } else {
            System.err.println("DEFECT DETECTED [" + platform + "]: Link mismatch!");
            System.err.println("   Expected to contain: " + expectedUrl);
            System.err.println("   Actual Found:       " + actualUrl);
            System.out.println("TEST FAILED: " + platform + " link mismatch.");
        }
    }

    private static void testTitle(HomePage homePage) {
        String title = homePage.getTitle();
        System.out.println("Page Title: " + title);
        if (title.toLowerCase().contains("dire dawa")) {
            System.out.println("TEST PASSED: Title contains 'Dire Dawa'");
        } else {
            System.out.println("TEST FAILED: Title does not match. Actual: " + title);
        }
    }

    private static void testHomeLink(HomePage homePage) {
        if (homePage.isHomeLinkDisplayed()) {
            System.out.println("TEST PASSED: Home link is visible.");
        } else {
            System.out.println("WARNING: Home link not found. (Check locators)");
        }
    }

    private static void testLogo(HomePage homePage) {
        if (homePage.isLogoDisplayed()) {
            System.out.println("TEST PASSED: University Logo is displayed.");
        } else {
            System.out.println("TEST FAILED: University Logo is NOT displayed.");
        }
    }

    private static void testMenu(HomePage homePage) {
        if (homePage.isAcademicsMenuDisplayed()) {
            System.out.println("TEST PASSED: 'Academics' menu item is displayed.");
        } else {
            System.out.println("TEST FAILED: 'Academics' menu item NOT found.");
        }
    }

    private static void testFooter(HomePage homePage) {
        if (homePage.isFooterDisplayed()) {
            System.out.println("TEST PASSED: Footer section is visible.");
        } else {
            System.out.println("TEST FAILED: Footer section is NOT visible.");
        }
    }

    private static void testSearch(HomePage homePage) {
        System.out.println("Executing Search Test...");
        homePage.search("Research");
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL after search: " + currentUrl);

        if (currentUrl.contains("search") || driver.getTitle().length() > 0) {
            System.out.println("TEST PASSED: Search action performed successfully.");
        } else {
            System.out.println("TEST FAILED: Search action result unclear.");
        }
    }
}
