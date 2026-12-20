export const $id = (id) => document.getElementById(id);
export const $q = (sel, root = document) => root.querySelector(sel);
export const $qa = (sel, root = document) => Array.from(root.querySelectorAll(sel));
