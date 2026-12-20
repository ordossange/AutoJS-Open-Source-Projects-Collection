app.launchApp("YouTube");

/*
function openSpinner(n, spinnerSelector) {
  let selector = spinnerSelector || (() => className("android.widget.Spinner"));
  let spinners = selector().find(3000);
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

  spinners.get(n).click();
  log("Clicked spinner at index: " + n + " ( Total Spinners: " + count + ")");
  toast("Clicked spinner at index: " + n + " ( Total Spinners: " + count + ")");
}

openSpinner(0);
*/
