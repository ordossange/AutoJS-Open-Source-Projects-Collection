import { put, get, del } from "@vercel/blob";

export async function readJson<T>(pathname: string, fallback: T): Promise<T> {
  const result = await get(pathname, { access: "private" });
  if (!result || result.statusCode !== 200) return fallback;
  return (await new Response(result.stream).json()) as T;
}

export async function writeJson(pathname: string, data: unknown) {
  return put(pathname, JSON.stringify(data), {
    access: "private",
    contentType: "application/json",
    allowOverwrite: true,
    addRandomSuffix: false,
  });
}

export async function writeBinary(
  pathname: string,
  data: Buffer,
  contentType: string
) {
  return put(pathname, data, {
    access: "private",
    contentType,
    allowOverwrite: true,
    addRandomSuffix: false,
  });
}

export async function readBinary(pathname: string) {
  const result = await get(pathname, { access: "private" });
  if (!result || result.statusCode !== 200) return null;
  return result;
}

export async function removeFile(pathname: string) {
  await del(pathname);
}

export async function removeFiles(pathnames: string[]) {
  if (pathnames.length === 0) return;
  await del(pathnames);
}