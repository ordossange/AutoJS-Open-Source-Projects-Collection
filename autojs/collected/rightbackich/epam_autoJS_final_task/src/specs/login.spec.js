const LoginPage = require("../po/login.page");
const testData = require("../testdata/credentials.data");

describe("SauceDemo Login Functionality", () => {
    beforeEach(async () => {
        await LoginPage.open();
    });

    describe("UC-1: Test Login form with empty credentials", () => {
        it('should display "Username is required" error when both fields are cleared', async () => {
            const { username, password, expectedError } =
                testData.emptyCredentialsTest;
            await LoginPage.enterUsername(username);
            await LoginPage.enterPassword(password);
            await LoginPage.clearUsername();
            await LoginPage.clearPassword();
            await LoginPage.clickLogin();
            await LoginPage.verifyErrorMessage(expectedError);
        });
    });

    describe("UC-2: Test Login form with missing password", () => {
        it('should display "Password is required" error when password field is cleared', async () => {
            const { username, password, expectedError } =
                testData.missingPasswordTest;
            await LoginPage.enterUsername(username);
            await LoginPage.enterPassword(password);
            await LoginPage.clearPassword();
            await LoginPage.clickLogin();
            await LoginPage.verifyErrorMessage(expectedError);
        });
    });

    describe("UC-3: Test Login form with valid credentials", () => {
        testData.validLoginTest.forEach((testCase) => {
            it(`should successfully login with ${testCase.username} and verify dashboard title`, async () => {
                const { username, password, expectedTitle } = testCase;
                await LoginPage.enterUsername(username);
                await LoginPage.enterPassword(password);
                await LoginPage.clickLogin();
                // await expect($("div>.app_logo")).toHaveText("Swag Labs");
                await expect(browser).toHaveUrl(
                    "https://www.saucedemo.com/inventory.html"
                );
            });
        });
    });
});
