package com.orangehrm.bdd.steps;

import com.orangehrm.bdd.context.ScenarioContext;
import com.orangehrm.pages.UserMenuPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/** The user dropdown, the main menu search and the administrator access check. */
public class UserMenuSteps {

    private final ScenarioContext ctx;

    public UserMenuSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    private UserMenuPage menu() {
        return new UserMenuPage(ctx.driver());
    }

    @When("I open the user menu")
    public void iOpenTheUserMenu() {
        menu().openUserMenu();
    }

    @When("I choose {string} from the user menu")
    public void iChooseFromTheUserMenu(String item) {
        menu().choose(item);
    }

    @When("I type a new password and a different confirmation")
    public void iTypeANewPasswordAndADifferentConfirmation() {
        menu().typeMismatchedPasswords();
    }

    @When("I search the main menu for {string}")
    public void iSearchTheMainMenuFor(String term) {
        menu().searchMainMenu(term);
    }

    @When("I open the Maintenance module")
    public void iOpenTheMaintenanceModule() {
        menu().openMaintenance();
    }

    @Then("the user menu offers:")
    public void theUserMenuOffers(List<String> expected) {
        assertEquals(menu().userMenuItems(), expected, "User menu");
    }

    @Then("the About dialog mentions:")
    public void theAboutDialogMentions(List<String> labels) {
        String text = menu().aboutText();
        for (String label : labels) {
            assertTrue(text.contains(label), label + " missing in About dialog: " + text);
        }
    }

    @Then("the page card is titled {string}")
    public void thePageCardIsTitled(String title) {
        assertEquals(menu().cardTitle(), title, "Card title");
    }

    @Then("the support e-mail address is {string}")
    public void theSupportEmailAddressIs(String email) {
        assertEquals(menu().supportEmail(), email, "Support e-mail");
    }

    @Then("the password form names the user {string}")
    public void thePasswordFormNamesTheUser(String user) {
        assertEquals(menu().passwordFormUser(), user, "Password form user");
    }

    @Then("the password form shows the error {string}")
    public void thePasswordFormShowsTheError(String error) {
        assertEquals(menu().fieldError(), error, "Password form error");
    }

    @Then("the main menu shows only:")
    public void theMainMenuShowsOnly(List<String> expected) {
        assertEquals(menu().mainMenuNames(expected.size()), expected, "Main menu after search");
    }

    @Then("the access check is titled {string}")
    public void theAccessCheckIsTitled(String title) {
        assertEquals(menu().accessTitle(), title, "Access check title");
    }

    @Then("the access check asks for a password")
    public void theAccessCheckAsksForAPassword() {
        assertTrue(menu().isAccessPasswordRequested(), "Password field should be shown and enabled");
    }
}
