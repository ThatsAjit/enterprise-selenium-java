package com.orangehrm.bdd.steps;

import com.orangehrm.bdd.context.ScenarioContext;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LeaveListPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/** Dashboard widgets and Quick Launch, the employee directory and the signed-in user's own record. */
public class DashboardSteps {
    private final ScenarioContext ctx;

    public DashboardSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    private DashboardPage dashboard() {
        return new DashboardPage(ctx.driver()).waitForLoad();
    }

    @When("I use the {string} quick launch action")
    public void iUseTheQuickLaunchAction(String title) {
        dashboard().quickLaunch(title);
        if ("Leave List".equals(title)) {
            ctx.setLeaveList(new LeaveListPage(ctx.driver()).waitForLoad());
        }
    }

    @Then("the dashboard widgets include:")
    public void theDashboardWidgetsInclude(List<String> expected) {
        List<String> widgets = dashboard().widgetNames();
        for (String widget : expected) {
            assertTrue(widgets.contains(widget), widget + " in " + widgets);
        }
    }

    @Then("the quick launch actions are:")
    public void theQuickLaunchActionsAre(List<String> expected) {
        assertEquals(dashboard().quickLaunchActions(), expected, "Quick Launch actions");
    }

    @Then("the leave list is shown with the title {string}")
    public void theLeaveListIsShownWithTheTitle(String title) {
        assertEquals(ctx.leaveList().title(), title, "Leave list title");
        assertTrue(ctx.driver().getCurrentUrl().contains("/leave/viewLeaveList"), ctx.driver().getCurrentUrl());
    }

    @Then("the directory reports at least {int} record")
    public void theDirectoryReportsAtLeastRecord(int min) {
        assertTrue(ctx.directory().recordCount() >= min, ctx.directory().recordsText());
    }

    @Then("the directory shows at least {int} employee card")
    public void theDirectoryShowsAtLeastEmployeeCard(int min) {
        assertTrue(ctx.directory().cardCount() >= min, "Cards: " + ctx.directory().cardCount());
    }

    @Then("every directory card shows an employee name")
    public void everyDirectoryCardShowsAnEmployeeName() {
        List<String> names = ctx.directory().cardNames();
        assertTrue(!names.isEmpty(), "No cards");
        assertTrue(names.stream().allMatch(n -> !n.isBlank()), "Blank names in " + names);
    }

    @Then("the personal details title is {string}")
    public void thePersonalDetailsTitleIs(String title) {
        assertEquals(ctx.personalDetails().title(), title, "Page title");
    }

    @Then("the personal details show a first name")
    public void thePersonalDetailsShowAFirstName() {
        assertTrue(!ctx.personalDetails().firstName().isBlank(), "First name is blank");
    }
}
