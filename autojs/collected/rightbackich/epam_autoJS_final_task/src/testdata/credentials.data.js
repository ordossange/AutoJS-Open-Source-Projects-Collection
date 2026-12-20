const testCredentials = {
    // Valid credentials from SauceDemo
    validUsers: [
        {
            username: "standard_user",
            password: "secret_sauce",
            description: "Standard User",
        },
        {
            username: "problem_user",
            password: "secret_sauce",
            description: "Problem User",
        },
        {
            username: "performance_glitch_user",
            password: "secret_sauce",
            description: "Performance Glitch User",
        },
    ],

    // Test data for UC-1: Empty credentials test
    emptyCredentialsTest: {
        username: "test_user",
        password: "test_password",
        expectedError: "Username is required",
    },

    // Test data for UC-2: Missing password test
    missingPasswordTest: {
        username: "test_user",
        password: "test_password",
        expectedError: "Password is required",
    },

    // Test data for UC-3: Valid login test
    validLoginTest: [
        {
            username: "standard_user",
            password: "secret_sauce",
            expectedTitle: "Swag Labs",
        },
        {
            username: "performance_glitch_user",
            password: "secret_sauce",
            expectedTitle: "Swag Labs",
        },
    ],

    // Invalid credentials
    invalidCredentials: {
        username: "invalid_user",
        password: "invalid_password",
        expectedError: "Username and password do not match",
    },
};

module.exports = testCredentials;
