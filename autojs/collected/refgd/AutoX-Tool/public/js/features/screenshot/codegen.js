export function toAnJianColor(c) {
  return c.substr(5, 2) + c.substr(3, 2) + c.substr(1, 2);
}

export function toRgbColor(c) {
  return "#" + c.substr(4, 2) + c.substr(2, 2) + c.substr(0, 2);
}

export function genCmp(rows) {
  const its = rows.map(d => `${d.x}|${d.y}|${toAnJianColor(d.color)}`);
  return its.length ? `"${its.join(",")}"` : "";
}

export function genCmp2(rows) {
  if (!rows.length) return { pos: "0,0", code: "" };
  const first = rows[0];
  const its = rows.slice(1).map(d => `${d.x - first.x}|${d.y - first.y}|${toAnJianColor(d.color)}`);
  return {
    pos: `${first.x},${first.y}`,
    code: `"${toAnJianColor(first.color)}","${its.join(",")}"`
  };
}

export function genSearch(rows) {
  if (!rows.length) return "";
  const first = rows[0];
  const its = rows.slice(1).map(d => `${d.x - first.x}|${d.y - first.y}|${toAnJianColor(d.color)}`);
  return `"${toAnJianColor(first.color)}","${its.join(",")}"`;
}
