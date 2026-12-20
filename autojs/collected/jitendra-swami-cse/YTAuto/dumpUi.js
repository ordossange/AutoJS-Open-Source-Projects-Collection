function dumpUi(overwrite) {
  sleep(2000);

  var output = "";

  output += "========================================\n";
  output += "AUTOJS6 UI ELEMENT DUMP\n";
  output += "========================================\n\n";

  output += "Package: " + currentPackage() + "\n\n";

  function printNodes(title, selector) {
    var nodes = selector.find();

    output += "\n";
    output += "========================================\n";
    output += title + " : " + nodes.length + "\n";
    output += "========================================\n\n";

    for (var i = 0; i < nodes.length; i++) {
      var n = nodes[i];

      var text = "";
      var desc = "";
      var id = "";
      var cls = "";

      try {
        text = n.text();
      } catch (e) {}

      try {
        desc = n.desc();
      } catch (e) {}

      try {
        id = n.id();
      } catch (e) {}

      try {
        cls = n.className();
      } catch (e) {}

      var b = n.bounds();

      var centerX = Math.round((b.left + b.right) / 2);

      var centerY = Math.round((b.top + b.bottom) / 2);

      var line = i;

      if (cls != null && String(cls).trim() != "") {
        line += " | CLASS=[" + cls + "]";
      }

      if (text != null && String(text).trim() != "") {
        line += " | TEXT=[" + text + "]";
      }

      if (desc != null && String(desc).trim() != "") {
        line += " | DESC=[" + desc + "]";
      }

      if (id != null && String(id).trim() != "") {
        line += " | ID=[" + id + "]";
      }

      line += " | BOUNDS=[" + b.left + "," + b.top + "," + b.right + "," + b.bottom + "]";

      line += " | CENTER=[" + centerX + "," + centerY + "]";

      output += line + "\n\n";
    }
  }

  // ---------- UI Element Categories ----------

  printNodes("CLICKABLE ELEMENTS", clickable(true));

  printNodes("INPUT ELEMENTS", editable(true));

  printNodes("SCROLLABLE ELEMENTS", scrollable(true));

  printNodes("CHECKABLE ELEMENTS", checkable(true));

  printNodes("FOCUSABLE ELEMENTS", focusable(true));

  printNodes("ENABLED ELEMENTS", enabled(true));

  // ---------- End ----------

  output += "\n========================================\n";

  output += "END OF UI DUMP\n";

  output += "========================================\n";

  // ---------- Save ----------

  var basePath = "/sdcard/AutoJs6_UI_Dump.txt";

  var filePath = basePath;

  // Create a new numbered file

  if (!overwrite) {
    var counter = 1;

    while (files.exists(filePath)) {
      filePath = "/sdcard/AutoJs6_UI_Dump_" + counter + ".txt";

      counter++;
    }
  }

  files.write(filePath, output);

  toast("UI save->" + filePath);

  return filePath;
}

// ---------- Export ----------

module.exports = {
  dumpUi: dumpUi,
};
