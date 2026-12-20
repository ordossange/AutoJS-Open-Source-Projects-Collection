/**
 * HTML Kit reference: sortable table behavior.
 * Copy, adapt, or import this file when the behavior is useful.
 * It is an example implementation, not a required runtime contract.
 */

import { dispatchCustomEvent } from "./dom.js";

function cellValue(row, columnIndex) {
  const cell = row.cells[columnIndex];
  if (!cell) return "";
  return cell.getAttribute("data-sort-value") ?? cell.textContent?.trim() ?? "";
}

function parseNumber(raw) {
  const text = String(raw).trim();
  if (!text) return Number.NEGATIVE_INFINITY;

  const negative = /^\(.*\)$/.test(text);
  const normalized = text
    .replace(/[(),\s]/g, "")
    .replace(/[%$£€¥]/g, "")
    .replace(/[−–—]/g, "-");
  const value = Number.parseFloat(normalized);
  if (Number.isNaN(value)) return Number.NEGATIVE_INFINITY;
  return negative ? -value : value;
}

function comparator(type, direction) {
  const multiplier = direction === "ascending" ? 1 : -1;

  if (type === "number") {
    return (left, right) => (parseNumber(left.value) - parseNumber(right.value)) * multiplier;
  }

  if (type === "date") {
    return (left, right) => {
      const leftValue = Date.parse(left.value) || 0;
      const rightValue = Date.parse(right.value) || 0;
      return (leftValue - rightValue) * multiplier;
    };
  }

  return (left, right) => String(left.value).localeCompare(String(right.value), undefined, {
    numeric: true,
    sensitivity: "base"
  }) * multiplier;
}

function inferredSortType(rows, columnIndex) {
  const values = rows
    .map((row) => cellValue(row, columnIndex))
    .filter(Boolean)
    .slice(0, 8);

  if (values.length && values.every((value) => Number.isFinite(parseNumber(value)))) {
    return "number";
  }
  if (values.length && values.every((value) => !Number.isNaN(Date.parse(value)))) {
    return "date";
  }
  return "string";
}

export function sortTable(table, columnIndex, requestedType, direction, eventOwner = table) {
  if (!table?.tBodies?.length) return;
  const body = table.tBodies[0];
  const rows = Array.from(body.rows);
  const movable = rows.filter((row) => !row.hasAttribute("data-kit-no-sort"));
  const pinned = rows.filter((row) => row.hasAttribute("data-kit-no-sort"));
  const type = requestedType === "auto" ? inferredSortType(movable, columnIndex) : requestedType;
  const headers = table.tHead ? Array.from(table.tHead.rows[table.tHead.rows.length - 1].cells) : [];

  const decorated = movable.map((row, index) => ({
    row,
    index,
    value: cellValue(row, columnIndex)
  }));

  const compare = comparator(type, direction);
  decorated.sort((left, right) => compare(left, right) || left.index - right.index);

  headers.forEach((header) => header.setAttribute("aria-sort", "none"));
  headers[columnIndex]?.setAttribute("aria-sort", direction);

  const fragment = table.ownerDocument.createDocumentFragment();
  decorated.forEach(({ row }) => fragment.append(row));
  pinned.forEach((row) => fragment.append(row));
  body.append(fragment);

  const detail = { table, columnIndex, direction, type };
  dispatchCustomEvent(eventOwner, "kit-sort", detail);
}

export function enhanceSortableTable(table, eventOwner = table) {
  if (!table || !table.tHead || !table.tBodies.length) return false;
  if (table.dataset.kitSortableReady === "true") return true;
  table.dataset.kitSortableReady = "true";
  table.classList.add("kit-table");

  const headerRow = table.tHead.rows[table.tHead.rows.length - 1];
  const headers = Array.from(headerRow.cells);

  headers.forEach((header, columnIndex) => {
    const requestedType = header.getAttribute("data-sort") || header.getAttribute("data-kit-sort");
    if (!requestedType || requestedType === "none" || header.colSpan > 1) return;

    header.scope ||= "col";
    header.setAttribute("aria-sort", "none");

    let button = header.querySelector(":scope > .kit-sort-button");
    if (!button) {
      button = table.ownerDocument.createElement("button");
      button.type = "button";
      button.className = "kit-sort-button";
      while (header.firstChild) button.append(header.firstChild);
      header.append(button);
    }

    button.addEventListener("click", () => {
      const direction = header.getAttribute("aria-sort") === "ascending" ? "descending" : "ascending";
      sortTable(table, columnIndex, requestedType, direction, eventOwner);
    });
  });

  const defaultHeader = headers.find((header) => header.hasAttribute("data-sort-default"));
  if (defaultHeader) {
    const direction = defaultHeader.getAttribute("data-sort-default") === "descending" ? "descending" : "ascending";
    sortTable(
      table,
      defaultHeader.cellIndex,
      defaultHeader.getAttribute("data-sort") || defaultHeader.getAttribute("data-kit-sort") || "auto",
      direction,
      eventOwner
    );
  }
  return true;
}

export function enhanceSortableTables(root = globalThis.document) {
  if (!root) return 0;
  const tables = new Set();

  if (root.matches?.("table[data-kit-sortable]")) tables.add(root);
  if (root.matches?.("[data-kit-sortable]") && root.tagName !== "TABLE") {
    const table = root.querySelector?.("table");
    if (table) tables.add(table);
  }

  for (const table of root.querySelectorAll?.("table[data-kit-sortable]") || []) {
    tables.add(table);
  }
  for (const host of root.querySelectorAll?.("[data-kit-sortable]:not(table)") || []) {
    const table = host.querySelector("table");
    if (table) tables.add(table);
  }

  let enhanced = 0;
  for (const table of tables) {
    const before = table.dataset.kitSortableReady;
    enhanceSortableTable(table, table);
    if (before !== "true" && table.dataset.kitSortableReady === "true") enhanced += 1;
  }
  return enhanced;
}
