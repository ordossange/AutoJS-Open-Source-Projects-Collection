// Zapis siatki trójkątów do binarnego pliku STL (jednostki: mm).

export function toBinarySTL(positions, indices, name = 'trzymacz') {
  const triCount = indices.length / 3;
  const buffer = new ArrayBuffer(84 + 50 * triCount);
  const view = new DataView(buffer);

  const header = `${name} - generator trzymaczy PCB`.slice(0, 80);
  for (let i = 0; i < header.length; i++) view.setUint8(i, header.charCodeAt(i) & 0x7f);
  view.setUint32(80, triCount, true);

  let o = 84;
  for (let t = 0; t < triCount; t++) {
    const a = indices[t * 3] * 3;
    const b = indices[t * 3 + 1] * 3;
    const c = indices[t * 3 + 2] * 3;
    const ux = positions[b] - positions[a], uy = positions[b + 1] - positions[a + 1], uz = positions[b + 2] - positions[a + 2];
    const vx = positions[c] - positions[a], vy = positions[c + 1] - positions[a + 1], vz = positions[c + 2] - positions[a + 2];
    let nx = uy * vz - uz * vy, ny = uz * vx - ux * vz, nz = ux * vy - uy * vx;
    const len = Math.hypot(nx, ny, nz) || 1;
    nx /= len; ny /= len; nz /= len;

    for (const v of [nx, ny, nz]) { view.setFloat32(o, v, true); o += 4; }
    for (const i of [a, b, c]) {
      view.setFloat32(o, positions[i], true);
      view.setFloat32(o + 4, positions[i + 1], true);
      view.setFloat32(o + 8, positions[i + 2], true);
      o += 12;
    }
    view.setUint16(o, 0, true);
    o += 2;
  }

  return new Blob([buffer], { type: 'model/stl' });
}
