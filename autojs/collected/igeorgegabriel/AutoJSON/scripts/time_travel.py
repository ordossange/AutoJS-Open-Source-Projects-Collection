#!/usr/bin/env python3
"""Simple time-travel debugging tool for AutoJSON.

Ultra-simple interface for newbies to compare errors over time.
"""

import sys
import json
from pathlib import Path
from datetime import datetime

# Add parent directory to path to import autojson_core
sys.path.insert(0, str(Path(__file__).parent.parent))

try:
    from autojson_core.time_travel import TimeTravelArchive
except ImportError:
    print("Error: Could not import TimeTravelArchive")
    print("Make sure you're running this from the AutoJSON directory")
    sys.exit(1)


def print_comparison(comparison: dict):
    """Print a user-friendly comparison report."""
    print("\n" + "="*60)
    print("[CHART] TIME-TRAVEL COMPARISON")
    print("="*60)
    
    fixed = comparison.get('fixed', [])
    new = comparison.get('new', [])
    worse = comparison.get('worse', [])
    better = comparison.get('better', [])
    
    if fixed:
        print(f"\n[+] FIXED ({len(fixed)} errors resolved!):")
        for error in fixed[:5]:  # Show top 5
            msg = error.get('message', 'Unknown')[:60]
            location = f"{error.get('primary_file', 'unknown')}:{error.get('approx_line', '?')}"
            print(f"   * {msg}...")
            print(f"     at {location}")
    
    if new:
        print(f"\n[-] NEW ({len(new)} errors appeared):")
        for error in new[:5]:  # Show top 5
            msg = error.get('message', 'Unknown')[:60]
            location = f"{error.get('primary_file', 'unknown')}:{error.get('approx_line', '?')}"
            impact = error.get('impact_score', 0)
            category = error.get('category', 'unknown')
            print(f"   * {msg}...")
            print(f"     at {location}")
            print(f"     Impact: {impact}/100, Category: {category}")
    
    if worse:
        print(f"\n[!]  GETTING WORSE ({len(worse)} errors increasing):")
        for error in worse[:5]:  # Show top 5
            msg = error.get('message', 'Unknown')[:60]
            before = error.get('before_count', 0)
            after = error.get('after_count', 0)
            increase = after - before
            print(f"   * {msg}...")
            print(f"     Count: {before} -> {after} (+{increase})")
    
    if better:
        print(f"\n[v] IMPROVING ({len(better)} errors decreasing):")
        for error in better[:3]:  # Show top 3
            msg = error.get('message', 'Unknown')[:60]
            before = error.get('before_count', 0)
            after = error.get('after_count', 0)
            decrease = before - after
            print(f"   * {msg}...")
            print(f"     Count: {before} -> {after} (-{decrease})")
    
    if not (fixed or new or worse or better):
        print("\n[=] No changes detected - all errors remain the same")
    
    print("\n" + "="*60)
    print(f"Summary: {len(fixed)} fixed, {len(new)} new, {len(worse)} worse, {len(better)} better")
    print("="*60 + "\n")


def main():
    """Main entry point for time-travel tool."""
    
    # Initialize time-travel
    try:
        tt = TimeTravelArchive()
    except Exception as e:
        print(f"Error: Could not initialize time-travel: {e}")
        sys.exit(1)
    
    # Parse command
    if len(sys.argv) == 1:
        # No arguments - show help
        print(" AutoJSON Time-Travel Debugging")
        print("\nSimple commands for newbies:\n")
        print("  python scripts/time_travel.py last-hour")
        print("      Compare current errors with 1 hour ago\n")
        print("  python scripts/time_travel.py last-day")
        print("      Compare current errors with yesterday\n")
        print("  python scripts/time_travel.py status")
        print("      Show time-travel status and available snapshots\n")
        print("  python scripts/time_travel.py list")
        print("      List all available snapshots\n")
        print("\nNote: Snapshots are created automatically - no manual action needed!")
        sys.exit(0)
    
    command = sys.argv[1].lower()
    
    if command == "status":
        print(tt.get_summary())
        return
    
    elif command == "list":
        archives = sorted(tt.history_dir.glob("*.json"), reverse=True)
        if not archives:
            print("No snapshots yet. Snapshots are created automatically when errors are saved.")
            return
        
        print(f"\n Available Snapshots ({len(archives)} total):\n")
        for i, archive in enumerate(archives[:20], 1):  # Show last 20
            try:
                timestamp = datetime.strptime(archive.stem, "%Y-%m-%d_%H-%M-%S")
                time_str = timestamp.strftime("%Y-%m-%d %H:%M:%S")
                
                # Load and count errors
                with open(archive, 'r') as f:
                    data = json.load(f)
                fe_count = len(data.get('frontend_errors', []))
                be_count = len(data.get('backend_errors', []))
                total = fe_count + be_count
                
                print(f"  {i}. {time_str} - {total} errors (FE: {fe_count}, BE: {be_count})")
            except (ValueError, json.JSONDecodeError):
                print(f"  {i}. {archive.name}")
        
        if len(archives) > 20:
            print(f"\n  ... and {len(archives) - 20} more")
        print()
    
    elif command == "last-hour":
        print(" Comparing current errors with 1 hour ago...\n")
        
        before = tt.get_archive_before(minutes=60)
        if not before:
            print("No snapshot from 1 hour ago found.")
            print("Snapshots are created automatically. Come back in an hour!")
            return
        
        current = Path(".autojson_debug_context.json")
        if not current.exists():
            print("No current error context found (.autojson_debug_context.json)")
            return
        
        before_time = datetime.strptime(before.stem, "%Y-%m-%d_%H-%M-%S")
        print(f"Comparing:")
        print(f"  Before: {before_time.strftime('%Y-%m-%d %H:%M:%S')}")
        print(f"  Now:    {datetime.now().strftime('%Y-%m-%d %H:%M:%S')}")
        
        comparison = tt.compare_archives(before, current)
        print_comparison(comparison)
    
    elif command == "last-day":
        print(" Comparing current errors with yesterday...\n")
        
        before = tt.get_archive_before(minutes=24*60)  # 24 hours
        if not before:
            print("No snapshot from yesterday found.")
            print("Snapshots are created automatically. Come back tomorrow!")
            return
        
        current = Path(".autojson_debug_context.json")
        if not current.exists():
            print("No current error context found (.autojson_debug_context.json)")
            return
        
        before_time = datetime.strptime(before.stem, "%Y-%m-%d_%H-%M-%S")
        print(f"Comparing:")
        print(f"  Before: {before_time.strftime('%Y-%m-%d %H:%M:%S')}")
        print(f"  Now:    {datetime.now().strftime('%Y-%m-%d %H:%M:%S')}")
        
        comparison = tt.compare_archives(before, current)
        print_comparison(comparison)
    
    else:
        print(f"Unknown command: {command}")
        print("Use 'python scripts/time_travel.py' to see available commands")
        sys.exit(1)


if __name__ == "__main__":
    main()
