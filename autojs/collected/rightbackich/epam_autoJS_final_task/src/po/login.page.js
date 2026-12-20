class LoginPage {
    get usernameInput() {
        return $('input[data-test="username"]');
    }
    get passwordInput() {
        return $('input[data-test="password"]');
    }

    get loginButton() {
        return $('input[data-test="login-button"]');
    }

    get errorMessage() {
        return $('[data-test="error"]');
    }

    get errorCloseButton() {
        return $("button.error-button");
    }

    async open() {
        await browser.url("https://www.saucedemo.com");
    }

    /**
     * Enter username
     * @param {string} username - Username to enter
     */
    async enterUsername(username) {
        await this.usernameInput.waitForDisplayed();
        await this.usernameInput.setValue(username);
        console.log(`Entered username: ${username}`);
    }

    /**
     * Enter password
     * @param {string} password - Password to enter
     */
    async enterPassword(password) {
        await this.passwordInput.waitForDisplayed();
        await this.passwordInput.setValue(password);
    }

    /**
     * Clear username field
     */
    async clearUsername() {
        await this.usernameInput.clearValue();
    }

    /**
     * Clear password field
     */
    async clearPassword() {
        await this.passwordInput.clearValue();
    }

    /**
     * Click login button
     */
    async clickLogin() {
        await this.loginButton.click();
    }

    /**
     * Get error message text
     * @returns {Promise<string>} Error message text
     */
    async getErrorMessage() {
        await this.errorMessage.waitForDisplayed();
        const errorText = await this.errorMessage.getText();
        console.log(errorText);
        return errorText;
    }

    /**
     * Check if error message is displayed
     * @returns {Promise<boolean>} True if error is displayed
     */
    async isErrorDisplayed() {
        return await this.errorMessage.isDisplayed();
    }

    /**
     * Perform login with credentials
     * @param {string} username - Username
     * @param {string} password - Password
     */
    async login(username, password) {
        await this.enterUsername(username);
        await this.enterPassword(password);
        await this.clickLogin();
    }

    /**
     * Verify specific error message is displayed
     * @param {string} expectedMessage - Expected error message
     */
    async verifyErrorMessage(expectedMessage) {
        const actualMessage = await this.getErrorMessage();
        expect(actualMessage).toHaveTextContaining(expectedMessage);
    }
}

module.exports = new LoginPage();
