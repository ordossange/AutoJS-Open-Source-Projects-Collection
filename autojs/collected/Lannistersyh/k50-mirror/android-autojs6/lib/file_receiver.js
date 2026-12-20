/**
 * Streaming file receiver saving incoming Mac files to /sdcard/Download/K50Mirror/.
 */
(function (root) {
  var File = java.io.File;
  var FileOutputStream = java.io.FileOutputStream;
  var Environment = android.os.Environment;
  var MediaScannerConnection = android.media.MediaScannerConnection;

  function sanitizeFilename(name) {
    var base = String(name || "file.bin").replace(/[\/\\:*?"<>|\x00-\x1f]/g, "_");
    if (!base || base === "." || base === "..") base = "file.bin";
    return base.slice(0, 140);
  }

  function createFileReceiver() {
    var current = null;

    function getDownloadDir() {
      var dl = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
      var dir = new File(dl, "K50Mirror");
      if (!dir.exists()) dir.mkdirs();
      return dir;
    }

    function uniqueTargetFile(dir, name) {
      var target = new File(dir, name);
      if (!target.exists()) return target;
      var dot = name.lastIndexOf(".");
      var stem = dot > 0 ? name.slice(0, dot) : name;
      var ext = dot > 0 ? name.slice(dot) : "";
      for (var i = 1; i < 1000; i++) {
        var candidate = new File(dir, stem + "_" + i + ext);
        if (!candidate.exists()) return candidate;
      }
      return new File(dir, stem + "_" + Date.now() + ext);
    }

    function abort() {
      if (current && current.fos) {
        try { current.fos.close(); } catch (e) {}
      }
      if (current && current.file && current.file.exists()) {
        try { current.file.delete(); } catch (e2) {}
      }
      current = null;
    }

    function start(meta) {
      abort();
      var safeName = sanitizeFilename(meta && meta.name);
      var dir = getDownloadDir();
      var file = uniqueTargetFile(dir, safeName);
      var fos = new FileOutputStream(file);
      current = {
        id: meta && meta.id ? String(meta.id) : String(Date.now()),
        name: String(file.getName()),
        path: String(file.getAbsolutePath()),
        expectedSize: Number(meta && meta.size) || 0,
        received: 0,
        file: file,
        fos: fos
      };
      return { ok: true, name: current.name, path: current.path };
    }

    function writeChunk(bytes) {
      if (!current || !current.fos) {
        throw new Error("No active file upload");
      }
      if (bytes && bytes.length > 0) {
        current.fos.write(bytes, 0, bytes.length);
        current.received += bytes.length;
      }
    }

    function finish() {
      if (!current) {
        return { ok: false, error: "No active file upload" };
      }
      var info = current;
      current = null;
      try {
        info.fos.flush();
        info.fos.close();
      } catch (e) {}

      try {
        MediaScannerConnection.scanFile(context, [info.path], null, null);
      } catch (e2) {}

      return {
        ok: true,
        id: info.id,
        name: info.name,
        path: info.path,
        received: info.received
      };
    }

    return {
      start: start,
      writeChunk: writeChunk,
      finish: finish,
      abort: abort
    };
  }

  if (typeof module !== "undefined" && module.exports) {
    module.exports = { createFileReceiver: createFileReceiver };
  } else {
    root.K50FileReceiver = { createFileReceiver: createFileReceiver };
  }
})(typeof global !== "undefined" ? global : this);
