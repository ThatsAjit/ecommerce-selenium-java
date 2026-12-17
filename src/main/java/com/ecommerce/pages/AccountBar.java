package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Navigation-bar account controls shared by every store page: Sign up and Log in modals, the welcome
 * link, Log out and the Contact modal. The store reloads the page after a successful login.
 */
public class AccountBar extends BasePage {
    private static final By SIGN_UP_LINK = By.id("signin2");
    private static final By LOG_IN_LINK = By.id("login2");
    private static final By LOG_OUT_LINK = By.id("logout2");
    private static final By WELCOME = By.id("nameofuser");
    private static final By SIGN_UP_MODAL = By.id("signInModal");
    private static final By SIGN_UP_USERNAME = By.id("sign-username");
    private static final By SIGN_UP_PASSWORD = By.id("sign-password");
    private static final By SIGN_UP_SUBMIT = By.cssSelector("#signInModal button.btn-primary");
    private static final By LOG_IN_MODAL = By.id("logInModal");
    private static final By LOG_IN_USERNAME = By.id("loginusername");
    private static final By LOG_IN_PASSWORD = By.id("loginpassword");
    private static final By LOG_IN_SUBMIT = By.cssSelector("#logInModal button.btn-primary");
    private static final By CONTACT_LINK = By.cssSelector("a[data-target='#exampleModal']");
    private static final By CONTACT_MODAL = By.id("exampleModal");
    private static final By CONTACT_EMAIL = By.id("recipient-email");
    private static final By CONTACT_NAME = By.id("recipient-name");
    private static final By CONTACT_MESSAGE = By.id("message-text");
    private static final By CONTACT_SEND = By.cssSelector("#exampleModal button.btn-primary");

    public AccountBar(WebDriver driver) {
        super(driver);
    }

    /** Opens the Sign up modal, submits the form and returns the alert text. The modal closes itself on success. */
    public String signUp(String username, String password) {
        waitForNoOpenModal();
        click(SIGN_UP_LINK);
        waitForVisible(SIGN_UP_MODAL);
        type(SIGN_UP_USERNAME, username);
        type(SIGN_UP_PASSWORD, password);
        click(SIGN_UP_SUBMIT);
        String alert = acceptAlert();
        if (!alert.equals("Sign up successful.")) {
            closeModal(SIGN_UP_MODAL);
        }
        return alert;
    }

    /**
     * Opens the Log in modal and submits the form. A successful login reloads the page and shows the welcome
     * link; a failure raises an alert, whose text is returned (empty string on success).
     */
    public String logIn(String username, String password) {
        waitForNoOpenModal();
        click(LOG_IN_LINK);
        waitForVisible(LOG_IN_MODAL);
        type(LOG_IN_USERNAME, username);
        type(LOG_IN_PASSWORD, password);
        click(LOG_IN_SUBMIT);
        if (isJsAlertPresent()) {
            String alert = acceptAlert();
            closeModal(LOG_IN_MODAL);
            return alert;
        }
        waitForVisible(WELCOME);
        return "";
    }

    public AccountBar logOut() {
        click(LOG_OUT_LINK);
        waitForVisible(LOG_IN_LINK);
        return this;
    }

    /** Opens the Contact modal, fills it in and sends; returns the alert text. */
    public String sendContactMessage(String email, String name, String message) {
        click(CONTACT_LINK);
        waitForVisible(CONTACT_MODAL);
        type(CONTACT_EMAIL, email);
        type(CONTACT_NAME, name);
        type(CONTACT_MESSAGE, message);
        click(CONTACT_SEND);
        return acceptAlert();
    }

    public String welcomeText() {
        return text(WELCOME);
    }

    public boolean isLogOutShown() {
        return driver.findElement(LOG_OUT_LINK).isDisplayed();
    }

    public boolean isLogInShown() {
        return waitForVisible(LOG_IN_LINK).isDisplayed();
    }

    /**
     * Bootstrap ignores a "show" while the previous modal is still fading out, and the alert that follows a
     * sign-up fires mid-transition. The body keeps "modal-open" until the fade has finished, so wait for that.
     */
    private void waitForNoOpenModal() {
        waitUntil(d -> !((JavascriptExecutor) d).executeScript("return document.body.classList.contains('modal-open')").equals(Boolean.TRUE));
    }

    /** Closes a modal that stayed open after a failed submit, so the next navigation-bar click is not blocked by the backdrop. */
    private void closeModal(By modal) {
        waitForVisible(modal).findElement(By.cssSelector("button.close")).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modal));
    }
}
