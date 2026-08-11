package com.example.pages;
import com.microsoft.playwright.Page;

public class LoginPage {
private final Page page;

    // Locators
    private final String usernameInput = "#username";
    private final String passwordInput = "#password";
    private final String loginButton = "button[type='submit']";
    private final String flashMessage = "#flash";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void navigateTo() {
        page.navigate("https://the-internet.herokuapp.com/login");
    }

    public void login(String username, String password) {
        page.fill(usernameInput, username);
        page.fill(passwordInput, password);
        page.click(loginButton);
    }

    public String getFlashMessageText() {
        return page.locator(flashMessage).textContent().trim();
    }

}
