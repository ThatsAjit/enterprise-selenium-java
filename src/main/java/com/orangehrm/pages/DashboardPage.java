package com.orangehrm.pages;

import org.openqa.selenium.By;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Dashboard (/web/index.php/dashboard/index), the landing page after login: widgets and Quick Launch. */
public class DashboardPage extends AppPage {

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    private static final By WIDGET_NAMES = By.cssSelector(".orangehrm-dashboard-widget-name");
    private static final By QUICK_LAUNCH = By.cssSelector("button.orangehrm-quick-launch-icon");

    public DashboardPage waitForLoad() {
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        waitForVisible(By.cssSelector(".oxd-topbar-header-breadcrumb h6"));
        return this;
    }

    /** Widget titles; the widgets load one by one, so wait for the standard set. */
    public List<String> widgetNames() {
        waitUntil(d -> d.findElements(WIDGET_NAMES).size() >= 6);
        return driver.findElements(WIDGET_NAMES).stream().map(e -> e.getText().trim()).filter(t -> !t.isEmpty()).toList();
    }

    /** Titles of the Quick Launch buttons, in display order. */
    public List<String> quickLaunchActions() {
        return waitForAll(QUICK_LAUNCH).stream().map(e -> e.getAttribute("title").trim()).toList();
    }

    public void quickLaunch(String title) {
        click(By.cssSelector("button.orangehrm-quick-launch-icon[title='" + title + "']"));
    }
}
