import { store } from "../../core/store.js";

function buildMeta(node) {
  const parts = [];
  if (node.text) parts.push(`text: "${node.text}"`);
  if (node.desc) parts.push(`desc: "${node.desc}"`);
  return parts.join("  •  ");
}

function convertX(n, img) {
  return Math.round(n * img.width / img.naturalWidth);
}

export function renderNodes(nodes, img, parent) {
  const ul = document.createElement("ul");
  const cover = document.createElement("div");

  for (const node of nodes) {
    const depth = node.depth * 100 + node.index + 2;
    const id = "n" + store.nodes.key++;

    const coverNode = document.createElement("div");
    coverNode.className = "node";
    coverNode.dataset.ind = id;
    coverNode.style.zIndex = depth;
    coverNode.style.left = convertX(node.bounds.left, img) + "px";
    coverNode.style.top = convertX(node.bounds.top, img) + "px";
    coverNode.style.width = convertX(node.bounds.right - node.bounds.left, img) + "px";
    coverNode.style.height = convertX(node.bounds.bottom - node.bounds.top, img) + "px";
    cover.appendChild(coverNode);

    store.nodes.objects[id] = structuredClone(node);
    delete store.nodes.objects[id].children;
    if (parent) store.nodes.objects[id].parent = parent;
    store.nodes.objects[id].tnode = coverNode;

    const li = document.createElement("li");
    const hasChildren = Array.isArray(node.children) && node.children.length > 0;

    const row = document.createElement("div");
    row.className = "trow";

    const toggle = document.createElement("span");
    toggle.className = "toggle" + (hasChildren ? "" : " hidden");
    row.appendChild(toggle);

    const main = document.createElement("div");
    main.className = "tmain";
    main.dataset.ind = id;

    const title = document.createElement("div");
    title.className = "ttitle";
    title.textContent = node.clz ? node.clz.split(".").pop() : "(Unknown)";
    main.appendChild(title);

    const metaText = buildMeta(node);
    if (metaText) {
      const meta = document.createElement("div");
      meta.className = "tmeta";
      meta.textContent = metaText;
      main.appendChild(meta);
    }

    row.appendChild(main);
    li.appendChild(row);

    store.nodes.objects[id].trow = row;

    if (hasChildren) {
      const r = renderNodes(node.children, img, store.nodes.objects[id]);
      li.appendChild(r.tree);
      cover.appendChild(r.cover);

      toggle.addEventListener("click", (e) => {
        e.stopPropagation();
        li.classList.toggle("collapsed");
      });
    }

    ul.appendChild(li);
  }

  return { cover, tree: ul };
}
