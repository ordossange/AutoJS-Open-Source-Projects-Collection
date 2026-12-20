const el = document.getElementById("evaluation");
fetch("/api/evaluation")
  .then(async (r) => {
    if (!r.ok) throw Error("Saved evaluation unavailable");
    return r.json();
  })
  .then((p) => {
    el.textContent = "";
    const h = document.createElement("h2");
    h.textContent = (p.accuracy * 100).toFixed(2) + "% test accuracy";
    el.append(h);
    const info = document.createElement("p");
    info.textContent = `${p.test_records} test records · ${p.test_journeys} held-out journeys`;
    el.append(info);
    const t = document.createElement("table");
    for (const row of [
      ["Actual / predicted", ...p.labels],
      ...p.confusion_matrix.map((r, i) => [p.labels[i], ...r]),
    ]) {
      const tr = t.insertRow();
      for (const v of row) tr.insertCell().textContent = v;
    }
    el.append(t);
    const note = document.createElement("p");
    note.textContent =
      "Prediction accuracy on simulated data; not a safety certification.";
    el.append(note);
  })
  .catch((e) => (el.textContent = e.message));
