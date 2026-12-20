# 🚀 Git Automation Script

This Node.js script automates common Git operations such as:

- `git add`
- `git commit`
- `git pull`
- `git push`

Run a single command and the script will detect changes, commit them, pull the latest updates, and push your branch to the remote repository.

---

## 📁 Features

- Detects current Git branch automatically
- Adds only relevant changed files
- Skips ignored files (similar to `.gitignore`)
- Removes ignored files from staging
- Automatically generates commit messages
- Pulls from a specified base branch before pushing
- Pushes updates to the same branch you are currently on
- Shows all executed commands for transparency

---

## 🛠️ How the Script Works

1. Detects the current Git branch
2. Runs `git status` to check for file changes
3. Extracts changed file names
4. Removes ignored files from the commit process
5. Adds remaining files to staging
6. Commits them using an auto-formatted message
7. Pulls from the configured branch (default: `develop`)
8. Pushes your branch to origin

If there are no relevant changes, the script exits with a message.

---

## 📦 Setup

1. Install Node.js (if you haven't already)
2. Save this script as `git-auto.js` (or any name you prefer)
3. No additional npm packages are required — Node.js built-in modules are used

---

## ⚙️ Configuration

Open the script and update these values as per your system:

```js
const targetDirectory = 'PATH_TO_YOUR_FOLDER_WHERE_GIT_FOLDER_IS_THERE';
const pullFromBranchName = 'develop';
const ignoreFiles = [];
