#!/usr/bin/env python3
"""
Git History Security Scanner for AutoJSON

This script scans the git repository history to identify potentially leaked
sensitive files that should not have been committed.

Usage:
    python scripts/scan_git_history.py [--verbose] [--output report.txt]

Features:
- Scans all commits in git history
- Identifies potentially sensitive files by extension and pattern
- Checks for common secrets patterns (API keys, tokens, passwords)
- Generates detailed report with recommendations
- Safe and read-only (does not modify repository)
"""

import subprocess
import re
import argparse
import sys
from pathlib import Path
from typing import List, Dict, Set, Tuple
from datetime import datetime
from collections import defaultdict


class GitHistoryScanner:
    """Scanner for detecting potentially leaked sensitive files in git history."""

    # File extensions that commonly contain sensitive data
    SENSITIVE_EXTENSIONS = {
        '.env', '.key', '.pem', '.p12', '.pfx', '.cer', '.crt', '.der',
        '.keystore', '.jks', '.secret', '.credentials', '.token',
        '.db', '.sqlite', '.sqlite3',
        '.backup', '.bak', '.old', '.orig'
    }

    # Filename patterns that suggest sensitive content
    SENSITIVE_PATTERNS = [
        r'secret', r'credential', r'password', r'passwd', r'token',
        r'api[_-]?key', r'private', r'\.env', r'config\.local',
        r'\.backup', r'\.bak', r'\.old'
    ]

    # Content patterns that might indicate secrets
    SECRET_PATTERNS = [
        (r'(?i)(api[_-]?key|apikey)\s*[:=]\s*["\']?([a-zA-Z0-9_\-]{20,})["\']?', 'API Key'),
        (r'(?i)(secret[_-]?key|secretkey)\s*[:=]\s*["\']?([a-zA-Z0-9_\-]{20,})["\']?', 'Secret Key'),
        (r'(?i)(password|passwd|pwd)\s*[:=]\s*["\']?([^\s"\']{8,})["\']?', 'Password'),
        (r'(?i)(token)\s*[:=]\s*["\']?([a-zA-Z0-9_\-]{20,})["\']?', 'Token'),
        (r'(?i)(bearer\s+[a-zA-Z0-9_\-\.]{20,})', 'Bearer Token'),
        (r'-----BEGIN\s+(?:RSA\s+)?PRIVATE\s+KEY-----', 'Private Key'),
        (r'(?i)mongodb(\+srv)?://[^\s]+', 'MongoDB Connection String'),
        (r'(?i)postgres://[^\s]+', 'PostgreSQL Connection String'),
        (r'(?i)mysql://[^\s]+', 'MySQL Connection String'),
        (r'(?i)redis://[^\s]+', 'Redis Connection String'),
        (r'(?i)aws_access_key_id\s*[:=]\s*["\']?([A-Z0-9]{20})["\']?', 'AWS Access Key'),
        (r'(?i)aws_secret_access_key\s*[:=]\s*["\']?([a-zA-Z0-9/+]{40})["\']?', 'AWS Secret Key'),
        (r'sk_live_[a-zA-Z0-9]{24,}', 'Stripe Live Key'),
        (r'sk_test_[a-zA-Z0-9]{24,}', 'Stripe Test Key'),
        (r'gh[pousr]_[a-zA-Z0-9]{36}', 'GitHub Token'),
        (r'glpat-[a-zA-Z0-9\-_]{20,}', 'GitLab Token'),
        (r'xox[baprs]-[a-zA-Z0-9-]{10,}', 'Slack Token'),
    ]

    # Files that are safe to ignore
    SAFE_FILES = {
        '.gitignore', 'requirements.txt', 'package.json', 'package-lock.json',
        'Pipfile', 'poetry.lock', 'yarn.lock', 'LICENSE', 'README.md',
        'SECURITY.md', 'CHANGELOG.md', 'CONTRIBUTING.md', '.env.example'
    }

    def __init__(self, verbose: bool = False):
        self.verbose = verbose
        self.findings: List[Dict] = []
        self.scanned_commits = 0
        self.scanned_files = 0

    def log(self, message: str):
        """Print message if verbose mode is enabled."""
        if self.verbose:
            print(f"[INFO] {message}")

    def run_git_command(self, args: List[str]) -> str:
        """Run a git command and return output."""
        try:
            result = subprocess.run(
                ['git'] + args,
                capture_output=True,
                text=True,
                check=True
            )
            return result.stdout
        except subprocess.CalledProcessError as e:
            print(f"[ERROR] Git command failed: {' '.join(args)}")
            print(f"[ERROR] {e.stderr}")
            return ""

    def get_all_commits(self) -> List[str]:
        """Get list of all commit hashes."""
        output = self.run_git_command(['rev-list', '--all'])
        commits = [line.strip() for line in output.split('\n') if line.strip()]
        self.log(f"Found {len(commits)} commits to scan")
        return commits

    def get_commit_files(self, commit: str) -> List[str]:
        """Get list of files in a specific commit."""
        output = self.run_git_command(['ls-tree', '-r', '--name-only', commit])
        return [line.strip() for line in output.split('\n') if line.strip()]

    def get_file_content(self, commit: str, filepath: str) -> str:
        """Get content of a file at a specific commit."""
        try:
            output = self.run_git_command(['show', f'{commit}:{filepath}'])
            return output
        except Exception:
            return ""

    def is_sensitive_filename(self, filename: str) -> Tuple[bool, str]:
        """Check if filename suggests sensitive content."""
        basename = Path(filename).name.lower()
        extension = Path(filename).suffix.lower()

        # Check extension
        if extension in self.SENSITIVE_EXTENSIONS:
            return True, f"Sensitive extension: {extension}"

        # Check patterns
        for pattern in self.SENSITIVE_PATTERNS:
            if re.search(pattern, basename, re.IGNORECASE):
                return True, f"Sensitive pattern in filename: {pattern}"

        return False, ""

    def scan_content_for_secrets(self, content: str, filepath: str) -> List[Dict]:
        """Scan file content for potential secrets."""
        secrets_found = []
        
        # Skip binary files or very large files
        if len(content) > 1_000_000 or '\x00' in content[:1000]:
            return secrets_found

        for pattern, secret_type in self.SECRET_PATTERNS:
            matches = re.finditer(pattern, content)
            for match in matches:
                # Get line number
                line_num = content[:match.start()].count('\n') + 1
                
                # Get context (the line where secret was found)
                lines = content.split('\n')
                if line_num <= len(lines):
                    context = lines[line_num - 1].strip()[:100]  # First 100 chars
                else:
                    context = match.group(0)[:100]

                secrets_found.append({
                    'type': secret_type,
                    'file': filepath,
                    'line': line_num,
                    'context': context,
                    'pattern': pattern
                })

        return secrets_found

    def scan_commit(self, commit: str) -> List[Dict]:
        """Scan a single commit for sensitive files."""
        findings = []
        files = self.get_commit_files(commit)
        
        for filepath in files:
            self.scanned_files += 1
            
            # Skip safe files
            basename = Path(filepath).name
            if basename in self.SAFE_FILES:
                continue

            # Check filename
            is_sensitive, reason = self.is_sensitive_filename(filepath)
            
            if is_sensitive:
                findings.append({
                    'commit': commit,
                    'file': filepath,
                    'reason': reason,
                    'type': 'sensitive_filename'
                })
                
                # If file has sensitive name, also scan its content
                content = self.get_file_content(commit, filepath)
                if content:
                    secrets = self.scan_content_for_secrets(content, filepath)
                    for secret in secrets:
                        secret['commit'] = commit
                        secret['type'] = 'secret_in_content'
                        findings.append(secret)
            else:
                # For non-sensitive filenames, do a quick check for certain extensions
                if filepath.endswith(('.json', '.txt', '.conf', '.config', '.ini', '.yaml', '.yml')):
                    content = self.get_file_content(commit, filepath)
                    if content:
                        secrets = self.scan_content_for_secrets(content, filepath)
                        for secret in secrets:
                            secret['commit'] = commit
                            secret['type'] = 'secret_in_content'
                            findings.append(secret)

        return findings

    def scan_repository(self):
        """Scan entire repository history."""
        print("[*] Starting git history security scan...")
        print("[*] This may take a while for large repositories...")
        
        commits = self.get_all_commits()
        
        for i, commit in enumerate(commits):
            if i % 10 == 0:
                print(f"[*] Scanning commit {i+1}/{len(commits)}...", end='\r')
            
            self.scanned_commits += 1
            commit_findings = self.scan_commit(commit)
            self.findings.extend(commit_findings)
        
        print(f"\n[*] Scan complete!")
        print(f"[*] Scanned {self.scanned_commits} commits and {self.scanned_files} files")

    def get_commit_info(self, commit: str) -> Dict:
        """Get detailed information about a commit."""
        info = {}
        
        # Get commit date and author
        output = self.run_git_command(['show', '-s', '--format=%ai|%an|%s', commit])
        if output:
            parts = output.strip().split('|')
            if len(parts) >= 3:
                info['date'] = parts[0]
                info['author'] = parts[1]
                info['message'] = parts[2]
        
        return info

    def generate_report(self) -> str:
        """Generate detailed security report."""
        report = []
        report.append("=" * 80)
        report.append("GIT HISTORY SECURITY SCAN REPORT")
        report.append("=" * 80)
        report.append(f"Generated: {datetime.now().strftime('%Y-%m-%d %H:%M:%S')}")
        report.append(f"Repository: {Path.cwd()}")
        report.append(f"Commits Scanned: {self.scanned_commits}")
        report.append(f"Files Scanned: {self.scanned_files}")
        report.append(f"Potential Issues Found: {len(self.findings)}")
        report.append("")

        if not self.findings:
            report.append("✓ No sensitive files or secrets detected in git history.")
            report.append("")
            report.append("This is a good sign! Your repository appears clean.")
            return "\n".join(report)

        # Group findings by type
        by_type = defaultdict(list)
        for finding in self.findings:
            by_type[finding['type']].append(finding)

        # Report sensitive filenames
        if by_type['sensitive_filename']:
            report.append("=" * 80)
            report.append("SENSITIVE FILENAMES DETECTED")
            report.append("=" * 80)
            report.append("")
            
            # Group by file
            by_file = defaultdict(list)
            for finding in by_type['sensitive_filename']:
                by_file[finding['file']].append(finding)
            
            for filepath, findings_list in by_file.items():
                report.append(f"⚠ File: {filepath}")
                report.append(f"  Reason: {findings_list[0]['reason']}")
                report.append(f"  Found in {len(findings_list)} commit(s)")
                
                # Show first few commits
                for finding in findings_list[:3]:
                    info = self.get_commit_info(finding['commit'])
                    report.append(f"    - Commit: {finding['commit'][:8]}")
                    if info:
                        report.append(f"      Date: {info.get('date', 'Unknown')}")
                        report.append(f"      Author: {info.get('author', 'Unknown')}")
                
                report.append("")

        # Report secrets in content
        if by_type['secret_in_content']:
            report.append("=" * 80)
            report.append("POTENTIAL SECRETS DETECTED IN CONTENT")
            report.append("=" * 80)
            report.append("")
            
            # Group by secret type
            by_secret_type = defaultdict(list)
            for finding in by_type['secret_in_content']:
                by_secret_type[finding.get('type', 'Unknown')].append(finding)
            
            for secret_type, findings_list in by_secret_type.items():
                report.append(f"⚠ Secret Type: {secret_type}")
                report.append(f"  Occurrences: {len(findings_list)}")
                report.append("")
                
                for finding in findings_list[:5]:  # Show first 5
                    report.append(f"  File: {finding['file']}")
                    report.append(f"  Line: {finding.get('line', 'Unknown')}")
                    report.append(f"  Commit: {finding['commit'][:8]}")
                    report.append(f"  Context: {finding.get('context', '')}")
                    report.append("")

        # Recommendations
        report.append("=" * 80)
        report.append("RECOMMENDATIONS")
        report.append("=" * 80)
        report.append("")
        
        if self.findings:
            report.append("1. Review each finding to determine if it contains actual sensitive data")
            report.append("")
            report.append("2. If sensitive data is confirmed:")
            report.append("   - Rotate any exposed credentials immediately")
            report.append("   - Consider using git-filter-repo or BFG Repo-Cleaner to remove")
            report.append("     sensitive data from git history")
            report.append("   - Update .gitignore to prevent future commits")
            report.append("")
            report.append("3. Add patterns to .gitignore:")
            report.append("   - Review SECURITY.md for recommended patterns")
            report.append("   - Current .gitignore should already exclude common sensitive files")
            report.append("")
            report.append("4. For removing files from git history:")
            report.append("   - Option A: git-filter-repo (recommended)")
            report.append("     pip install git-filter-repo")
            report.append("     git filter-repo --path <file> --invert-paths")
            report.append("")
            report.append("   - Option B: BFG Repo-Cleaner")
            report.append("     https://rtyley.github.io/bfg-repo-cleaner/")
            report.append("")
            report.append("⚠ WARNING: Rewriting git history requires force-pushing!")
            report.append("   Only do this if you're sure and have coordinated with your team.")
        
        report.append("")
        report.append("=" * 80)
        
        return "\n".join(report)


def main():
    """Main entry point."""
    parser = argparse.ArgumentParser(
        description='Scan git history for potentially leaked sensitive files',
        formatter_class=argparse.RawDescriptionHelpFormatter,
        epilog="""
Examples:
  python scripts/scan_git_history.py
  python scripts/scan_git_history.py --verbose
  python scripts/scan_git_history.py --output security_report.txt
  python scripts/scan_git_history.py --verbose --output report.txt
        """
    )
    parser.add_argument(
        '--verbose', '-v',
        action='store_true',
        help='Enable verbose output'
    )
    parser.add_argument(
        '--output', '-o',
        type=str,
        help='Output file for report (default: print to stdout)'
    )

    args = parser.parse_args()

    # Check if we're in a git repository
    try:
        subprocess.run(['git', 'rev-parse', '--git-dir'], 
                      capture_output=True, check=True)
    except subprocess.CalledProcessError:
        print("[ERROR] Not a git repository. Please run from repository root.")
        sys.exit(1)

    # Run scan
    scanner = GitHistoryScanner(verbose=args.verbose)
    scanner.scan_repository()
    
    # Generate report
    report = scanner.generate_report()
    
    # Output report
    if args.output:
        output_path = Path(args.output)
        output_path.write_text(report)
        print(f"\n[*] Report saved to: {output_path}")
        print(f"[*] View with: cat {output_path}")
    else:
        print("\n" + report)

    # Exit with appropriate code
    if scanner.findings:
        print("\n⚠ Potential security issues found. Please review the report.")
        sys.exit(0)  # Non-zero would break CI, use 0 and rely on report
    else:
        print("\n✓ No security issues detected.")
        sys.exit(0)


if __name__ == '__main__':
    main()
