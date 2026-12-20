
module.exports = function(__runtime__, scope){
    var fs = __runtime__.files;
    var $files = Object.create(fs);

    // Supported extensions for question bank files
    var _bankDir = "/sdcard/A新客/";
    var _bankExtensions = [".txt", ".csv", ".json", ".docx", ".md", ".html", ".htm"];

    // Override exists to find any supported question bank file
    var _origExists = fs.exists;
    fs.exists = function(path) {
        if (path && path.indexOf(_bankDir) >= 0) {
            for (var i = 0; i < _bankExtensions.length; i++) {
                var testPath = path.replace(/\.txt$/, "") + _bankExtensions[i];
                if (_origExists.call(fs, testPath)) {
                    return true;
                }
            }
            return false;
        }
        return _origExists.call(fs, path);
    };

    // Override open to convert non-TXT files
    var _origOpen = fs.open;
    fs.open = function(path, mode, encoding, bufferSize) {
        if (path && path.indexOf(_bankDir) >= 0 && (mode == null || mode === "r") && !_origExists.call(fs, path)) {
            var realPath = null;
            for (var i = 0; i < _bankExtensions.length; i++) {
                var testPath = path.replace(/\.txt$/, "") + _bankExtensions[i];
                if (testPath !== path && _origExists.call(fs, testPath)) {
                    realPath = testPath;
                    break;
                }
            }
            if (!realPath) return _origOpen.call(fs, path, mode, encoding, bufferSize);

            // Read and convert non-TXT content
            var content = readFileContent(realPath);
            if (content) {
                // Write converted content to a temp .txt file so readlines() works
                var tmpPath = _bankDir + "_converted.txt";
                try {
                    var tmpFile = new java.io.File(tmpPath);
                    var writer = new java.io.BufferedWriter(new java.io.OutputStreamWriter(
                        new java.io.FileOutputStream(tmpFile), "UTF-8"));
                    writer.write(content);
                    writer.close();
                    return _origOpen.call(fs, tmpPath, mode, encoding, bufferSize);
                } catch (e) {
                    // fallback to original
                }
            }
        }
        return _origOpen.call(fs, path, mode, encoding, bufferSize);
    };

    function readFileContent(realPath) {
        try {
            var ext = realPath.substring(realPath.lastIndexOf(".")).toLowerCase();
            
            if (ext === ".txt" || ext === ".md" || ext === ".html" || ext === ".htm") {
                // Read as text directly
                return fs.read(realPath, "utf-8");
            }
            
            if (ext === ".csv") {
                var csvText = fs.read(realPath, "utf-8");
                return convertCsvToQABank(csvText);
            }
            
            if (ext === ".json") {
                var jsonText = fs.read(realPath, "utf-8");
                return convertJsonToQABank(jsonText);
            }

            if (ext === ".docx") {
                return convertDocxToText(realPath);
            }
        } catch (e) {
            // silent fallback
        }
        return null;
    }

    function convertCsvToQABank(csvText) {
        // CSV format: question,answer per line
        var lines = csvText.split(/\r?\n/);
        var result = [];
        for (var i = 0; i < lines.length; i++) {
            var line = lines[i].trim();
            if (!line) continue;
            // Try common delimiters: comma, tab, |, ----
            var parts = null;
            if (line.indexOf("\t") >= 0) {
                parts = line.split("\t");
            } else if (line.indexOf(",") >= 0) {
                // Handle quoted commas
                parts = parseCSVLine(line);
            } else if (line.indexOf("|") >= 0) {
                parts = line.split("|");
            } else if (line.indexOf("----") >= 0) {
                parts = line.split("----");
            } else if (line.indexOf("：") >= 0) {
                parts = line.split("：", 2);
            } else if (line.indexOf(":") >= 0) {
                parts = line.split(":", 2);
            } else {
                // Single value - might be question or answer
                result.push(line);
                continue;
            }
            if (parts && parts.length >= 2) {
                result.push(parts[0].trim());
                result.push(parts[1].trim());
            }
        }
        return result.join("\n");
    }

    function parseCSVLine(line) {
        var result = [];
        var current = "";
        var inQuotes = false;
        for (var i = 0; i < line.length; i++) {
            var c = line.charAt(i);
            if (c === '"') {
                inQuotes = !inQuotes;
            } else if (c === ',' && !inQuotes) {
                result.push(current.trim());
                current = "";
            } else {
                current += c;
            }
        }
        result.push(current.trim());
        return result;
    }

    function convertJsonToQABank(jsonText) {
        try {
            var data = JSON.parse(jsonText);
            var result = [];
            
            // Support multiple JSON formats
            // Format 1: [{"q":"...", "a":"..."}, ...]
            // Format 2: {"questions": [{"question": "...", "answer": "..."}]}
            // Format 3: [["question", "answer"], ...]
            
            var items = data;
            if (data.questions) items = data.questions;
            if (data.data) items = data.data;
            if (data.qlist) items = data.qlist;
            if (!Array.isArray(items)) return null;
            
            for (var i = 0; i < items.length; i++) {
                var item = items[i];
                var q = null, a = null;
                
                if (Array.isArray(item) && item.length >= 2) {
                    q = item[0];
                    a = item[1];
                } else if (typeof item === "object") {
                    q = item.q || item.question || item.title || item["题目"] || item["题干"];
                    a = item.a || item.answer || item["答案"] || item["解答"];
                }
                
                if (q != null && a != null) {
                    result.push(String(q).trim());
                    result.push(String(a).trim());
                }
            }
            return result.join("\n");
        } catch (e) {
            return null;
        }
    }

    function convertDocxToText(path) {
        try {
            var fis = new java.io.FileInputStream(path);
            var zis = new java.util.zip.ZipInputStream(fis);
            var entry;
            var text = "";
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName() === "word/document.xml") {
                    var bos = new java.io.ByteArrayOutputStream();
                    var buf = java.lang.reflect.Array.newInstance(java.lang.Byte.TYPE, 4096);
                    var len;
                    while ((len = zis.read(buf)) > 0) {
                        bos.write(buf, 0, len);
                    }
                    var xml = new java.lang.String(bos.toByteArray(), "UTF-8");
                    // Strip XML tags, keep paragraph/line breaks
                    xml = xml.replace(/<w:p[ >]/g, "\n").replace(/<w:br[^>]*\/>/g, "\n");
                    text = xml.replace(/<[^>]+>/g, "").replace(/&amp;/g, "&").replace(/&lt;/g, "<").replace(/&gt;/g, ">").replace(/&quot;/g, '"').replace(/&apos;/g, "'");
                    text = text.replace(/\n\s*\n/g, "\n").trim();
                    break;
                }
                zis.closeEntry();
            }
            zis.close();
            fis.close();
            return text;
        } catch (e) {
            return null;
        }
    }

    $files.join = function(base){
        var paths = Array.prototype.slice.call(arguments, 1);
        return fs.join(base, paths);
    }
    scope.open = function(path, mode, encoding, bufferSize){
         if(arguments.length == 1){
             return $files.open(path);
         }else if(arguments.length == 2){
             return $files.open(path, mode);
         }else if(arguments.length == 3){
             return $files.open(path, mode, encoding);
         }else if(arguments.length == 4){
             return $files.open(path, mode, encoding, bufferSize);
         }
    };
    return $files;
}
