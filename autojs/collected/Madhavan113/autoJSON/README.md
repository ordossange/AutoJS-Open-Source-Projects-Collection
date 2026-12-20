# AutoJSON Converter

Batch convert CSV and XML files to JSON.

## Quick Start

1. **Drop your files** into the `./data` directory
2. **Run the converter**:
   ```bash
   python converter.py
   ```
3. **Find your JSON** in the `./output` directory

## Usage

```bash
# Convert all files in ./data directory
python converter.py

# Watch mode - auto-convert new files as they appear
python converter.py --watch

# Convert specific files
python converter.py myfile.csv anotherfile.xml

# Custom directories
python converter.py --data /path/to/input --output /path/to/output
```

## Supported Formats

| Input Format | Output |
|--------------|--------|
| `.csv`       | JSON array of objects |
| `.xml`       | Nested JSON object |

## Directory Structure

```
autoJSON/
├── data/          # Drop your CSV/XML files here
├── output/        # Converted JSON files appear here
├── converter.py   # Main conversion script
└── README.md
```

## Features

- **Automatic type detection**: Numbers, booleans, and nulls are properly typed
- **Watch mode**: Continuously monitors for new files
- **Batch processing**: Convert entire directories at once
- **Timestamped output**: Prevents accidental overwrites
