/*
Script for extracting and reformatting data from html pages.
Created by Jay Moran in January 2026

Execution Steps:
- extractMetadata() - Locate and store key metadata (used for a separate database task)
- extractSections() - Locate and store data from defined sections
- reviewOutput()    - Review and format each stored section, returning only relevant, display-ready data
- displayOutput()   - Create and display modal with final output, including copy functionality
*/

const MODAL_STYLE = `
    position: fixed;
    z-index: 10000;

    top: 50%;
    left: 50%;
    transform: translate(-50%,-50%);
    max-width: 800px;
    width: 90%;
    max-height: 80vh;
    padding: 20px;

    background: white;
    border: 1px solid black;
    border-radius: 10px;
    box-shadow: 0 4px 20px rgba(0,0,0,0.3);
`;

const TEXTAREA_STYLE = `
    width: 100%;
    height: 300px;
    padding: 10px;
    border: 1px solid black;
    border-radius: 5px;
    margin-bottom: 15px;
    box-sizing: border-box;
    resize: none;
`;

const BUTTONCONTAINER_STYLE = `
    display: flex;
    gap: 25px;
    justify-content: right;
`;

const OVERLAY_STYLE = `
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background-color: rgba(0, 0, 0, 0.5);
    z-index: 9999;
`;

const BUTTON_STYLE = `
    padding: 10px 20px;
    border: 1px solid gray;
    border-radius: 5px;
    cursor: pointer;
    font-weight: bold;
`;

// Configuration constants
const autoCopy = true; // Determines if modal should automatically copy output text upon creation. Useful for the intended workflow.
const PROCESS_NESTED_RECORDS = true; // Toggle to enable/disable processing of nested records in COMMENTS section
const SKIP_NESTED_FIELDS = true; // Toggle to enable/disable skipping of specific nested fields in COMMENTS section. (Only relevant if PROCESS_NESTED_RECORDS is true)
const SKIPPED_NESTED_FIELDS = [ // List of known nested fields to skip
    "E-MAIL ADDRESS",
    "PREFERED SNAIL MAIL ADDRESS",
    "HIGH SCHOOL INFO",
    "COLLEGE INFO",
    "GRAD SCHOOL INFO",
    "HOME ADDRESS",
    "HOME PHONE",
    "SCHOOL OR BUSINESS ADDRESS",
    "SCHOOL/BUSINESS PHONE",
    "ADDL SCHOOL BUSINESS PHONE",
    "FAX NUMBER",
    "CELL NUMBER",
    "Alternate address:"
]
const EMAIL_FIELDS = [ //List of fields found in email signatures in nested records, for formatting purposes
    "From",
    "Subject",
    "Date",
    "To",
    "Cc",
]
/**
 * Main execution function
 */
function run(){
    let extractedMetadata = extractMetadata();
    let extractedSections = extractSections();
    let reviewedOutput = reviewOutput(extractedSections);
    displayOutput(extractedMetadata, reviewedOutput);
}

/**
 * Locates, and extracts key metadata from a designated header cell.
 * Provides data for conditionally generated copy buttons for these fields.
 * @returns {Object} extracted metadata with birthdate, nickname, and maidenname fields
 */
function extractMetadata(){
    // Locate header cell. Taking advantage of unique attribute in place of a coherent HTML structure
    const headerCell = document.querySelector("td[bgcolor='#ffffcc']");

    if (headerCell){
        const text = headerCell.textContent;

        // Search and capture birthdate, format MM-DD-YYYY or MM-YYYY. Should always be present.
        const birthdateMatch = text.match(/Birthdate:\s*(\d{2}-\d{2}-\d{4}|\d{2}-\d{4})/); 
        let birthdate = birthdateMatch ? birthdateMatch[1] : null;
        if (birthdate){

            //If missing day, default to first of month
            if (birthdate.match(/^\d{2}-\d{4}$/)){
                let tokens = birthdate.split("-");
                if (tokens[0]=="00") tokens[0]="01";//If missing month, default to January
                birthdate = tokens[0]+"-01-"+tokens[1];//remake birthdate string with default day/month as needed.
            }
        }
        // Search and capture nickname, located in parentheses if present. Null if absent
        const nicknameMatch = text.match(/\(([^)]+)\)/);
        const nickname = nicknameMatch ? nicknameMatch[1] : null;
 
        // Search and capture maiden name, located in brackets if present. Null if absent
        const maidenMatch = text.match(/\[([^\]]+)\]/);
        const maidenName = maidenMatch ? maidenMatch[1] : null;


        // Return extracted metadata as object
        return {
            birthdate: birthdate,
            nickname: nickname,
            maidenname: maidenName
        };
    }
}

/**
 * Defines, locates, and extracts data from important sections of the page.
 * @returns {Array} extracted sections with name, type, and content
 * 
 * Uses helper method findNextElement() to locate elements with a given tag
 * Uses helper method extractTableRows() to extract table data
 * Uses helper method extractBlockquoteText() to extract blockquote text
 */
function extractSections(){

    // Array to store extracted sections, returned at end of function
    const extractedSections = [];

    // Define sections to extract, stored by HTML structure type // TODO consider putting in a unified data structure
    const tableSections = [
        // "SOCIAL MEDIA and ONLINE RESOURCES",
        // "ADDRESS(ES)",
        "SCHOOL(S)",
        "ASSOCIATION(S) WITH CAMP",
        "RELATIVES"
    ];

    const blockquoteSections = [
        "BRIEF BIO",
        "COMMENTS"
    ]

    // Query DOM for all section header tags
    const sectionHeaders = document.querySelectorAll('u');

    // Process and store data from important sections, based on structure type
    for (let sectionHeader of sectionHeaders){

        const sectionName = sectionHeader.textContent.trim();

        // Process table section
        if (tableSections.includes(sectionName)){ 

            // Find the table following this section header, push to sections array
            let table = findNextElement(sectionHeader, 'table');
            if (table){
                extractedSections.push ({
                    name: sectionName,
                    type: "table",
                    content: extractTableRows(table)
                });
            }
        } 

        // Process blockquote section
        else if (blockquoteSections.includes(sectionName)){ 

            // Find the blockquote following this section header, push to sections array
            let blockquote = findNextElement(sectionHeader, 'blockquote');
            if (blockquote){
                extractedSections.push ({
                    name: sectionName,
                    type: "text",
                    content: extractBlockquoteText(blockquote)
                });
            }
        } 
        
        //Handle other section
        else {
            console.log(`Skipping section: ${sectionName} - not listed as important`);//TODO give clearer hint to user about adding new sections if desired? Not relevant to this use case
        }

    }

    return extractedSections;        
}

/**
 * Helper method searches DOM (following startElement) for the first occurrence of a given tagName
 * Circumvents wack HTML structure, searching globally instead of relying on sibling/child relationships
 * @param {Element} startElement element to search after
 * @param {string} tagName HTML tag name to search
 * @returns {Element} next element with given tagName, or null if none found
 */
function findNextElement(startElement, tagName){
    let candidates = document.querySelectorAll(tagName);

    // Check each candidate, returning the first that follows the startElement
    for (let candidate of candidates){
        if (startElement.compareDocumentPosition(candidate) & Node.DOCUMENT_POSITION_FOLLOWING){
            return candidate;
        }
    }
    console.log(`Skipping section: ${startElement.textContent} - no ${tagName} found following header`);

    return null;
}

/**
 * Helper method extracts and trims text content from each cell in a given table, returning as array of rows
 * Excludes cells contain a bracketed link for on-site manipulation ([Edit], [Add], [MAP]...)
 * Currently includes empty cells - further handling steps are determined during output formatting
 * 
 * @param {HTMLTableElement} table - table element to extract data from
 * @returns {string[][]} array of rows, each row an array of cell text content. Can be empty if no valid data found
 */
function extractTableRows(table){

    // Ensure given table is valid
    if (!table){
        console.log("Bad input in extractTableRows(): no table data");
        return [];
    }

    const rows = [];
    const tableRows = table.querySelectorAll('tr');

    // Iterate through rows and cells, extracting trimmed text content
    for (let row of tableRows){

        // Extract each cell's text
        const cells = [];
        for (let cell of row.cells){
            let text = cell.textContent.trim();
            
            // Exclude cells with bracketed links
            if (!text.match(/^\[.*\]$/)) { 
                cells.push(text);
            }
        }

        // Store non-empty rows
        if (cells.length > 0 ){
            rows.push(cells);
        }
    }
    return rows;
}

/**
 * Helper method extracts and trims text content from a blockquote element
 * @param {HTMLElement} blockquote element to extract data from
 * @returns {string} cleaned text content, or empty string if none found
 * 
 * Uses helper method cleanNestedComments() to process nested records in COMMENTS section, if enabled
 */
function extractBlockquoteText(blockquote){
    if (!blockquote){
        console.log("Bad input in extractBlockquoteText(): no blockquote data");
        return "";
    }
    // Trim excess whitespace, but not removing intentional line breaks
    let text = blockquote.textContent.replace(/[ \t]+/g, ' ')//Collapse spaces/tabs to a single space
                                     .replace(/\n{3,}/g, '\n\n')//Limit consecutive newlines to two, preserving format of OG nested records
                                     .trim();
    // Optionally process 'COMMENTS' section for nested records
    if (PROCESS_NESTED_RECORDS){
        text = cleanNestedComments(text);
    }
    return text;
}

/**
 * Helper method to clean nested records from COMMENTS section text
 * @param {string} text raw text content from COMMENTS section
 * @returns {string} cleaned text content with nested records removed
 * 
 * Identifies nested records by presence of known field indicators.
 * Skips fields specified in SKIPPED_NESTED_FIELDS array, if enabled by SKIP_NESTED_FIELDS constant.
 */
function cleanNestedComments(text){
    // Check for presence of nested record indicators. //TODO Should be fine with 2, need to confirm that all entries will have this set
    if (!text.includes('CAMP NICKNAME:' )
        // && !text.includes('BIRTHDATE:')
        && !text.includes('E-MAIL ADDRESS:' )
        // && !text.includes('PREFERED SNAIL MAIL ADDRESS:' )
        // && !text.includes('COMMENTS:' )
        ) {
        return text;  // Not a nested record, return as-is
    }

    // Split text into lines for processing
    const lines = text.split('\n');
    const validLines = [];

    let currentIndent;

    for (let line of lines){
        currentIndent = "";
        let trimmedLine = line.trim();

        //Skip empty lines
        if (!trimmedLine){continue};
        
        // Check if line contains a colon, indicating field designation
        if (trimmedLine.includes(':')) {
            // Split into field and value parts
            let colonIndex = trimmedLine.indexOf(':');
            let fieldPart = trimmedLine.substring(0, colonIndex).trim();
            let valuePart = trimmedLine.substring(colonIndex + 1).trim();

            // Determine indentation and line start based on field type.
            let isEmailField = EMAIL_FIELDS.includes(fieldPart)
            currentIndent = isEmailField ? "   " : "      ";// Indent email fields for clarity. Won't change until another row designating a new field is reached.
            lineStart = isEmailField ? "" : "\n";           // Extra newline matches original format, email blocks skip this 

            // Skip known nested fields that are not relevant
            if (SKIP_NESTED_FIELDS && SKIPPED_NESTED_FIELDS.includes(fieldPart)){
                console.log("Skipping nested field: " + fieldPart);
                continue;
            }
            // Skip if value is just whitespace and punctuation
            if (!valuePart || valuePart.match(/^[;\s]*$/)) {
                continue;  // Skip this empty field
            }           
            // Otherwise push to output array
            
            validLines.push(lineStart+currentIndent+fieldPart + ": " + valuePart); //build and push a line a line built 
        } else {
            // If line contains no colon, treat as regular text (likely the continuation of a long comment)
            validLines.push(currentIndent+trimmedLine);
        }
    }
    return validLines.join('\n');
}

/**
 * Review relevance of each section, format non-empty sections for output
 * @param {*} sections array of extracted sections
 * @returns {Array} array of formatted output strings for each relevant section
 * 
 * Uses helper method buildOutputString() to standardize output formatting
 * 
 * // FUTURE: First review COMMENTS section for nested records, add to relevant sections or trim as needed
 * // FUTURE: Standardize table output format, use variable spacing to align columns?
 */
function reviewOutput(sections){    

    // Iterate through stored sections, formatting and adding relevant data to output array
    let reviewedSections = [];
    for (let section of sections){
        
        // For each non-empty section, build an output string and add to output array
        if (section.content.length > 0){
            let outputString = buildOutputString(section);
            reviewedSections.push(outputString);
        }
        else {
            console.log(`Skipping section: ${section.name} - no content to display`);
        }
    } 

    return reviewedSections;
}

/**
 * Helper method standardizes steps for building output strings for various sections.
 * Mode constant defines empty cells in table sections. Currently matches style from original workflow, but easily adjusted
 * 
 * @param {*} section object containing section name, type, and content 
 * @returns {string} formatted output string for the given section
 */
function buildOutputString(section){

    // Consistent style for section header. Further content is appended below
    let outputString = section.name + ":\n";

    //Handle table section
    if (section.type === "table") {

        const mode = "remove";
        const delimiter = "   ";// Options: ", ","   "
        const placeholder = ""; // Options: "","–","   ","(No data)"

        //Iterate through rows, appending to output string. Mode defines handling of empty cells
        for (let row of section.content){
            switch (mode){
                // Skip empty cells
                case "remove":
                    outputString += row.filter(cell => cell.trim() !== "").join(delimiter) + "\n";
                    break;
                // Replace empty cells with placeholder
                case "replace": 
                    outputString += row.map(cell => cell.trim() === "" ? placeholder : cell).join(delimiter)+ "\n";
                    break;
                // Default: include all cells as-is
                default:
                    outputString += row.join(delimiter) + "\n";
            }
        }
        return outputString;
    }
    // Handle text section
    else if (section.type === "text") {
        return outputString + section.content + "\n";
    }
    // Catch unrecognized section types (this shouldn't happen)
    else {
        console.log(`Unrecognized section type during output building: ${section.type}`);
        return "";
    }
}

/**
 * Create and display modal with final output
 * @param {*} formattedSections array of formatted output strings, ready to join with newline char
 * 
 * Features:
 * - Text Area with output
 * - Close Button
 * - Copy Button
 * ~ Copy DOB Button (Future)
 * ~ Copy Nickname Button (Future)
 * ~ Copy Maiden Name Button (Future)
 */
function displayOutput(metadata, formattedSections){

    // Extract fields from outputObject
    let maidenameField = metadata.maidenname;
    let nicknameField = metadata.nickname;
    let DOBfield = metadata.birthdate;
    let outputString = formattedSections.join("\n");

    // Create modal container for output
    const modal = document.createElement("div");

    modal.style = MODAL_STYLE;

    // Create text area for output
    const textArea = document.createElement("textarea");
    textArea.value = outputString;
    textArea.style = TEXTAREA_STYLE;

    // Create container for buttons
    const buttonContainer = document.createElement("div");
    buttonContainer.style = BUTTONCONTAINER_STYLE;


    // Create removal button
    const closeButton = document.createElement("button");
    closeButton.style = BUTTON_STYLE;
    closeButton.textContent = "Close";
    
    // Create Copy button
    const copyTextButton = createCopyButton("Copy Text", "Copied Text", textArea.value);

    // Create button to copy DOB field. This should always be present
    const birthdateButton = createCopyButton("Copy DOB", "Copied DOB", DOBfield);

    // Create button to copy Nickname field, if present
    const nicknameButton = createCopyButton("Copy Nickname", "Copied Nickname", nicknameField);

    // Create button to copy Nickname field, if present
    const maidennameButton = createCopyButton("Copy Maiden Name", "Copied Maiden Name", maidenameField);

    // Create overlay
    const overlay = document.createElement("div");
    overlay.style = OVERLAY_STYLE;

    // Close modal function
    function closeModal(){
        modal.remove();
        overlay.remove();
    }

    // Attach close events
    closeButton.onclick = closeModal;
    overlay.onclick = closeModal;
    document.addEventListener("keydown", function(event) {
        if (event.key === "Escape") {
            closeModal();
        }
    });

    // Append elements to parents (adding metadata buttons conditionally)
    if (DOBfield){
        buttonContainer.appendChild(birthdateButton);
    }
    if (nicknameField){
        buttonContainer.appendChild(nicknameButton);
    }
    if (maidenameField){
        buttonContainer.appendChild(maidennameButton);
    }
    buttonContainer.appendChild(copyTextButton);
    buttonContainer.appendChild(closeButton);

    modal.appendChild(textArea);
    modal.appendChild(buttonContainer);

    document.body.appendChild(modal);
    document.body.appendChild(overlay);

    // If enabled, auto-copy output text to clipboard and update styling accordingly
    if (autoCopy){
        console.log("Auto-copying output text to clipboard");
        textArea.select();
        document.execCommand("copy");//Using deprecated method, ensures this works without a user gesture. // TODO maybe use as fallback if navigator.clipboard fails?
        setTimeout(()=>{
            copyTextButton.style.background = "#90D0FF";
            copyTextButton.textContent = "Auto-Copied Text";
        }, 250);//Short delay so button turning blue gives a clearer impression of action
    }
}

/**
 * Common function for creation of copy buttons
 * @param {*} buttonText 
 * @param {*} clickedText 
 * @param {*} copyField 
 * @returns 
 */
function createCopyButton(buttonText, clickedText, copyField){
    //Create button, text fields
    const button = document.createElement("button");
    button.style = BUTTON_STYLE;

    button.textContent = buttonText;
    button.clickedText = clickedText;
    button.copyField = copyField;
    button.onclick = () => {
        button.textContent = button.clickedText;
        navigator.clipboard.writeText(button.copyField);
        button.style.background = "lightgreen";
    }
    return button;
}

// Execute main function
run();