#!/usr/bin/env python3
"""Compare two error archives to see what changed."""

import json
import sys
from pathlib import Path

def load_errors(file_path):
    """Load errors from archive file."""
    with open(file_path, 'r') as f:
        data = json.load(f)
    
    # Create lookup by error ID
    errors = {}
    for fe in data.get('frontend_errors', []):
        errors[fe['id']] = fe
    for be in data.get('backend_errors', []):
        errors[be['id']] = be
    
    return errors

def compare_archives(before_file, after_file):
    """Compare two error archives."""
    before = load_errors(before_file)
    after = load_errors(after_file)
    
    # Find differences
    before_ids = set(before.keys())
    after_ids = set(after.keys())
    
    fixed = before_ids - after_ids  # In before, not in after
    new = after_ids - before_ids     # In after, not in before
    persisting = before_ids & after_ids  # In both
    
    # Check for worsening errors (increased count)
    worse = []
    better = []
    for error_id in persisting:
        before_count = before[error_id]['count']
        after_count = after[error_id]['count']
        if after_count > before_count:
            worse.append((error_id, before[error_id], after[error_id]))
        elif after_count < before_count:
            better.append((error_id, before[error_id], after[error_id]))
    
    # Print report
    print(f"\n📊 Error Comparison Report")
    print(f"   Before: {before_file}")
    print(f"   After:  {after_file}")
    print(f"\n{'='*60}")
    
    if fixed:
        print(f"\n✅ FIXED ERRORS ({len(fixed)}):")
        for error_id in fixed:
            error = before[error_id]
            print(f"   - {error['message'][:60]}...")
            print(f"     ({error.get('primary_file', 'unknown')}:{error.get('approx_line', '?')})")
    
    if new:
        print(f"\n❌ NEW ERRORS ({len(new)}):")
        for error_id in new:
            error = after[error_id]
            print(f"   - {error['message'][:60]}...")
            print(f"     ({error.get('primary_file', 'unknown')}:{error.get('approx_line', '?')})")
            print(f"     Impact: {error.get('impact_score', 0)}, Category: {error.get('category', 'unknown')}")
    
    if worse:
        print(f"\n⚠️  WORSENING ERRORS ({len(worse)}):")
        for error_id, before_e, after_e in worse:
            print(f"   - {after_e['message'][:60]}...")
            print(f"     Count: {before_e['count']} → {after_e['count']} (+{after_e['count'] - before_e['count']})")
    
    if better:
        print(f"\n📉 IMPROVING ERRORS ({len(better)}):")
        for error_id, before_e, after_e in better:
            print(f"   - {after_e['message'][:60]}...")
            print(f"     Count: {before_e['count']} → {after_e['count']} (-{before_e['count'] - after_e['count']})")
    
    if persisting and not worse and not better:
        print(f"\n➡️  UNCHANGED ERRORS ({len(persisting)}):")
        print(f"   All persisting errors have same frequency")
    
    print(f"\n{'='*60}")
    print(f"Summary:")
    print(f"  Fixed: {len(fixed)}, New: {len(new)}, Worse: {len(worse)}, Better: {len(better)}")
    
    # Return stats for programmatic use
    return {
        'fixed': len(fixed),
        'new': len(new),
        'worse': len(worse),
        'better': len(better),
        'total_before': len(before),
        'total_after': len(after)
    }

if __name__ == "__main__":
    if len(sys.argv) != 3:
        print("Usage: python compare_errors.py <before.json> <after.json>")
        print("\nExamples:")
        print("  # Compare yesterday vs today")
        print("  python compare_errors.py .autojson_history/2025-12-10.json .autojson_debug_context.json")
        print("\n  # Compare two archived dates")
        print("  python compare_errors.py .autojson_history/2025-12-08.json .autojson_history/2025-12-10.json")
        sys.exit(1)
    
    before = Path(sys.argv[1])
    after = Path(sys.argv[2])
    
    if not before.exists():
        print(f"Error: {before} not found")
        sys.exit(1)
    
    if not after.exists():
        print(f"Error: {after} not found")
        sys.exit(1)
    
    compare_archives(before, after)
