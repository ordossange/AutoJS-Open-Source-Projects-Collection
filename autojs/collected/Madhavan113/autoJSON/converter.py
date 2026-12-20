#!/usr/bin/env python3
"""
AutoJSON Converter - Batch convert CSV/XML files to JSON

Usage:
    python converter.py              # Convert all files in ./data
    python converter.py --watch      # Watch mode: auto-convert new files
    python converter.py file.csv     # Convert specific file
"""

import argparse
import csv
import json
import os
import sys
import time
import xml.etree.ElementTree as ET
from pathlib import Path
from typing import Any, Dict, List, Optional
from datetime import datetime


# Directories
DATA_DIR = Path(__file__).parent / "data"
OUTPUT_DIR = Path(__file__).parent / "output"


def csv_to_json(filepath: Path) -> List[Dict[str, Any]]:
    """Convert a CSV file to a list of dictionaries."""
    records = []
    with open(filepath, 'r', encoding='utf-8-sig') as f:
        reader = csv.DictReader(f)
        for row in reader:
            # Clean up empty strings and convert types where possible
            cleaned_row = {}
            for key, value in row.items():
                if value == '':
                    cleaned_row[key] = None
                elif value.lower() in ('true', 'false'):
                    cleaned_row[key] = value.lower() == 'true'
                else:
                    # Try to parse as number
                    try:
                        if '.' in value:
                            cleaned_row[key] = float(value)
                        else:
                            cleaned_row[key] = int(value)
                    except ValueError:
                        cleaned_row[key] = value
            records.append(cleaned_row)
    return records


def xml_element_to_dict(element: ET.Element) -> Dict[str, Any]:
    """Recursively convert an XML element to a dictionary."""
    result: Dict[str, Any] = {}
    
    # Add attributes
    if element.attrib:
        result['@attributes'] = dict(element.attrib)
    
    # Add text content
    if element.text and element.text.strip():
        if len(element) == 0 and not element.attrib:
            return element.text.strip()
        result['#text'] = element.text.strip()
    
    # Process child elements
    children: Dict[str, List[Any]] = {}
    for child in element:
        child_data = xml_element_to_dict(child)
        tag = child.tag
        
        if tag in children:
            children[tag].append(child_data)
        else:
            children[tag] = [child_data]
    
    # Flatten single-item lists
    for tag, items in children.items():
        if len(items) == 1:
            result[tag] = items[0]
        else:
            result[tag] = items
    
    return result


def xml_to_json(filepath: Path) -> Dict[str, Any]:
    """Convert an XML file to a dictionary."""
    tree = ET.parse(filepath)
    root = tree.getroot()
    return {root.tag: xml_element_to_dict(root)}


def convert_file(filepath: Path, output_dir: Optional[Path] = None) -> Path:
    """Convert a single file to JSON and return the output path."""
    if output_dir is None:
        output_dir = OUTPUT_DIR
    
    output_dir.mkdir(parents=True, exist_ok=True)
    
    suffix = filepath.suffix.lower()
    
    if suffix == '.csv':
        data = csv_to_json(filepath)
    elif suffix in ('.xml', '.xsd'):
        data = xml_to_json(filepath)
    else:
        raise ValueError(f"Unsupported file type: {suffix}")
    
    # Create output filename with timestamp to avoid overwrites
    timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
    output_filename = f"{filepath.stem}_{timestamp}.json"
    output_path = output_dir / output_filename
    
    with open(output_path, 'w', encoding='utf-8') as f:
        json.dump(data, f, indent=2, ensure_ascii=False)
    
    return output_path


def convert_all(data_dir: Optional[Path] = None, output_dir: Optional[Path] = None) -> List[Path]:
    """Convert all supported files in the data directory."""
    if data_dir is None:
        data_dir = DATA_DIR
    if output_dir is None:
        output_dir = OUTPUT_DIR
    
    data_dir.mkdir(parents=True, exist_ok=True)
    
    converted = []
    supported_extensions = {'.csv', '.xml', '.xsd'}
    
    for filepath in data_dir.iterdir():
        if filepath.suffix.lower() in supported_extensions:
            try:
                output_path = convert_file(filepath, output_dir)
                print(f"✓ Converted: {filepath.name} → {output_path.name}")
                converted.append(output_path)
            except Exception as e:
                print(f"✗ Error converting {filepath.name}: {e}", file=sys.stderr)
    
    return converted


def watch_mode(data_dir: Optional[Path] = None, output_dir: Optional[Path] = None, interval: float = 2.0):
    """Watch the data directory and convert new files automatically."""
    if data_dir is None:
        data_dir = DATA_DIR
    if output_dir is None:
        output_dir = OUTPUT_DIR
    
    data_dir.mkdir(parents=True, exist_ok=True)
    
    processed: set = set()
    supported_extensions = {'.csv', '.xml', '.xsd'}
    
    print(f"👀 Watching {data_dir} for new files...")
    print(f"   Output directory: {output_dir}")
    print("   Press Ctrl+C to stop\n")
    
    try:
        while True:
            for filepath in data_dir.iterdir():
                if filepath.suffix.lower() in supported_extensions and filepath not in processed:
                    try:
                        output_path = convert_file(filepath, output_dir)
                        print(f"✓ Converted: {filepath.name} → {output_path.name}")
                        processed.add(filepath)
                    except Exception as e:
                        print(f"✗ Error converting {filepath.name}: {e}", file=sys.stderr)
                        processed.add(filepath)  # Mark as processed to avoid retrying
            time.sleep(interval)
    except KeyboardInterrupt:
        print("\n\n👋 Watch mode stopped")


def main():
    parser = argparse.ArgumentParser(
        description="Convert CSV/XML files to JSON",
        formatter_class=argparse.RawDescriptionHelpFormatter,
        epilog="""
Examples:
  python converter.py                    # Convert all files in ./data
  python converter.py --watch            # Watch mode: auto-convert new files
  python converter.py myfile.csv         # Convert a specific file
  python converter.py file1.csv file2.xml  # Convert multiple files
        """
    )
    parser.add_argument(
        'files', 
        nargs='*', 
        help='Specific files to convert (optional)'
    )
    parser.add_argument(
        '--watch', '-w',
        action='store_true',
        help='Watch mode: continuously monitor data directory for new files'
    )
    parser.add_argument(
        '--output', '-o',
        type=Path,
        default=OUTPUT_DIR,
        help=f'Output directory (default: {OUTPUT_DIR})'
    )
    parser.add_argument(
        '--data', '-d',
        type=Path,
        default=DATA_DIR,
        help=f'Data directory to scan (default: {DATA_DIR})'
    )
    
    args = parser.parse_args()
    
    if args.files:
        # Convert specific files
        for file in args.files:
            filepath = Path(file)
            if not filepath.exists():
                print(f"✗ File not found: {file}", file=sys.stderr)
                continue
            try:
                output_path = convert_file(filepath, args.output)
                print(f"✓ Converted: {filepath.name} → {output_path.name}")
            except Exception as e:
                print(f"✗ Error converting {filepath.name}: {e}", file=sys.stderr)
    elif args.watch:
        # Watch mode
        watch_mode(args.data, args.output)
    else:
        # Convert all files in data directory
        print(f"📁 Scanning {args.data} for files...\n")
        converted = convert_all(args.data, args.output)
        if converted:
            print(f"\n✅ Converted {len(converted)} file(s)")
        else:
            print("No CSV or XML files found in data directory.")
            print(f"Place your files in: {args.data.absolute()}")


if __name__ == "__main__":
    main()
