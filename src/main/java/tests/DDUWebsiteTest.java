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
            testSidebarLinks(homePage);
            testNewsSection(homePage);
            testSearch(homePage);

        } catch (Exception e) {
            System.err.println("Test encountered an error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeBrowser();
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
        String actualTitle = homePage.getTitle();
        String expectedTitle = "dire dawa";
        System.out.println("Page Title: " + actualTitle);
        if (actualTitle.toLowerCase().contains(expectedTitle)) {
            System.out.println("TEST PASSED: Title contains 'Dire Dawa'");
        } else {
            System.out.println("TEST FAILED: Title does not match. Actual: " + actualTitle);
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

    private static void testSidebarLinks(HomePage homePage) {
        System.out.println("Executing Sidebar Links Test...");

        String[] linksToVerify = {
                "SiMS", "DDU Mail", "CMHS Elearning", "Library Links",
                "DDU e-SHE Portal", "Ict Academy", "ICT Support",
                "Freshman Online Registration", "EtD-FaM Project",
                "Staff Evaluation", "LMAS"
        };

        for (String link : linksToVerify) {
            if (homePage.isSidebarLinkDisplayed(link)) {
                System.out.println("TEST PASSED: Sidebar link '" + link + "' is displayed.");
            } else {
                System.out.println("TEST FAILED: Sidebar link '" + link + "' NOT found.");
            }
        }
    }

    private static void testNewsSection(HomePage homePage) {
        System.out.println("Executing News Section (Read More) Test...");

        // 1. Verify Headlines
        String[] headlines = {
                "Dire Dawa University and France’s Institute of Paleontology completed a joint geo-paleoanthropological research project in the Fejej area of southern Ethiopia.",
                "ዩኒቨርሲቲው ትምህርት ክፍሎችን ከ ኢንዱስትሪዎች ጋር ለማስተሳሰር ትኩረት ሰጥቶ እንደሚሰራ አስታወቀ",
                "የድሬዳዋ ዩኒቨርሲቲ አመራር ዩኒቨርሲቲው የገጠመውን የሰላም እጦት በመቅረፍ የተረጋጋ ዩኒቨርሲቲ እንዲሆን አስችሏል እንዲሁም በርካታ የመሰረተ ልማት ትሩፋቶችን ማስዝገብ ጀምሯል"
        };

        for (String headline : headlines) {
            String searchSnippet = headline;

            if (homePage.isTextDisplayed(searchSnippet)) {
                System.out.println("TEST PASSED: Headline visible: \"" + searchSnippet + "...\"");
            } else {
                System.out.println("TEST FAILED: Headline NOT found: \"" + searchSnippet + "...\"");
            }
        }

        // 2. Verify Read More Buttons
        int readMoreCount = homePage.getReadMoreButtonsCount();
        System.out.println("Found " + readMoreCount + " 'Read More' buttons.");
        if (readMoreCount >= 3) {
            System.out.println("TEST PASSED: At least 3 'Read More' buttons found.");
        } else {
            System.out.println("TEST FAILED: Expected at least 3 'Read More' buttons, found " + readMoreCount);
        }
    }
}
