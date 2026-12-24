package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/** The user dropdown (About, Support, Change Password), the main menu search and the administrator access check. */
public class UserMenuPage extends BasePage {

    private static final By USER_TAB = By.cssSelector(".oxd-userdropdown-tab");
    private static final By USER_LINKS = By.cssSelector(".oxd-dropdown-menu .oxd-userdropdown-link");
    private static final By DIALOG = By.xpath("//*[@role='document' or contains(@class,'oxd-dialog-sheet')]");
    private static final By CARD_TITLE = By.cssSelector(".orangehrm-main-title");
    private static final By SUPPORT_LINK = By.cssSelector(".orangehrm-support-link");
    private static final By PASSWORD_USER = By.cssSelector(".orangehrm-user-name");
    private static final By PASSWORD_INPUTS = By.cssSelector("form input[type='password']");
    private static final By FIELD_ERROR = By.cssSelector(".oxd-input-field-error-message");
    private static final By MENU_SEARCH = By.cssSelector(".oxd-main-menu-search input");
    private static final By MENU_NAMES = By.cssSelector(".oxd-main-menu-item--name");
    private static final By ACCESS_TITLE = By.cssSelector(".orangehrm-admin-access-title");
    private static final By ACCESS_PASSWORD = By.cssSelector("form input[name='password']");

    public UserMenuPage(WebDriver driver) {
        super(driver);
    }

    public UserMenuPage openUserMenu() {
        click(USER_TAB);
        // The menu fades in: its links exist at once but have no visible text until the fade ends.
        waitUntil(d -> {
            List<WebElement> links = d.findElements(USER_LINKS);
            return !links.isEmpty() && links.stream().allMatch(e -> e.isDisplayed() && !e.getText().isBlank());
        });
        return this;
    }

    public List<String> userMenuItems() {
        return waitForAll(USER_LINKS).stream().map(e -> e.getText().trim()).toList();
    }

    public UserMenuPage choose(String item) {
        openUserMenu();
        click(By.xpath("//a[contains(@class,'oxd-userdropdown-link')][normalize-space()='" + item + "']"));
        return this;
    }

    /** The About dialog fills in after a request, so wait for its last line before reading it. */
    public String aboutText() {
        waitUntil(d -> d.findElements(DIALOG).stream().anyMatch(e -> e.getText().contains("Employees Terminated")));
        return waitForVisible(DIALOG).getText();
    }

    public String cardTitle() {
        return text(CARD_TITLE);
    }

    public String supportEmail() {
        return text(SUPPORT_LINK).trim();
    }

    public String passwordFormUser() {
        return text(PASSWORD_USER);
    }

    /** Types into New Password and Confirm Password only; the form is never submitted. */
    public UserMenuPage typeMismatchedPasswords() {
        waitUntil(d -> d.findElements(PASSWORD_INPUTS).size() == 3);
        List<WebElement> inputs = driver.findElements(PASSWORD_INPUTS);
        inputs.get(1).sendKeys("Sample#Phrase1");
        inputs.get(2).sendKeys("Other#Phrase2");
        return this;
    }

    public String fieldError() {
        return text(FIELD_ERROR);
    }

    public UserMenuPage searchMainMenu(String term) {
        type(MENU_SEARCH, term);
        return this;
    }

    public List<String> mainMenuNames(int expectedCount) {
        waitUntil(d -> d.findElements(MENU_NAMES).size() == expectedCount);
        return driver.findElements(MENU_NAMES).stream().map(e -> e.getText().trim()).toList();
    }

    public UserMenuPage openMaintenance() {
        click(By.xpath("//a[contains(@class,'oxd-main-menu-item')][.//span[normalize-space()='Maintenance']]"));
        waitForVisible(ACCESS_TITLE);
        return this;
    }

    public String accessTitle() {
        return text(ACCESS_TITLE);
    }

    public boolean isAccessPasswordRequested() {
        return waitForVisible(ACCESS_PASSWORD).isEnabled();
    }
}
