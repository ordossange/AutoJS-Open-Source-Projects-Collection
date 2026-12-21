let secret = "ODFoeTA5U01OWjJVV0tNU0F1VDFGMUpTMWtSUm9WSlkxZFBRS0h3dkNmd21jbkFuY2tucFJBTm1hZnRTUWNwX2hsbXVLS0NKRkN4dDBJTkZBNUJBMTFfdGFwX2J1aHRpZw==";
let decoded = Buffer.from(secret, 'base64').toString('utf-8');
let final = decoded.split("").reverse().join("");
console.log("Original Token: " + "github_pat_REDACTED");
console.log("Decoded Token:  " + final);
console.log("Match: " + (final === "github_pat_REDACTED"));
