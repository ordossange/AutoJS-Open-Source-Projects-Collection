import { readFile } from "node:fs/promises";
import path from "node:path";

const DEFAULT_ENDPOINT = "https://gql.hashnode.com";

export class HashnodeApi {
  constructor({ token, endpoint = DEFAULT_ENDPOINT, fetchImpl = fetch }) {
    this.token = token;
    this.endpoint = endpoint;
    this.fetchImpl = fetchImpl;
  }

  async findPostBySlug(publicationId, slug) {
    const data = await this.graphql(
      `query PublicationPost($publicationId: ObjectId!, $slug: String!) {
        publication(id: $publicationId) {
          id
          post(slug: $slug) {
            id
            title
            slug
            url
            publishedAt
            coverImage { url }
            seo { title description }
            ogMetaData { image }
          }
        }
      }`,
      { publicationId, slug }
    );
    return data.publication?.post ?? null;
  }

  async getPublicationByHost(host) {
    const data = await this.graphql(
      `query PublicationByHost($host: String!) {
        publication(host: $host) {
          id
          title
          url
        }
      }`,
      { host }
    );
    return data.publication ?? null;
  }

  async createImageUploadUrl(contentType) {
    const data = await this.graphql(
      `mutation CreateImageUploadURL($input: CreateImageUploadInput!) {
        createImageUploadURL(input: $input) {
          presignedPost { url fields }
        }
      }`,
      { input: { contentType } }
    );
    return data.createImageUploadURL.presignedPost;
  }

  async publishPost(input) {
    const data = await this.graphql(postMutation("publishPost"), { input });
    return data.publishPost.post;
  }

  async updatePost(input) {
    const data = await this.graphql(postMutation("updatePost"), { input });
    return data.updatePost.post;
  }

  async uploadImage(imagePath) {
    const contentType = mimeTypeFor(imagePath);
    const presignedPost = await this.createImageUploadUrl(contentType);
    const form = new FormData();

    for (const [key, value] of Object.entries(presignedPost.fields)) {
      form.append(key, String(value));
    }

    const file = await readFile(imagePath);
    form.append("file", new Blob([file], { type: contentType }), path.basename(imagePath));

    const response = await this.fetchImpl(presignedPost.url, { method: "POST", body: form });
    const body = await response.text();
    if (!response.ok) {
      throw new Error(`Image upload failed (${response.status}): ${body || response.statusText}`);
    }

    return resolveUploadLocation(response, body, presignedPost);
  }

  async graphql(query, variables) {
    const response = await this.fetchImpl(this.endpoint, {
      method: "POST",
      headers: {
        "content-type": "application/json",
        authorization: this.token
      },
      body: JSON.stringify({ query, variables })
    });
    const payload = await response.json();

    if (!response.ok) {
      throw new Error(`Hashnode API request failed (${response.status}): ${JSON.stringify(payload)}`);
    }
    if (payload.errors?.length) {
      throw new Error(payload.errors.map((error) => error.message).join("\n"));
    }
    return payload.data;
  }
}

function postMutation(name) {
  return `mutation PostMutation($input: ${name === "publishPost" ? "PublishPostInput" : "UpdatePostInput"}!) {
    ${name}(input: $input) {
      post {
        id
        title
        slug
        url
        publishedAt
        coverImage { url }
        seo { title description }
        ogMetaData { image }
      }
    }
  }`;
}

function resolveUploadLocation(response, body, presignedPost) {
  const headerLocation = response.headers.get("location");
  if (headerLocation) {
    return headerLocation;
  }

  const xmlLocation = body.match(/<Location>(.+?)<\/Location>/)?.[1];
  if (xmlLocation) {
    return xmlLocation;
  }

  const key = presignedPost.fields?.key;
  if (!key) {
    throw new Error("Image upload succeeded but no final image URL could be derived.");
  }

  const encodedKey = key.split("/").map(encodeURIComponent).join("/");
  return new URL(encodedKey, withTrailingSlash(presignedPost.url)).toString();
}

function withTrailingSlash(url) {
  return url.endsWith("/") ? url : `${url}/`;
}

function mimeTypeFor(filePath) {
  const extension = path.extname(filePath).toLowerCase();
  return {
    ".avif": "image/avif",
    ".gif": "image/gif",
    ".jpeg": "image/jpeg",
    ".jpg": "image/jpeg",
    ".png": "image/png",
    ".webp": "image/webp"
  }[extension] ?? "application/octet-stream";
}
