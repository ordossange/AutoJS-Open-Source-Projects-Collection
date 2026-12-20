# db-extractor

db-extractor is a browser bookmarklet for extracting and formatting records from a legacy database system.

## Overview
db-extractor was created to support data migration between systems without APIs or bulk import/export capabilities.
- The source system only exposes records through HTML pages with irregular structure, making scripted extraction or reliable copy/paste impractical. 
- The target system requires human judgment at various points during each migration, with contextual interpretation and decision making that should not be automated.
As a result, this tool is designed for an interactive workflow, handling repetitive tasks and preserving human judgment for the places it matters.

db-extractor runs directly in the browser, extracts only the relevant data from a page, and presents outputs with a normalized structure for efficient review and transfer.

## Instructions

### Setup
1. Copy the contents of an extractor script (described in the **Versions** section)
2. Open your web browser
3. Create a new bookmark, pasting the copied script into the URL/location field. This creates a JavaScript bookmarklet that will run when clicked.

### Usage
1. Navigate to a record page in the legacy database system using a web browser.
2. Click the bookmark you created during setup.
3. A modal window will appear, displaying the extracted and reformatted data.
4. Review the data in the modal window. Copy any necessary fields using the provided buttons, and complete migration steps as needed.

## Versions
Each of the following files can be found in the main folder. Besides `extractor-source.js`, each file is a minified javascript file ready to be copied for use as a bookmarklet. 
- `extractor-basic.js` - Basic version with default settings applied.
- `extractor-nested.js` - Automatically skips empty fields within nested records. 
- `extractor-nested-picky.js` - Skips a predetermined set of fields within nested records, plus empty fields.

- `extractor-basic-auto.js` - Functionally equivalent to `extractor-basic.js`, automatically copies full output to clipboard when run.
- `extractor-nested-auto.js` - Functionally equivalent to `extractor-nested.js`, but automatically copies full output to clipboard when run.
- `extractor-nested-picky-auto.js` - Functionally equivalent to `extractor-nested-picky.js`, but automatically copies full output to clipboard when run.

- `extractor-source.js` - Human-readable version with comments and modular functions for clarity. Cannot be copied directly into a bookmark. 
All versions above are minified versions of extractor-source.js, with settings adjusted as described.

## Author
Created by Jay Moran in January 2026
- Github [github.com/jaymoran103](https://github.com/jaymoran103)
- Email: jaymorandev@gmail.com