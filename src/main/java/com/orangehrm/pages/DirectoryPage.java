package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/** Directory (/web/index.php/directory/viewDirectory): employee cards with a "(N) Records Found" summary. */
public class DirectoryPage extends AppPage {
    private static final By RECORDS = By.xpath("//span[contains(@class,'oxd-text--span') and contains(normalize-space(),'Record')]");
    private static final By CARDS = By.cssSelector(".orangehrm-directory-card");
    private static final By CARD_NAMES = By.cssSelector(".orangehrm-directory-card-header");

    public DirectoryPage(WebDriver driver) {
        super(driver);
    }

    public DirectoryPage waitForLoad() {
        wait.until(ExpectedConditions.urlContains("/directory/"));
        waitForVisible(RECORDS);
        waitForSpinnerToGo();
        // Cards are fetched after the summary; wait for the first batch unless there is nothing to show.
        waitUntil(d -> recordCount() == 0 || !d.findElements(CARDS).isEmpty());
        return this;
    }

    /** e.g. "(120) Records Found" or "No Records Found". */
    public String recordsText() {
        return text(RECORDS);
    }

    public int recordCount() {
        String t = recordsText();
        return t.startsWith("No") ? 0 : Integer.parseInt(t.replaceAll("[^0-9]", ""));
    }

    public int cardCount() {
        return driver.findElements(CARDS).size();
    }

    public List<String> cardNames() {
        return driver.findElements(CARD_NAMES).stream().map(e -> e.getText().trim()).toList();
    }
}
