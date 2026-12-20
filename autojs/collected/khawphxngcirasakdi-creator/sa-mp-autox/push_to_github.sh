#!/usr/bin/env bash
set -euo pipefail

echo "=== SA-MP AutoX GitHub Push Helper (Termux) ==="
read -rp "GitHub Username: " GH_USER
read -rp "GitHub Email: " GH_EMAIL
read -rp "Repository Name (e.g. SA-MP-AutoX): " GH_REPO
read -rsp "GitHub Personal Access Token (hidden): " GH_TOKEN
echo ""

if [ -z "$GH_USER" ] || [ -z "$GH_EMAIL" ] || [ -z "$GH_REPO" ] || [ -z "$GH_TOKEN" ]; then
  echo "Error: All fields are required."
  exit 1
fi

git config --global user.name "$GH_USER"
git config --global user.email "$GH_EMAIL"

if [ ! -d ".git" ]; then
  git init
fi

git add .
if ! git diff --cached --quiet; then
  git commit -m "SA-MP AutoX"
fi
git branch -M main

REMOTE_URL="https://${GH_USER}:${GH_TOKEN}@github.com/${GH_USER}/${GH_REPO}.git"
if git remote get-url origin >/dev/null 2>&1; then
  git remote set-url origin "$REMOTE_URL"
else
  git remote add origin "$REMOTE_URL"
fi

git push -f -u origin main

# Remove embedded token from saved remote URL for safety
git remote set-url origin "https://github.com/${GH_USER}/${GH_REPO}.git"
echo "Done! Check the 'Actions' tab on GitHub to download SA-MP-AutoX-debug-apk."
