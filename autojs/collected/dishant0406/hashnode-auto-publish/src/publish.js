import { isHttpUrl, readMarkdown, tagInputs } from "./config.js";

export async function publishFromConfig({ api, config, publicationId, dryRun = false }) {
  const markdown = readMarkdown(config);
  const coverImageUrl = dryRun
    ? previewImageSource(config.thumbnailPath)
    : await resolveCoverImageUrl(api, config.thumbnailPath);

  const existingPost = dryRun ? null : await api.findPostBySlug(publicationId, config.seoSlug);
  const input = buildPostInput({ config, markdown, publicationId, coverImageUrl, postId: existingPost?.id });

  if (dryRun) {
    return { action: "dry-run", coverImageUrl, input, socialTips: config.socialTips };
  }

  const post = existingPost ? await api.updatePost(input) : await api.publishPost(input);
  return {
    action: existingPost ? "updated" : "published",
    coverImageUrl,
    input,
    post,
    socialTips: config.socialTips
  };
}

export function buildPostInput({ config, markdown, publicationId, coverImageUrl, postId }) {
  const shared = {
    title: config.title,
    contentMarkdown: markdown,
    slug: config.seoSlug,
    coverImageOptions: { coverImageURL: coverImageUrl },
    metaTags: {
      title: config.seoTitle,
      description: config.seoDescription,
      image: coverImageUrl
    },
    settings: { slugOverridden: true },
    tags: tagInputs(config)
  };

  return postId ? { id: postId, publicationId, ...shared } : { publicationId, ...shared };
}

async function resolveCoverImageUrl(api, thumbnailPath) {
  return isHttpUrl(thumbnailPath) ? thumbnailPath : api.uploadImage(thumbnailPath);
}

function previewImageSource(thumbnailPath) {
  return isHttpUrl(thumbnailPath) ? thumbnailPath : `local-file:${thumbnailPath}`;
}
