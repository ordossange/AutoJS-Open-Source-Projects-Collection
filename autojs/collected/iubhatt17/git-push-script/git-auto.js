const { exec } = require("child_process");
const util = require("util");
const run = util.promisify(exec);

const targetDirectory = 'PATH_TO_YOUR_FOLDER_WHERE_GIT_FOLDER_IS_THERE'; //C:\\Users\\user_name\\folder';
const pullFromBranchName = 'develop'; // Add you branch from where you want to take pull from before pushing the code

// Files to ignore
const ignoreFiles = []; // Add the files which you don't want to commit like .env files, package-lock.JSON files, Just like .gitignore

(async () => {
  try {
    let { stdout: branch } = await run("git rev-parse --abbrev-ref HEAD", { cwd: targetDirectory });
    branch = branch.trim();

    // 1. git status
    let { stdout: changes } = await run("git status --porcelain", { cwd: targetDirectory });
    changes = changes.trim()
    console.log("Command: git status ");

    if (changes) {
      // Parse changed files
      let changedFiles = changes
        .split("\n")
        .map(line => line.trim().split(" ").pop()); // extract file path

      // Filter out ignored files
      let relevantChanges = changedFiles.filter(file => !ignoreFiles.includes(file));

      if (relevantChanges.length === 0) {
        console.log(`Only ignored files changed, nothing to commit on branch: ${branch}`);
        changes = "";
      }
    }

    if (!changes) {
        console.log(`No changes to commit on branch: ${branch}`);
        return;
    } else {
        console.log(`Relevant changes detected on branch: ${branch}`);

        // git add .
        let { stdout: addOut } = await run("git add .", { cwd: targetDirectory });
        console.log("Command: git add .");

        // Ensure ignored files are unstaged
        const restoreFiles = ignoreFiles.toString().replaceAll(',' , ' ')
        console.log('restoreFiles ' , restoreFiles)
        let { stdout: out } = await run("git restore --staged "+restoreFiles, { cwd: targetDirectory });
        console.log("Command: git restore --staged ...");

        // git commit
        const userMsg = process.argv[2] || "Auto commit";
        const commitMsg = `${branch.split('/')[1]}: ${userMsg}`;

        let { stdout: commitOut } = await run(`git commit -m "${commitMsg}"`, { cwd: targetDirectory });
        console.log(`Command: git commit -m "${commitMsg}"`);
    }

    // 5. git pull
    let { stdout: pullOut } = await run(`git pull origin ${pullFromBranchName}`, { cwd: targetDirectory });
    console.log("Command: git pull origin develop");
    console.log(pullOut);

    // 5. git push
    let { stdout: pushOut } = await run(`git push origin ${branch}`, { cwd: targetDirectory });
    console.log(`Command: git push origin ${branch} ${pushOut}`);
    console.log(pushOut);

  } catch (err) {
    console.error("Error:", err.stderr || err.message);
  }
})();
