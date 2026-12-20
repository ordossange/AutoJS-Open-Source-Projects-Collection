let { dumpUi } = require(files.path("dumpUi.js"));
let { openSpinner } = require(files.path("openSpinners.js"));
let Clicker = require(files.path("clicker.js"));
let Finder = require(files.path("nodeFinder.js"));
let Utils = require(files.path("Utils.js"));

// ---------- Input Field ----------

function setField(selector, name, value, timeout) {
  let field = Finder.findNode(selector, name, timeout);

  if (!field) {
    return false;
  }

  Utils.randomSleep();

  field.setText(value);

  log(name + " = " + value);

  return true;
}

// ---------- YouTube ----------

app.launchApp("YouTube");

Utils.poll(
  () => Clicker.clickDesc("You", 2000, 0, 0),
  () => Finder.verifyDesc("Accounts", 1000),
  1000,
  30000,
  10,
);

Utils.poll(
  () => Clicker.clickDesc("Accounts", 2000, 0, 0),
  () => Finder.verifyDesc("Add account", 1000),
  1000,
  30000,
  10,
);

Utils.poll(
  () => Clicker.clickDesc("Add account", 2000, 0, 0),
  () => Finder.verifyTextContains("Password", 1000),
  1000,
  30000,
  10,
);

Utils.poll(
  () => Clicker.clickTextContains("Password", 2000, 0, 0),
  () => Finder.verifyId("com.android.systemui:id/lockPassword", 1000),
  1000,
  30000,
  10,
);

// ---------- Password ----------
Utils.poll(
  () => Finder.verifyId("com.android.systemui:id/lockPassword", 1000) && input("123123"),
  () => Finder.verifyTextContains("Create", 1000),
  1000,
  30000,
  10,
);

// ---------- Create Account ----------
Utils.poll(
  () => Clicker.clickTextContains("Create", 2000, 0, 0),
  () => Finder.verifyTextContains("use", 1000),
  1000,
  30000,
  10,
);

// ---------- Use ----------
Utils.poll(
  () => Clicker.clickTextContains("use", 2000, 0, 0),
  () => Finder.verifyId("firstName", 1000),
  1000,
  30000,
  10,
);

// ---------- Name ----------

setField(() => id("firstName"), "First Name", "Rahul");

setField(() => id("lastName"), "Last Name", "Sen");

Clicker.clickText("Next", 2000, 0, 0);

// Utils.poll(
//   () => Clicker.clickText("Next", 2000, 0, 0),
//   () => Finder.verifyClass("android.widget.Spinner", 1000),
//   1000,
//   30000,
//   10,
// );

//----- Code below 👇🏻 isn't Refactored -----
Finder.verifyClass("android.widget.Spinner", 30000);
let spinners = openSpinner(undefined, undefined, 30000);
Utils.randomSleep();

spinners[0].click(); // month spinner
Clicker.clickText("June", 30000);

Utils.randomSleep();
spinners[1].click(); // gender spinner
Clicker.clickText("Female", 30000);

setField(() => id("day"), "Day", "25");

setField(() => id("year"), "Year", "1996");

Clicker.clickText("Next", 2000, 0, 0);

Utils.poll(
  () => Clicker.clickText("Next", 2000, 0, 0),
  () => Finder.verifyClass("android.widget.RadioButton", 1000) || Finder.verifyClass("android.widget.EditText", 1000),
  1000,
  30000,
  10,
);

//---- under testing ----

log("Wait for either radio or input.");

function waitForAny(selectors, timeout, retryTimeGap) {
  timeout = timeout || 30000;
  retryTimeGap = retryTimeGap || 1000;

  let startTime = Date.now();

  while (Date.now() - startTime < timeout) {
    for (let i = 0; i < selectors.length; i++) {
      if (selectors[i].selector().exists()) {
        return selectors[i].name;
      }
    }

    sleep(retryTimeGap);
  }

  return null;
}

let screen = waitForAny(
  [
    {
      name: "radio",
      selector: () => className("android.widget.RadioButton"),
    },
    {
      name: "input",
      selector: () => className("android.widget.EditText"),
    },
  ],
  30000,
  500,
);

if (screen === "radio") {
  let radioBTNs = className("android.widget.RadioButton").find(9000);

  let firstRadio = radioBTNs[0];
  Utils.randomSleep();

  let selectionElements = idContains("selection").find(2000);
  let firstSelection = selectionElements[0];
  //let mailSelected = firstSelection?.text();

  log("firstRadio clicked" + firstSelection);
  toast("firstRadio Clicked" + firstSelection);

  firstRadio.click();
}

if (screen === "input") {
  setField(() => className("android.widget.EditText"), "Gmail", "rahulsenhhjsm@gmail.com", 30000);
}

Clicker.clickText("Next", 30000);
Utils.randomSleep();

Finder.verifyId("password", 30000);

setField(() => className("android.widget.EditText"), "Password", "hhjsm001", 30000);
Clicker.clickText("Next", 30000);

Utils.randomSleep();

dumpUi();

toast("New Screen Analysis Done");
