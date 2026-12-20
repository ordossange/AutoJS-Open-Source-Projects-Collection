function openSpinner(n, spinnerSelector, timeout) {
  let selector = spinnerSelector || (() => className("android.widget.Spinner"));
  let spinners = selector().find(timeout || 10000);
  let count = spinners.size();

  if (count === 0) {
    log("No spinners found.");
    toast("No spinners found.");
    return;
  }

  if (n < 0 || n >= count) {
    let message = "Spinner index out of range: " + n;
    log(message);
    toast(message);
    return;
  }

  if (n !== undefined && n !== null) {
    spinners.get(n).click();
    log("Clicked spinner at index: " + n + " ( Total Spinners: " + count + ")");
    toast("Clicked spinner at index: " + n + " ( Total Spinners: " + count + ")");
  }
  log("Total Spinners returned: " + count);
  toast("Total Spinners returned: " + count);
  return spinners;
}
// let [monthSpinner, genderSpinner] = openSpinner();
// monthSpinner.click();
module.exports = { openSpinner };
