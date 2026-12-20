import { SITE } from "@/lib/site";
import { getPosts, getProjects } from "@/lib/content";

export default function sitemap() {
  const pages = ["", "/about", "/vision", "/lab", "/journal", "/community", "/contact", "/autoxyrium", "/seshly", "/privacy-autoxyrium", "/terms", "/refund-policy", "/account-deletion"];
  return [
    ...pages.map((p) => ({ url: SITE.url + p })),
    ...getProjects().map((p) => ({ url: `${SITE.url}/lab/${p.slug}` })),
    ...getPosts().map((p) => ({ url: `${SITE.url}/journal/${p.slug}`, lastModified: p.date })),
  ];
}
