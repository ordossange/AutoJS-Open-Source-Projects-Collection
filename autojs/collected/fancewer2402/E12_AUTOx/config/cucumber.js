module.exports = {
  default: {
    require: [
      'step-definitions/**/*.js',
      'hooks/**/*.js'
    ],
    paths: [
      'features/**/*.feature'
    ],
    format: [
      'progress',
      'allure-cucumberjs/reporter'
    ],
    formatOptions: {
      resultsDir: 'allure-results'
    },
    publishQuiet: true
  }
};
