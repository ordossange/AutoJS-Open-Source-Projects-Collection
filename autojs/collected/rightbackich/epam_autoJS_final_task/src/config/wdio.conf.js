exports.config = {
    runner: "local",
    specs: ["../specs/*.spec.js"],
    exclude: [],
    maxInstances: 2,
    capabilities: [
        {
            browserName: "chrome",
            "goog:chromeOptions": {
                args: [
                    "--disable-gpu",
                    "--no-sandbox",
                    "--disable-dev-shm-usage",
                ],
            },
        },
        {
            browserName: "firefox",
            "moz:firefoxOptions": {
                args: [],
            },
        },
    ],
    logLevel: "silent",
    bail: 0,
    // baseUrl: "https://www.saucedemo.com",
    waitforTimeout: 10000,
    connectionRetryTimeout: 120000,
    connectionRetryCount: 3,
    services: [["chromedriver"]],
    framework: "mocha",
    reporters: [
        "spec",
        [
            "allure",
            {
                outputDir: "allure-results",
                disableWebdriverStepsReporting: false,
                disableWebdriverScreenshotsReporting: false,
            },
        ],
    ],
    mochaOpts: {
        ui: "bdd",
        timeout: 60000,
    },
};
