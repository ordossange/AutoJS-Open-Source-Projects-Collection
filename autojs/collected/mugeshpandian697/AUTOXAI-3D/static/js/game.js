import * as T from "three";
const $ = (id) => document.getElementById(id),
  host = $("game");
async function main() {
  const data = await fetch("/static/map.json").then((r) => {
    if (!r.ok) throw Error("Map unavailable");
    return r.json();
  });
  const scene = new T.Scene();
  scene.background = new T.Color(0x9acfee);
  scene.fog = new T.Fog(0x9acfee, 130, 450);
  const camera = new T.PerspectiveCamera(60, 1, 0.1, 800),
    renderer = new T.WebGLRenderer({
      antialias: true,
      powerPreference: "low-power",
    });
  renderer.setPixelRatio(Math.min(1, window.devicePixelRatio));
  host.appendChild(renderer.domElement);
  function resize() {
    renderer.setSize(host.clientWidth, host.clientHeight);
    camera.aspect = host.clientWidth / host.clientHeight;
    camera.updateProjectionMatrix();
  }
  resize();
  window.addEventListener("resize", resize);
  scene.add(new T.HemisphereLight(0xffffff, 0x64745a, 2));
  let sun = new T.DirectionalLight(0xffffff, 2);
  sun.position.set(-50, 100, 30);
  scene.add(sun);
  const geo = new T.BoxGeometry(1, 1, 1),
    mats = new Map();
  function box(w, h, d, c, x, y, z, p = scene) {
    if (!mats.has(c)) mats.set(c, new T.MeshStandardMaterial({ color: c }));
    let m = new T.Mesh(geo, mats.get(c));
    m.scale.set(w, h, d);
    m.position.set(x, y, z);
    p.add(m);
    return m;
  }
  const nodes = data.nodes,
    edges = data.edges,
    adj = {};
  const dist = (a, b) => Math.hypot(a[0] - b[0], a[1] - b[1]);
  for (let [a, b, two] of edges) {
    (adj[a] ??= []).push(String(b));
    if (two) (adj[b] ??= []).push(String(a));
  }
  box(1500, 0.2, 1500, 0x8caf79, 0, -0.2, 0);
  function strip(a, b, w, y, c) {
    let d = dist(a, b);
    if (d < 0.01) return;
    let m = box(w, 0.035, d + 0.15, c, (a[0] + b[0]) / 2, y, (a[1] + b[1]) / 2);
    m.rotation.y = Math.atan2(b[0] - a[0], b[1] - a[1]);
    return m;
  }
  for (let [a, b] of edges) {
    let p = nodes[a],
      q = nodes[b];
    strip(p, q, 9, 0.015, 0xc0c4c0);
    strip(p, q, 7, 0.045, 0x50565b);
    let d = dist(p, q);
    for (let k = 3; k < d - 3; k += 9) {
      let u = k / d,
        v = Math.min(1, (k + 3) / d);
      strip(
        [p[0] + (q[0] - p[0]) * u, p[1] + (q[1] - p[1]) * u],
        [p[0] + (q[0] - p[0]) * v, p[1] + (q[1] - p[1]) * v],
        0.12,
        0.075,
        0xe7e7db,
      );
    }
  }
  for (const id of Object.keys(adj)) {
    if ((adj[id] || []).length < 2) continue;
    const [x, z] = nodes[id];
    const m = new T.Mesh(
      new T.CircleGeometry(3.5, 24),
      new T.MeshStandardMaterial({ color: 0x50565b }),
    );
    m.rotation.x = -Math.PI / 2;
    m.position.set(x, 0.065, z);
    scene.add(m);
  }
  // Lightweight decorative geometry, preserving original map footprints.
  const cylinder = new T.CylinderGeometry(1, 1, 1, 12),
    ball = new T.IcosahedronGeometry(1, 1);
  function mesh(geometry, c, x, y, z, sx, sy, sz, parent = scene) {
    if (!mats.has(c)) mats.set(c, new T.MeshStandardMaterial({ color: c }));
    const m = new T.Mesh(geometry, mats.get(c));
    m.position.set(x, y, z);
    m.scale.set(sx, sy, sz);
    parent.add(m);
    return m;
  }
  const palette = [0xe4c6a0, 0x9ebfce, 0xd6a29a, 0xe5dfc5, 0xb0c6a5];
  // Correct footprint orientation: shape Y is negative world Z before rotation.
  for (let [i, b] of data.buildings.entries()) {
    let shape = new T.Shape();
    b.points.forEach(([x, z], j) =>
      j ? shape.lineTo(x, -z) : shape.moveTo(x, -z),
    );
    shape.closePath();
    let h = b.height,
      g = new T.ExtrudeGeometry(shape, { depth: h, bevelEnabled: false });
    g.rotateX(-Math.PI / 2);
    scene.add(
      new T.Mesh(g, new T.MeshStandardMaterial({ color: palette[i % 5] })),
    );
    let roof = new T.ShapeGeometry(shape);
    roof.rotateX(-Math.PI / 2);
    let rm = new T.Mesh(
      roof,
      new T.MeshStandardMaterial({
        color: [0x794b40, 0x47596a, 0x625a52][i % 3],
        side: T.DoubleSide,
      }),
    );
    rm.position.y = h + 0.06;
    scene.add(rm);
    if (i > 350) continue;
    let xs = b.points.map((p) => p[0]),
      zs = b.points.map((p) => p[1]),
      cx = (Math.min(...xs) + Math.max(...xs)) / 2,
      cz = (Math.min(...zs) + Math.max(...zs)) / 2;
    let area = b.points.reduce((s, p, k) => {
      let q = b.points[(k + 1) % b.points.length];
      return s + p[0] * q[1] - q[0] * p[1];
    }, 0);
    for (let k = 0; k < b.points.length; k++) {
      let a = b.points[k],
        q = b.points[(k + 1) % b.points.length],
        dx = q[0] - a[0],
        dz = q[1] - a[1],
        len = Math.hypot(dx, dz);
      if (len < 3) continue;
      let nx = (Math.sign(area) * dz) / len,
        nz = (-Math.sign(area) * dx) / len,
        rot = Math.atan2(-dz, dx);
      for (let y = 1.8; y < h - 0.5 && y < 14; y += 3)
        for (let t = 1.5; t < len - 1; t += 3.5) {
          let x = a[0] + (dx * t) / len,
            z = a[1] + (dz * t) / len;
          let m = box(1.65, 1.5, 0.12, 0xf4e9d6, x + nx * 0.1, y, z + nz * 0.1);
          m.rotation.y = rot;
          let w = box(
            1.35,
            1.2,
            0.12,
            0x354f60,
            x + nx * 0.19,
            y,
            z + nz * 0.19,
          );
          w.rotation.y = rot;
          let bar = box(
            0.07,
            1.2,
            0.12,
            0xd9e3e5,
            x + nx * 0.27,
            y,
            z + nz * 0.27,
          );
          bar.rotation.y = rot;
        }
      if (k === 0 && h > 2.5) {
        let m = box(
          1.2,
          2.2,
          0.15,
          0x654b39,
          (a[0] + q[0]) / 2 + nx * 0.15,
          1.1,
          (a[1] + q[1]) / 2 + nz * 0.15,
        );
        m.rotation.y = rot;
      }
    }
    // Add a pitched roof only on approximately rectangular footprints.
    let w = Math.max(...xs) - Math.min(...xs),
      d = Math.max(...zs) - Math.min(...zs);
    if (
      h < 12 &&
      w > 3 &&
      d > 3 &&
      Math.abs(area) / 2 > w * d * 0.96 &&
      b.points.every(
        ([x, z]) =>
          (Math.abs(x - Math.min(...xs)) < 0.15 ||
            Math.abs(x - Math.max(...xs)) < 0.15) &&
          (Math.abs(z - Math.min(...zs)) < 0.15 ||
            Math.abs(z - Math.max(...zs)) < 0.15),
      )
    ) {
      let rise = Math.min(w * 0.28, 3),
        v = new Float32Array([
          -w / 2,
          0,
          -d / 2,
          0,
          rise,
          -d / 2,
          0,
          rise,
          d / 2,
          -w / 2,
          0,
          -d / 2,
          0,
          rise,
          d / 2,
          -w / 2,
          0,
          d / 2,
          w / 2,
          0,
          -d / 2,
          w / 2,
          0,
          d / 2,
          0,
          rise,
          d / 2,
          w / 2,
          0,
          -d / 2,
          0,
          rise,
          d / 2,
          0,
          rise,
          -d / 2,
          -w / 2,
          0,
          -d / 2,
          w / 2,
          0,
          -d / 2,
          0,
          rise,
          -d / 2,
          -w / 2,
          0,
          d / 2,
          0,
          rise,
          d / 2,
          w / 2,
          0,
          d / 2,
        ]);
      let rg = new T.BufferGeometry();
      rg.setAttribute("position", new T.BufferAttribute(v, 3));
      rg.computeVertexNormals();
      let r = new T.Mesh(
        rg,
        new T.MeshStandardMaterial({ color: 0x79534b, side: T.DoubleSide }),
      );
      r.position.set(cx, h + 0.08, cz);
      scene.add(r);
    }
  }
  function car(c) {
    let g = new T.Group();
    scene.add(g);
    box(1.85, 0.55, 4.2, c, 0, 0.62, 0, g);
    box(1.75, 0.22, 3.9, c, 0, 0.96, 0, g);
    box(1.48, 0.55, 1.95, 0x294959, 0, 1.23, -0.25, g);
    box(1.5, 0.12, 1.6, c, 0, 1.55, -0.25, g);
    for (let x of [-0.96, 0.96])
      for (let z of [-1.3, 1.3]) {
        let w = mesh(cylinder, 0x20252a, x, 0.4, z, 0.4, 0.32, 0.4, g);
        w.rotation.z = Math.PI / 2;
        let hub = mesh(
          cylinder,
          0xaab5bc,
          x * 1.15,
          0.4,
          z,
          0.21,
          0.045,
          0.21,
          g,
        );
        hub.rotation.z = Math.PI / 2;
      }
    for (let x of [-0.65, 0.65]) {
      box(0.48, 0.19, 0.09, 0xfff2cb, x, 0.75, 2.12, g);
      box(0.48, 0.19, 0.09, 0xc72d35, x, 0.75, -2.12, g);
    }
    box(0.75, 0.17, 0.09, 0x263039, 0, 0.55, 2.12, g);
    box(0.55, 0.15, 0.09, 0xe5e7df, 0, 0.55, -2.12, g);
    return g;
  }
  // Clouds are decorative and do not enter the sensor system.
  for (let i = 0; i < 14; i++) {
    let x = Math.sin(i * 2.4) * 210,
      z = Math.cos(i * 2.4) * 210;
    for (let j = 0; j < 3; j++)
      mesh(ball, 0xf4f8fc, x + j * 9, 65 + (i % 4) * 5, z, 12, 4, 7);
  }
  function plan(start, end) {
    let open = new Set([start]),
      g = { [start]: 0 },
      prev = {};
    while (open.size) {
      let a = [...open].reduce((a, b) =>
        g[a] + dist(nodes[a], nodes[end]) < g[b] + dist(nodes[b], nodes[end])
          ? a
          : b,
      );
      if (a === end) {
        let r = [a];
        while (prev[a] != null) {
          a = prev[a];
          r.unshift(a);
        }
        return r;
      }
      open.delete(a);
      for (let b of adj[a] || []) {
        let v = g[a] + dist(nodes[a], nodes[b]);
        if (v < (g[b] ?? Infinity)) {
          g[b] = v;
          prev[b] = a;
          open.add(b);
        }
      }
    }
    return [];
  }
  const ids = Object.keys(adj),
    start = ids.reduce((a, b) =>
      dist(nodes[a], [0, 0]) < dist(nodes[b], [0, 0]) ? a : b,
    ),
    ego = car(0x199e99);
  let current = start,
    dest = null,
    route = [],
    curve = null,
    progress = 0,
    speed = 0,
    active = false,
    view = 0,
    last = "",
    time = 0,
    arrived = false;
  ego.position.set(nodes[start][0], 0, nodes[start][1]);
  function path(ids) {
    let p = ids.map((i) => new T.Vector3(nodes[i][0], 0, nodes[i][1])),
      c = new T.CurvePath();
    for (let i = 0; i < p.length - 1; i++) {
      let a = p[i],
        b = p[i + 1],
        s = i
          ? Math.min(4, a.distanceTo(b) * 0.25, a.distanceTo(p[i - 1]) * 0.25)
          : 0,
        e =
          i < p.length - 2
            ? Math.min(4, a.distanceTo(b) * 0.25, b.distanceTo(p[i + 2]) * 0.25)
            : 0;
      let u = a.clone().lerp(b, s / a.distanceTo(b)),
        v = b.clone().lerp(a, e / a.distanceTo(b));
      c.add(new T.LineCurve3(u, v));
      if (e) {
        let w = b.clone().lerp(p[i + 2], e / b.distanceTo(p[i + 2]));
        c.add(new T.QuadraticBezierCurve3(v, b, w));
      }
    }
    return c;
  }
  const signals = [];
  for (let id of ids
    .filter((i) => (adj[i]?.length || 0) >= 3)
    .filter((_, i) => i % 5 === 0)
    .slice(0, 30)) {
    let [x, z] = nodes[id],
      g = new T.Group();
    scene.add(g);
    g.position.set(x + 4.5, 0, z + 4.5);
    box(0.18, 4, 0.18, 0x333940, 0, 2, 0, g);
    box(0.65, 1.5, 0.5, 0x171c22, 0, 4.2, 0, g);
    let lamps = [0xff3030, 0xffb522, 0x22e85a].map((c, i) => {
      let m = box(0.43, 0.37, 0.53, c, 0, 4.7 - i * 0.49, 0, g);
      m.material = m.material.clone();
      return m;
    });
    signals.push({ id, x, z, lamps, phase: 0 });
  }
  for (const l of signals) {
    for (const n of adj[l.id] || []) {
      const a = nodes[l.id],
        b = nodes[n],
        d = dist(a, b);
      if (d < 14) continue;
      const dx = (b[0] - a[0]) / d,
        dz = (b[1] - a[1]) / d;
      for (let k = -3; k <= 3; k++) {
        let m = box(
          0.43,
          0.025,
          2.1,
          0xf4f4e9,
          a[0] + dx * 6 - dz * k * 0.85,
          0.105,
          a[1] + dz * 6 + dx * k * 0.85,
        );
        m.rotation.y = Math.atan2(dx, dz);
      }
    }
  }
  const bounds = data.buildings.map((b) => {
    let x = b.points.map((p) => p[0]),
      z = b.points.map((p) => p[1]);
    return [Math.min(...x), Math.max(...x), Math.min(...z), Math.max(...z)];
  });
  function clearTree(x, z) {
    if (
      bounds.some(
        (b) => x > b[0] - 2 && x < b[1] + 2 && z > b[2] - 2 && z < b[3] + 2,
      )
    )
      return false;
    return !edges.some(([a, b]) => {
      let p = nodes[a],
        q = nodes[b],
        dx = q[0] - p[0],
        dz = q[1] - p[1],
        u = T.MathUtils.clamp(
          ((x - p[0]) * dx + (z - p[1]) * dz) / (dx * dx + dz * dz || 1),
          0,
          1,
        );
      return Math.hypot(x - p[0] - u * dx, z - p[1] - u * dz) < 6.2;
    });
  }
  let treeCount = 0;
  for (let i = 0; i < edges.length && treeCount < 100; i += 2) {
    let [a, b] = edges[i],
      p = nodes[a],
      q = nodes[b],
      d = dist(p, q);
    if (d < 12) continue;
    let x = (p[0] + q[0]) / 2 - ((q[1] - p[1]) / d) * 8,
      z = (p[1] + q[1]) / 2 + ((q[0] - p[0]) / d) * 8;
    if (!clearTree(x, z)) continue;
    mesh(cylinder, 0x78543b, x, 1.5, z, 0.22, 3, 0.22);
    mesh(ball, 0x428b4b, x, 3.6, z, 1.7, 2, 1.7);
    treeCount++;
  }
  // TRAFFIC_PATCH_V22
  const traffic = [];
  const directed = edges
    .flatMap(([a, b, two]) =>
      two
        ? [
            [String(a), String(b)],
            [String(b), String(a)],
          ]
        : [[String(a), String(b)]],
    )
    .filter(([a, b]) => dist(nodes[a], nodes[b]) > 1);
  function lanePoint(c, u) {
    let p = c.getPointAt(u),
      f = c.getTangentAt(u);
    return p.add(new T.Vector3(-f.z, 0, f.x).multiplyScalar(1.75));
  }
  function makeTrafficRoute(a, b) {
    let r = [a, b];
    for (let i = 0; i < 45; i++) {
      let next = (adj[b] || [])
        .map(String)
        .filter((n) => n !== a && dist(nodes[b], nodes[n]) > 1);
      if (!next.length) break;
      let n = next[Math.floor(Math.random() * next.length)];
      r.push(n);
      a = b;
      b = n;
    }
    return path(r);
  }
  function placeTraffic(t, initial = false) {
    let choices = directed.filter(([a, b]) => {
      let d = dist(nodes[a], [ego.position.x, ego.position.z]);
      return initial ? d > 12 && d < 180 : d > 100;
    });
    if (!choices.length)
      choices = directed.filter(
        ([a]) => dist(nodes[a], [ego.position.x, ego.position.z]) > 15,
      );
    for (let i = 0; i < 60 && choices.length; i++) {
      let [a, b] = choices[Math.floor(Math.random() * choices.length)],
        c = makeTrafficRoute(a, b),
        len = c.getLength();
      if (len < 2) continue;
      let p = Math.min(len * 0.4, 3),
        pos = lanePoint(c, p / len);
      if (
        pos.distanceTo(ego.position) < 10 ||
        traffic.some(
          (o) => o !== t && o.g.visible && o.g.position.distanceTo(pos) < 7,
        )
      )
        continue;
      t.c = c;
      t.p = p;
      t.g.position.copy(pos);
      let f = c.getTangentAt(p / len);
      t.g.rotation.y = Math.atan2(f.x, f.z);
      t.g.visible = true;
      return;
    }
    t.g.visible = false;
  }
  for (let i = 0; i < 24; i++) {
    let g = car([0xd8dce0, 0x9c4540, 0x426c9c, 0xd6a44d, 0x424b55][i % 5]);
    g.visible = false;
    let t = { g, c: null, p: 0, v: 0, target: 5 + (i % 4) };
    traffic.push(t);
    placeTraffic(t, true);
  }
  const actors = [];
  for (let i = 0; i < Math.min(6, signals.length); i++) {
    let l = signals[i],
      g = new T.Group();
    scene.add(g);
    let animal = i % 3 === 2;
    box(
      animal ? 1 : 0.45,
      animal ? 0.5 : 1.1,
      0.45,
      animal ? 0x9a7048 : 0xd5a74b,
      0,
      animal ? 0.55 : 0.9,
      0,
      g,
    );
    box(
      0.35,
      0.35,
      0.35,
      0xd4b293,
      animal ? 0.55 : 0,
      animal ? 0.9 : 1.6,
      0,
      g,
    );
    actors.push({ g, l, animal });
  }
  const ctx = $("map").getContext("2d"),
    W = 340,
    H = 280,
    all = Object.values(nodes),
    minX = Math.min(...all.map((p) => p[0])),
    maxX = Math.max(...all.map((p) => p[0])),
    minZ = Math.min(...all.map((p) => p[1])),
    maxZ = Math.max(...all.map((p) => p[1])),
    scale = Math.min((W - 20) / (maxX - minX), (H - 20) / (maxZ - minZ)),
    mp = (p) => [10 + (p[0] - minX) * scale, 10 + (p[1] - minZ) * scale];
  function line(p, q) {
    ctx.beginPath();
    ctx.moveTo(...mp(p));
    ctx.lineTo(...mp(q));
    ctx.stroke();
  }
  function draw() {
    ctx.fillStyle = "#101923";
    ctx.fillRect(0, 0, W, H);
    ctx.strokeStyle = "#62717e";
    ctx.lineWidth = 1.6;
    for (let [a, b] of edges) line(nodes[a], nodes[b]);
    for (let t of traffic) {
      if (!t.g.visible) continue;
      ctx.fillStyle = "#a9b6c4";
      ctx.beginPath();
      ctx.arc(...mp([t.g.position.x, t.g.position.z]), 2, 0, 7);
      ctx.fill();
    }
    ctx.strokeStyle = "#39c8bc";
    ctx.lineWidth = 3;
    for (let i = 1; i < route.length; i++)
      line(nodes[route[i - 1]], nodes[route[i]]);
    for (let [p, c] of [
      [[ego.position.x, ego.position.z], "#39c8bc"],
      ...(dest ? [[nodes[dest], "#f7b955"]] : []),
    ]) {
      ctx.fillStyle = c;
      ctx.beginPath();
      ctx.arc(...mp(p), 4, 0, 7);
      ctx.fill();
    }
  }
  function explain(d, r) {
    $("decision").textContent = d;
    $("reason").textContent = r;
    if (last !== d + r) {
      last = d + r;
      let e = document.createElement("p");
      e.textContent = d + " · " + r;
      $("history").prepend(e);
      while ($("history").children.length > 12) $("history").lastChild.remove();
    }
  }
  $("map").onclick = (e) => {
    if (active || (progress > 0 && !arrived)) {
      explain("RESET REQUIRED", "Reset before changing a journey in progress.");
      return;
    }
    let r = e.target.getBoundingClientRect(),
      p = [
        ((e.clientX - r.left) * W) / r.width,
        ((e.clientY - r.top) * H) / r.height,
      ];
    dest = ids.reduce((a, b) =>
      dist(mp(nodes[a]), p) < dist(mp(nodes[b]), p) ? a : b,
    );
    route = plan(current, dest);
    progress = 0;
    arrived = false;
    curve = route.length > 1 ? path(route) : null;
    explain(
      curve ? "ROUTE READY" : "NO ROUTE",
      curve ? "A* selected a connected road route." : "Choose another road.",
    );
    draw();
  };
  $("start").onclick = () => {
    if (curve && !arrived) {
      if (!active && progress === 0) newJourney();
      active = true;
    }
  };
  $("stop").onclick = () => {
    active = false;
    speed = 0;
    latest = null;
  };
  $("reset").onclick = () => {
    latest = null;
    active = false;
    speed = progress = 0;
    current = start;
    dest = null;
    curve = null;
    route = [];
    arrived = false;
    ego.position.set(nodes[start][0], 0, nodes[start][1]);
  };
  $("camera").onclick = () => (view = (view + 1) % 3);
  let stats = { samples: 0, agree: 0, overrides: 0, collisions: 0, peak: 0 },
    latest = null;
  let journeyId = "",
    lastSample = -1,
    sending = false;
  const newJourney = () => {
    journeyId = crypto.randomUUID().replaceAll("-", "");
    lastSample = -1;
    latest = null;
    stats = { samples: 0, agree: 0, overrides: 0, collisions: 0, peak: 0 };
  };
  // Batch stationary boxes by material to reduce draw calls on integrated graphics.
  const batches = new Map();
  for (const m of [...scene.children]) {
    if (m.isMesh && m.geometry === geo) {
      if (!batches.has(m.material)) batches.set(m.material, []);
      batches.get(m.material).push(m);
    }
  }
  for (const [mat, items] of batches) {
    if (items.length < 2) continue;
    const inst = new T.InstancedMesh(geo, mat, items.length);
    items.forEach((m, i) => {
      m.updateMatrix();
      inst.setMatrixAt(i, m.matrix);
      scene.remove(m);
    });
    inst.instanceMatrix.needsUpdate = true;
    scene.add(inst);
  }
  let clock = new T.Clock(),
    heading = 0,
    frame = 0;
  function loop() {
    requestAnimationFrame(loop);
    let dt = Math.min(0.05, clock.getDelta());
    time += dt;
    for (let l of signals) {
      l.phase = Math.floor(((time + Number(l.id.slice(-2))) % 24) / 1);
      let k = l.phase < 10 ? 0 : l.phase < 12 ? 1 : 2;
      l.lamps.forEach((m, i) => {
        m.material.color.setHex(
          i === k ? [0xff3030, 0xffb522, 0x22e85a][i] : 0x20252a,
        );
        m.material.emissive.setHex(
          i === k ? [0xff3030, 0xffb522, 0x22e85a][i] : 0x000000,
        );
      });
    }
    for (let a of actors)
      a.g.position.set(a.l.x + Math.sin(time * 0.25) * 6, 0, a.l.z + 2);
    for (let t of traffic) {
      if (!t.g.visible) {
        if (frame % 120 === 0) placeTraffic(t);
        continue;
      }
      let len = t.c.getLength(),
        u = t.p / len,
        f = t.c.getTangentAt(u),
        target = t.target;
      for (let o of [
        ego,
        ...traffic.filter((o) => o !== t && o.g.visible).map((o) => o.g),
      ]) {
        let delta = o.position.clone().sub(t.g.position),
          front = delta.dot(f),
          side = Math.abs(delta.x * f.z - delta.z * f.x);
        if (front > 0 && front < 14 && side < 2.1)
          target = Math.min(target, Math.max(0, (front - 5) * 0.6));
      }
      for (let l of signals) {
        let dx = l.x - t.g.position.x,
          dz = l.z - t.g.position.z,
          front = dx * f.x + dz * f.z;
        if (
          l.phase < 12 &&
          front > 0 &&
          front < 15 &&
          Math.abs(dx * f.z - dz * f.x) < 4
        )
          target = Math.min(target, Math.max(0, (front - 4) * 0.6));
      }
      t.v = T.MathUtils.lerp(t.v, target, Math.min(1, dt * 3));
      t.p = Math.min(len, t.p + t.v * dt);
      u = t.p / len;
      t.g.position.copy(lanePoint(t.c, u));
      f = t.c.getTangentAt(u);
      t.g.rotation.y = Math.atan2(f.x, f.z);
      if (t.p >= len - 0.05) {
        if (t.g.position.distanceTo(ego.position) > 35) placeTraffic(t);
        else {
          t.v = 0;
          t.g.visible = true;
        }
      }
    }

    let sampleActive = active,
      sampleSpeed = speed * 3.6,
      curvature = 0,
      remaining = 0,
      signalDistance = 50,
      obstacleDistance = 50,
      obstacleType = "none";
    let desired = 0,
      d = arrived ? "ARRIVED" : "PAUSED",
      reason = arrived ? "Selected destination reached." : "Waiting for start.";
    let sectors = Array(8).fill(Infinity),
      f = new T.Vector3(Math.sin(heading), 0, Math.cos(heading));
    if (active && curve) {
      let len = curve.getLength(),
        u = Math.min(1, progress / len),
        t = curve.getTangentAt(u),
        ahead = curve.getTangentAt(Math.min(1, u + 6 / len));
      f = t;
      let turn = Math.acos(T.MathUtils.clamp(t.dot(ahead), -1, 1));
      curvature = turn;
      remaining = len - progress;
      desired = Math.min(40 / 3.6, Math.sqrt(2 * 3 * Math.max(0, len - progress)));
      d = "FOLLOW ROUTE";
      reason = "Following planned road at up to 40 km/h.";
      if (turn > 0.15) {
        desired = Math.min(desired, 3.5);
        d = "TURN";
        reason = "Reducing speed for upcoming road curvature.";
      }
      for (let l of signals) {
        let dx = l.x - ego.position.x,
          dz = l.z - ego.position.z,
          front = dx * f.x + dz * f.z,
          side = Math.abs(dx * f.z - dz * f.x);
        if (l.phase < 12 && front > 3 && front < 22 && side < 5) {
          signalDistance = Math.min(signalDistance, front);
          desired = Math.min(desired, Math.sqrt(6 * Math.max(0, front - 5)));
          d = "BRAKE";
          reason = "Red or amber simulated signal ahead.";
        }
      }
    }
    for (let o of [
      ...traffic
        .filter((t) => t.g.visible)
        .map((t) => ({ g: t.g, type: "vehicle" })),
      ...actors.map((a) => ({
        g: a.g,
        type: a.animal ? "animal" : "pedestrian",
      })),
    ]) {
      let dx = o.g.position.x - ego.position.x,
        dz = o.g.position.z - ego.position.z,
        front = dx * f.x + dz * f.z,
        side = dx * f.z - dz * f.x,
        range = Math.hypot(dx, dz);
      let k = (Math.round(Math.atan2(side, front) / (Math.PI / 4)) + 8) % 8;
      sectors[k] = Math.min(sectors[k], range);
      if (front > 0 && Math.abs(side) < 2.8 && front < obstacleDistance) {
        obstacleDistance = front;
        obstacleType = o.type;
      }
      if (
        active &&
        front > 0 &&
        Math.abs(side) < 2.8 &&
        front < 5 + speed * 2
      ) {
        desired = 0;
        d = "BRAKE";
        reason = "Simulated " + o.type + " in forward corridor.";
      }
      if (active && range < 1.5) {
        stats.collisions++;
        active = false;
        desired = 0;
        speed = 0;
        d = "COLLISION";
        reason = "Overlap detected; journey stopped.";
      }
    }
    let teacher =
      d === "FOLLOW ROUTE" && desired > speed + 0.001 ? "ACCELERATE" : d;
    let applied = "Rule controller";
    if (active && $("mode").value === "ml") {
      const fresh =
        latest &&
        latest.id === journeyId &&
        performance.now() - latest.at < 1500;
      if (d === "BRAKE" || d === "TURN") {
        applied = "Safety / route override";
      } else if (fresh && latest.confidence >= 0.65) {
        if (latest.prediction === "BRAKE") {
          desired = 0;
          applied = "ML brake";
        } else if (latest.prediction === "TURN") {
          desired = Math.min(desired, 3.5);
          applied = "ML slow for turn";
        } else if (latest.prediction === "FOLLOW ROUTE") {
          desired = Math.min(desired, Math.max(speed, 4));
          applied = "ML follow";
        } else if (latest.prediction === "ACCELERATE") {
          applied = "ML accelerate";
        }
      } else applied = "Rule fallback";
    }
    $("applied").textContent = applied;
    let old = speed;
    speed =
      desired > speed
        ? Math.min(desired, speed + 1.8 * dt)
        : Math.max(desired, speed - 4 * dt);
    if (curve && speed > 0) {
      let len = curve.getLength();
      progress = Math.min(len, progress + speed * dt);
      ego.position.copy(lanePoint(curve, progress / len));
      let t = curve.getTangentAt(progress / len);
      heading = Math.atan2(t.x, t.z);
      ego.rotation.y = heading;
      if (progress >= len - 0.08) {
        speed = 0;
        active = false;
        arrived = true;
        current = dest;
        d = "ARRIVED";
        reason = "Selected destination reached.";
      }
    }
    if (d === "FOLLOW ROUTE" && speed > old + 0.001) {
      d = "ACCELERATE";
      reason = "Forward corridor clear; increasing toward target speed.";
    }
    if (
      sampleActive &&
      journeyId &&
      ["ACCELERATE", "BRAKE", "TURN", "FOLLOW ROUTE"].includes(teacher) &&
      time - lastSample >= 0.5 &&
      !sending
    ) {
      lastSample = time;
      sending = true;
      let row = {
        journey_id: journeyId,
        speed_kmh: sampleSpeed,
        curvature_rad: curvature,
        remaining_m: remaining,
        signal_distance_m: signalDistance,
        obstacle_distance_m: obstacleDistance,
        obstacle_type: obstacleType,
        decision: teacher,
      };
      [
        "front",
        "front_right",
        "right",
        "rear_right",
        "rear",
        "rear_left",
        "left",
        "front_left",
      ].forEach((k, i) => (row[k] = Math.min(50, sectors[i])));
      explainML(row, (p) => {
        if (row.journey_id !== journeyId || !active) return;
        latest = { ...p, id: journeyId, at: performance.now() };
        stats.samples++;
        stats.agree += Number(p.prediction === row.decision);
        stats.overrides += Number(
          ["BRAKE", "TURN"].includes(row.decision) &&
            p.prediction !== row.decision,
        );
      });
      if ($("mode").value === "ml") {
        sending = false;
      } else
        fetch("/api/driving-data", {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(row),
        })
          .then((r) => {
            if (!r.ok) throw Error("Dataset save failed");
          })
          .catch(console.error)
          .finally(() => (sending = false));
    }
    stats.peak = Math.max(stats.peak, speed * 3.6);
    if (frame++ % 8 === 0) {
      $("stats").textContent =
        `Predictions: ${stats.samples} · Agreement: ${stats.samples ? ((100 * stats.agree) / stats.samples).toFixed(1) + "%" : "—"} · Rule disagreements: ${stats.overrides} · Overlaps: ${stats.collisions} · Peak: ${stats.peak.toFixed(1)} km/h`;
      explain(d, reason);
      $("speed").textContent = (speed * 3.6).toFixed(1) + " km/h";
$("status").textContent =
  curve
    ? Math.round((progress / curve.getLength()) * 100) +
      "% route completed"
    : "Select destination";
      $("radar").textContent = [
        "Front",
        "Front right",
        "Right",
        "Rear right",
        "Rear",
        "Rear left",
        "Left",
        "Front left",
      ]
        .map(
          (n, i) =>
            n.padEnd(13) +
            (sectors[i] < 50 ? sectors[i].toFixed(1) + " m" : "—"),
        )
        .join("\n");
      draw();
    }
    let p = ego.position;
    f.set(Math.sin(heading), 0, Math.cos(heading));
    let camTarget = p
      .clone()
      .addScaledVector(f, view === 0 ? -15 : view === 1 ? 1 : 0);
    camTarget.y += view === 0 ? 8 : view === 1 ? 1.8 : 90;
    if (frame < 3 || camera.position.distanceTo(camTarget) > 45)
      camera.position.copy(camTarget);
    else camera.position.lerp(camTarget, Math.min(1, dt * 7));
    camera.lookAt(p.clone().addScaledVector(f, view === 2 ? 0.01 : 10));
    renderer.render(scene, camera);
  }
  loop();
}
main().catch((e) => {
  $("reason").textContent = e.message;
  console.error(e);
});

// AUTOXAI_SHAP_V1
let xaiBusy = false;
const xaiPanel = document.createElement("section");
xaiPanel.className = "ml-panel";
xaiPanel.textContent = "ML / SHAP — waiting for driving data";
const xaiAnchor = document.getElementById("history");
document.getElementById("ml-slot").append(xaiPanel);
function explainML(row, onPrediction) {
  if (xaiBusy) return;
  xaiBusy = true;
  fetch("/api/predict", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(row),
  })
    .then(async (r) => {
      const p = await r.json();
      if (!r.ok) throw Error(p.error || "Prediction failed");
      return p;
    })
    .then((p) => {
      onPrediction(p);
      xaiPanel.replaceChildren();
      const add = (tag, s) => {
        const e = document.createElement(tag);
        e.textContent = s;
        xaiPanel.append(e);
        return e;
      };
      add("small", "MODEL / SHAP");
      add("h2", p.prediction + " · " + (p.confidence * 100).toFixed(1) + "%");
      add("p", "Rule recommendation: " + row.decision);
      const fs = p.contributions || [],
        max = Math.max(0.001, ...fs.map((f) => Math.abs(f.value)));
      for (const f of fs) {
        add(
          "div",
          f.feature.replaceAll("_", " ") +
            " · " +
            (f.value >= 0 ? "+" : "") +
            (f.value * 100).toFixed(2) +
            " pp",
        );
        const track = add("div", "");
        track.className = "shap-track";
        const bar = document.createElement("i");
        bar.style.width = (Math.abs(f.value) / max) * 100 + "%";
        bar.style.background = f.value >= 0 ? "#39c8bc" : "#f59e83";
        track.append(bar);
      }
      add("small", "Teal supports · coral opposes prediction");
    })
    .catch((e) => (xaiPanel.textContent = "ML unavailable: " + e.message))
    .finally(() => (xaiBusy = false));
}
