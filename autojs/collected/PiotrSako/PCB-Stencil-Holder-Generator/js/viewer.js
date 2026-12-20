// Podgląd 3D w stylu CAD: rzut ortogonalny, szary model z obrysem krawędzi.

import * as THREE from 'three';
import { OrbitControls } from 'three/addons/controls/OrbitControls.js';
import { toCreasedNormals } from 'three/addons/utils/BufferGeometryUtils.js';

// Kierunek, z którego patrzy kamera (oś Z w górę).
const VIEW_DIRS = {
  iso: new THREE.Vector3(1, -1, 1),
  top: new THREE.Vector3(0, -1e-4, 1),
  bottom: new THREE.Vector3(0, -1e-4, -1),
};

export class Viewer {
  constructor(container) {
    this.container = container;
    this.renderer = new THREE.WebGLRenderer({ antialias: true });
    this.renderer.setPixelRatio(Math.min(window.devicePixelRatio, 2));
    container.prepend(this.renderer.domElement);

    this.scene = new THREE.Scene();
    this.scene.background = new THREE.Color(0x2e3440);

    this.camera = new THREE.OrthographicCamera(-1, 1, 1, -1, 0.1, 10000);
    this.camera.up.set(0, 0, 1);
    this.scene.add(this.camera);

    this.scene.add(new THREE.AmbientLight(0xffffff, 1.1));
    const headlight = new THREE.DirectionalLight(0xffffff, 1.9);
    headlight.position.set(-0.4, 0.8, 1); // lekko z lewej-góry względem kamery
    this.camera.add(headlight);

    this.controls = new OrbitControls(this.camera, this.renderer.domElement);
    this.controls.enableDamping = true;
    this.controls.dampingFactor = 0.15;

    this.material = new THREE.MeshStandardMaterial({
      color: 0x8b8e93,
      roughness: 0.9,
      metalness: 0,
      polygonOffset: true,
      polygonOffsetFactor: 1,
      polygonOffsetUnits: 1,
    });
    this.lineMaterial = new THREE.LineBasicMaterial({ color: 0x15181d });
    this.pcbMaterial = new THREE.MeshStandardMaterial({ color: 0x2f7a4d, roughness: 0.6, transparent: true, opacity: 0.9 });

    this.model = new THREE.Group();
    this.scene.add(this.model);
    this.pcbRect = new THREE.Mesh(new THREE.BoxGeometry(1, 1, 1), this.pcbMaterial);
    this.pcbRound = new THREE.Mesh(new THREE.CylinderGeometry(0.5, 0.5, 1, 96).rotateX(Math.PI / 2), this.pcbMaterial);
    this.pcbRect.visible = this.pcbRound.visible = false;
    this.scene.add(this.pcbRect, this.pcbRound);

    this.fit = { w: 60, h: 60 }; // połowa szerokości / wysokości modelu na ekranie [mm]
    new ResizeObserver(() => this.resize()).observe(container);
    this.resize();

    const loop = () => {
      this.controls.update();
      this.renderer.render(this.scene, this.camera);
      requestAnimationFrame(loop);
    };
    loop();
  }

  resize() {
    const w = this.container.clientWidth || 1;
    const h = this.container.clientHeight || 1;
    this.renderer.setSize(w, h, false);
    const aspect = w / h;
    const half = Math.max(this.fit.h, this.fit.w / aspect) * 1.12; // margines wokół modelu
    this.camera.left = -half * aspect;
    this.camera.right = half * aspect;
    this.camera.top = half;
    this.camera.bottom = -half;
    this.camera.updateProjectionMatrix();
  }

  setModel({ positions, indices }) {
    for (const child of [...this.model.children]) {
      child.geometry.dispose();
      this.model.remove(child);
    }

    const geometry = new THREE.BufferGeometry();
    geometry.setAttribute('position', new THREE.BufferAttribute(positions, 3));
    geometry.setIndex(new THREE.BufferAttribute(indices, 1));

    const shaded = toCreasedNormals(geometry, THREE.MathUtils.degToRad(30));
    const edges = new THREE.EdgesGeometry(geometry, 25);
    geometry.dispose();

    this.model.add(new THREE.Mesh(shaded, this.material));
    this.model.add(new THREE.LineSegments(edges, this.lineMaterial));
  }

  // Zielona „płytka” w gnieździe – kontrola wymiarów.
  setPcb(p, derived, visible) {
    const pcb = derived.round ? this.pcbRound : this.pcbRect;
    this.pcbRect.visible = this.pcbRound.visible = false;
    pcb.visible = visible;
    if (derived.round) pcb.scale.set(p.pcbD, p.pcbD, p.pcbT);
    else pcb.scale.set(p.pcbW, p.pcbH, p.pcbT);
    pcb.position.set(p.pocketX, p.pocketY, derived.floor + p.pcbT / 2);
  }

  setView(name) {
    const box = new THREE.Box3().setFromObject(this.model);
    if (box.isEmpty()) return;
    const sphere = box.getBoundingSphere(new THREE.Sphere());
    const r = Math.max(sphere.radius, 1);
    const dir = VIEW_DIRS[name].clone().normalize();

    this.controls.target.copy(sphere.center);
    this.camera.position.copy(sphere.center).addScaledVector(dir, r * 10);
    this.camera.near = 0.1;
    this.camera.far = r * 40;
    this.camera.zoom = 1;
    this.camera.lookAt(sphere.center);
    this.camera.updateMatrixWorld();

    // Rzutujemy narożniki prostopadłościanu na osie ekranu, żeby dopasować kadr.
    const view = this.camera.matrixWorldInverse;
    const center = sphere.center.clone().applyMatrix4(view);
    this.fit = { w: 0, h: 0 };
    for (let i = 0; i < 8; i++) {
      const p = new THREE.Vector3(
        i & 1 ? box.max.x : box.min.x,
        i & 2 ? box.max.y : box.min.y,
        i & 4 ? box.max.z : box.min.z,
      ).applyMatrix4(view);
      this.fit.w = Math.max(this.fit.w, Math.abs(p.x - center.x));
      this.fit.h = Math.max(this.fit.h, Math.abs(p.y - center.y));
    }
    this.resize();
    this.controls.update();
  }
}
