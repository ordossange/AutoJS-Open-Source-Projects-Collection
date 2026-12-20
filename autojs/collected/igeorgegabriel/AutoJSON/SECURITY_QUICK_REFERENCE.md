# Security Quick Reference

Quick commands for keeping your AutoJSON repository secure.

## 🔍 Scan Git History for Secrets

```bash
# Quick scan
python scripts/scan_git_history.py

# Save detailed report
python scripts/scan_git_history.py --output security_report.txt

# Verbose mode
python scripts/scan_git_history.py --verbose
```

## 📋 What Gets Scanned

### Sensitive Files Detected:
- `.env`, `.key`, `.pem`, `.p12`, `.pfx` files
- Database files (`.db`, `.sqlite`)
- Backup files (`.bak`, `.backup`, `.old`)
- Files with patterns: `secret`, `credential`, `password`, `token`

### Secret Patterns Detected:
- API Keys and Secret Keys
- Passwords and Tokens
- Bearer Tokens
- Private Keys (RSA, etc.)
- Database Connection Strings (MongoDB, PostgreSQL, MySQL, Redis)
- Cloud Provider Keys (AWS, Azure, GCP)
- Service Tokens (GitHub, GitLab, Slack, Stripe)

## 🛡️ Best Practices

### Before Committing
```bash
# Check what files will be committed
git status

# Review the .gitignore file
cat .gitignore | grep -E "env|secret|key|token"

# Scan for any accidentally staged secrets
python scripts/scan_git_history.py
```

### Before Open-Sourcing
```bash
# Full security scan with report
python scripts/scan_git_history.py --output pre-release-security-scan.txt

# Review the report
cat pre-release-security-scan.txt

# Check .gitignore coverage
git ls-files | grep -E "\.(env|key|pem|secret)"
```

### Regular Audits
```bash
# Weekly/monthly security scan
python scripts/scan_git_history.py --verbose --output "security-scan-$(date +%Y-%m-%d).txt"
```

## 🚨 If Secrets Are Found

### Immediate Steps:
1. **Rotate the exposed credentials immediately**
2. **Review all findings** to confirm they are actual secrets
3. **Remove from git history** using one of these tools:
   - `git-filter-repo` (recommended)
   - BFG Repo-Cleaner

### Using git-filter-repo:
```bash
# Install
pip install git-filter-repo

# Remove specific file
git filter-repo --path path/to/secret.env --invert-paths

# Force push (coordinate with team!)
git push origin --force --all
```

### Update .gitignore:
```bash
# Add pattern to prevent future commits
echo "*.env" >> .gitignore
echo "config/secrets/" >> .gitignore
git add .gitignore
git commit -m "Update .gitignore to exclude sensitive files"
```

## 📚 More Information

- **Full Security Policy**: [SECURITY.md](SECURITY.md)
- **Contributing Guidelines**: [README.md](README.md#contributing)
- **All Scripts**: [scripts/README.md](scripts/README.md)

## 🆘 Need Help?

- **Security Issues**: Use [GitHub Security Advisories](https://github.com/igeorgegabriel/AutoJSON/security/advisories)
- **General Questions**: [GitHub Discussions](https://github.com/igeorgegabriel/AutoJSON/discussions)
- **Bug Reports**: [GitHub Issues](https://github.com/igeorgegabriel/AutoJSON/issues)

---

**Remember**: Security is everyone's responsibility. When in doubt, ask for help!
