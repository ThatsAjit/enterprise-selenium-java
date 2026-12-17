package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Leave > Leave List (/web/index.php/leave/viewLeaveList), also reached from the dashboard's Quick Launch. */
public class LeaveListPage extends AppPage {
    private static final By TITLE = By.cssSelector(".oxd-table-filter-title");

    public LeaveListPage(WebDriver driver) {
        super(driver);
    }

    public LeaveListPage waitForLoad() {
        wait.until(ExpectedConditions.urlContains("/leave/viewLeaveList"));
        waitForVisible(TITLE);
        waitForSpinnerToGo();
        return this;
    }

    /** The filter card's title, "Leave List". */
    public String title() {
        return text(TITLE);
    }
}
