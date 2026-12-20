# Test Plan

## Unit

- Config normalization resolves relative file paths from the config directory.
- Post input mapping sends cover image, meta tags, slug override, and keyword tags.
- Image upload uses the current presigned upload flow and returns the final CDN URL.

## End To End

- Run the CLI in a subprocess against a local mock Hashnode server.
- Verify the flow calls image upload, checks for an existing post by slug, and publishes when none exists.
