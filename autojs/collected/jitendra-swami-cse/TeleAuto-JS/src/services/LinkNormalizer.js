export function normalizeLink(url) {
  try {
    const u = new URL(url);
    return `${u.hostname.toLowerCase()}${u.pathname}`.replace(/\/$/, "");
  } catch {
    return null;
  }
}