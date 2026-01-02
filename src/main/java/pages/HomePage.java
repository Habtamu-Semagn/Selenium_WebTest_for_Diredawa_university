package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
    private WebDriver driver;

    // Locators
    private By searchBox = By.name("search_string");
    private By searchButton = By.cssSelector("button[name='form1']");
    private By searchToggle = By.className("search-button");

    // Menu Items
    private By homeLink = By.linkText("Home");
    private By academicsMenu = By.partialLinkText("Academics");

    // Structural Elements
    private By logo = By.cssSelector("img[alt='Logo']");
    private By footer = By.className("footer-area");

    // Social Media Links (Footer)
    private By facebookLinkXpath = By.xpath("//ul[@class='footer-social']//i[contains(@class,'fa-facebook')]/..");
    private By twitterLinkXpath = By.xpath("//ul[@class='footer-social']//i[contains(@class,'fa-twitter')]/..");
    private By linkedinLinkXpath = By.xpath("//ul[@class='footer-social']//i[contains(@class,'fa-linkedin')]/..");
    private By pinterestLinkXpath = By.xpath("//ul[@class='footer-social']//i[contains(@class,'fa-pinterest')]/..");
    private By youtubeLinkXpath = By.xpath("//ul[@class='footer-social']//i[contains(@class,'fa-youtube')]/..");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void navigateToHomePage() {
        driver.get("http://www.ddu.edu.et/");
    }

    public String getSocialLink(String platform) {
        By locator = null;
        switch (platform.toLowerCase()) {
            case "facebook":
                locator = facebookLinkXpath;
                break;
            case "twitter":
                locator = twitterLinkXpath;
                break;
            case "linkedin":
                locator = linkedinLinkXpath;
                break;
            case "pinterest":
                locator = pinterestLinkXpath;
                break;
            case "youtube":
                locator = youtubeLinkXpath;
                break;
        }
        if (locator != null) {
            try {
                return driver.findElement(locator).getDomAttribute("href");
            } catch (Exception e) {
                return "NOT_FOUND";
            }
        }
        return "";
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public boolean isHomeLinkDisplayed() {
        try {
            return driver.findElement(homeLink).isDisplayed();
        } catch (Exception e) {
            // Fallback for complex HTML structures in link
            try {
                return driver.findElement(By.partialLinkText("Home")).isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public void search(String keyword) {
        // Search input is hidden by default, need to click the toggle icon first.
        try {
            WebElement toggle = driver.findElement(searchToggle);
            if (toggle.isDisplayed()) {
                toggle.click();
                // Brief pause for animation/visibility toggle
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                }
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not click search toggle: " + e.getMessage());
        }

        WebElement searchInput = driver.findElement(searchBox);
        searchInput.clear();
        searchInput.sendKeys(keyword);
        driver.findElement(searchButton).click();
    }

    public boolean isLogoDisplayed() {
        try {
            return driver.findElement(logo).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFooterDisplayed() {
        try {
            return driver.findElement(footer).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAcademicsMenuDisplayed() {
        try {
            return driver.findElement(academicsMenu).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSidebarLinkDisplayed(String linkText) {
        try {
            // Using partialLinkText coz have icons or extra whitespace
            return driver.findElement(By.partialLinkText(linkText)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isTextDisplayed(String text) {
        try {
            // Check if any element contains the specific text.
            String xpath = "//*[contains(text(),\"" + text + "\")]";
            return driver.findElement(By.xpath(xpath)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getReadMoreButtonsCount() {
        try {
            // Find all elements with link text "Read More"
            return driver.findElements(By.linkText("Read More")).size();
        } catch (Exception e) {
            return 0;
        }
    }
}
