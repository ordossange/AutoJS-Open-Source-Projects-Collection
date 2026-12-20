export function extractLinks(text = "") {
  const regex = /https?:\/\/[^\s]+/gi;
  return text.match(regex) || [];
}
