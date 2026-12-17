package com.ecommerce.bdd.steps;

import com.ecommerce.pages.AccountBar;
import com.ecommerce.bdd.context.ScenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class AccountSteps {
    private static final String PASSWORD = "Portfolio#1";
    private final ScenarioContext ctx;

    public AccountSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    private AccountBar bar() {
        return new AccountBar(ctx.driver());
    }

    @When("I sign up as a new user")
    public void iSignUpAsANewUser() {
        ctx.setUsername("pf" + System.currentTimeMillis() + (int) (Math.random() * 1000));
        ctx.setLastAlert(bar().signUp(ctx.username(), PASSWORD));
    }

    @When("I sign up again with the same username")
    public void iSignUpAgainWithTheSameUsername() {
        ctx.setLastAlert(bar().signUp(ctx.username(), PASSWORD));
    }

    @When("I log in as that user")
    public void iLogInAsThatUser() {
        ctx.setLastAlert(bar().logIn(ctx.username(), PASSWORD));
    }

    @When("I log in as that user with the password {string}")
    public void iLogInAsThatUserWithThePassword(String password) {
        ctx.setLastAlert(bar().logIn(ctx.username(), password));
    }

    @When("I log in as an unknown user")
    public void iLogInAsAnUnknownUser() {
        ctx.setLastAlert(bar().logIn("nobody-" + System.currentTimeMillis(), PASSWORD));
    }

    @When("I log out")
    public void iLogOut() {
        bar().logOut();
    }

    @When("I send a contact message from {string} named {string} saying {string}")
    public void iSendAContactMessage(String email, String name, String message) {
        ctx.setLastAlert(bar().sendContactMessage(email, name, message));
    }

    @Then("the navigation bar welcomes the user")
    public void theNavigationBarWelcomesTheUser() {
        assertEquals(bar().welcomeText(), "Welcome " + ctx.username(), "Welcome link");
    }

    @Then("the Log out link is shown")
    public void theLogOutLinkIsShown() {
        assertTrue(bar().isLogOutShown(), "Log out link is shown");
    }

    @Then("the Log out link is hidden")
    public void theLogOutLinkIsHidden() {
        assertFalse(bar().isLogOutShown(), "Log out link is hidden");
    }

    @Then("the Log in link is shown")
    public void theLogInLinkIsShown() {
        assertTrue(bar().isLogInShown(), "Log in link is shown");
    }
}
