module.exports = {
    greetingPrefix: 'Hello',
    test() {
        /* e.g. "Hello, RichAuto 6.4.1" */
        toastLog(`${this.greetingPrefix}, ${context.getString(R.strings.app_name)} `);
    },
};