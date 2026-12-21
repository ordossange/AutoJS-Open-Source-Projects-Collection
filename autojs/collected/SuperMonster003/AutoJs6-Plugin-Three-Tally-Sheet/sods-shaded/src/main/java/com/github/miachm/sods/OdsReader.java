package com.github.miachm.sods;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Map;

/**
 * Replacement of the SODS 1.10.1 class of the same name (roadmap D244, Q146 (a)).
 * <p>
 * The original reader parsed the package entries in their zip order, so a {@code settings.xml} placed before
 * {@code content.xml} (as LibreOffice writes it when it converts a file) found no sheets and its freeze panes were
 * dropped. This version keeps {@code settings.xml} until the other entries are parsed, and takes images from any
 * folder by their extension (Excel writes them to {@code media/}, the original only read {@code Pictures/}), and reads
 * the body of a {@code content.xml} without {@code office:automatic-styles} (the original read no sheet of it, roadmap
 * Q216 (a)); everything else is unchanged.
 * Classes of the sods-shaded project precede the SODS jar in the shaded jar, so this class replaces the original one.
 * <p>
 * zh-CN: SODS 1.10.1 同名类的替换 (路线图 D244, Q146 (a)). 原读取器按 zip 顺序解析包内条目, {@code settings.xml}
 * 排在 {@code content.xml} 之前时 (LibreOffice 转换文件时就这样写) 找不到工作表, 冻结窗格随之丢失.
 * 本版本把 {@code settings.xml} 留到其他条目解析完再处理, 并按扩展名从任何目录读取图片 (Excel 写在 {@code media/},
 * 原实现只读 {@code Pictures/}), 并读取没有 {@code office:automatic-styles} 的 {@code content.xml} 的正文 (原实现读不出其中的
 * 工作表, 路线图 Q216 (a)), 其余不变. sods-shaded 工程自身的类在合并 jar 中先于 SODS jar,
 * 因此本类取代原类.
 */
class OdsReader {
    private static final String CORRECT_MIMETYPE = "application/vnd.oasis.opendocument.spreadsheet";
    private static final Locale defaultLocal = Locale.US;
    private final XmlReader reader = new XmlReaderEventImpl();
    private final ChartParser chartParser;
    private final SpreadSheet spread;
    private final StylesParser stylesParser;
    private final SpreadsheetParser spreadsheetParser;
    private final OdsOptionParameters options;
    private final ChartObjectRegistry chartObjectRegistry;
    private final ImageObjectRegistry imageObjectRegistry;
    private final String sourceDescription;
    private final File sourceFile;
    private final InputStream sourceStream;

    private OdsReader(InputStream in, SpreadSheet spread, OdsOptionParameters options) {
        this.spread = spread;
        this.options = options;
        this.chartObjectRegistry = new ChartObjectRegistry();
        this.imageObjectRegistry = new ImageObjectRegistry();
        this.stylesParser = new StylesParser(options);
        this.spreadsheetParser = new SpreadsheetParser(stylesParser, spread, options, chartObjectRegistry,
                imageObjectRegistry);
        this.chartParser = new ChartParser(stylesParser, spread, options, chartObjectRegistry);
        this.sourceDescription = "InputStream(" + in.getClass().getName() + ")";
        this.sourceFile = null;
        this.sourceStream = in;
    }

    private OdsReader(File file, SpreadSheet spread, OdsOptionParameters options) throws IOException {
        this.spread = spread;
        this.options = options;
        this.chartObjectRegistry = new ChartObjectRegistry();
        this.imageObjectRegistry = new ImageObjectRegistry();
        this.stylesParser = new StylesParser(options);
        this.spreadsheetParser = new SpreadsheetParser(stylesParser, spread, options, chartObjectRegistry,
                imageObjectRegistry);
        this.chartParser = new ChartParser(stylesParser, spread, options, chartObjectRegistry);
        this.sourceDescription = "File(" + file.getPath() + ")";
        this.sourceFile = file;
        this.sourceStream = null;
    }

    static void load(InputStream in, SpreadSheet spread) throws IOException {
        OdsReader reader = new OdsReader(in, spread, new OdsOptionParameters());
        reader.load();
    }

    static void load(InputStream in, SpreadSheet spread, OdsOptionParameters options) throws IOException {
        OdsReader reader = new OdsReader(in, spread, options);
        reader.load();
    }

    static void load(File file, SpreadSheet spread) throws IOException {
        OdsReader reader = new OdsReader(file, spread, new OdsOptionParameters());
        reader.load();
    }

    static void load(File file, SpreadSheet spread, OdsOptionParameters options) throws IOException {
        OdsReader reader = new OdsReader(file, spread, options);
        reader.load();
    }

    private void load() throws IOException {
        long startNs = System.nanoTime();
        options.getLogger().fine("Loading spreadsheet from " + sourceDescription);
        options.getLogger().fine("Load options - styles=" + options.isLoadStyles()
                + ", images=" + options.isLoadImages()
                + ", graphs=" + options.isLoadGraphs()
                + ", macros=" + options.isLoadMacros()
                + ", sheetNumbers=" + options.getSheetNumbers()
                + ", passwordPassed=" + (options.getPassword() != null ));

        Map<String, byte[]> entries = sourceFile != null
                ? ZipPackageReader.readAll(sourceFile)
                : ZipPackageReader.readAll(sourceStream);

        byte[] manifestBytes = entries.get("META-INF/manifest.xml");
        ManifestParser manifest = ManifestParser.parse(manifestBytes);
        if (manifest.hasEncryptedEntries()) {
            options.getLogger().fine("Encrypted entries");
            String password = options.getPassword();
            if (password == null || password.isEmpty()) {
                options.getLogger().severe("No password provided");
                throw new WrongPasswordException("Document is password protected");
            }
            if (manifest.hasEncryptedPackage()) {
                options.getLogger().fine("Encrypted Package");
                byte[] encryptedPackage = entries.get("encrypted-package");
                if (encryptedPackage == null) {
                    options.getLogger().severe("Encrypted package not found");
                    throw new NotAnOdsException("Encrypted package entry not found");
                }
                entries = ZipPackageReader.readAll(new ByteArrayInputStream(
                        OdfEncryption.decryptEncryptedPackage(encryptedPackage,
                                manifest.getEncryptedPackageMetadata(), password)));
                manifestBytes = entries.get("META-INF/manifest.xml");
                manifest = ManifestParser.parse(manifestBytes);
            }
        }

        // Validate mimetype before parsing any XML to avoid mutating spread with invalid data
        options.getLogger().finer("Loading mimetype...");
        checkMimeType(entries.get("mimetype"));
        options.getLogger().fine("Mimetype verified");

        // settings.xml may precede content.xml in the package (LibreOffice writes it first when it converts a
        // file); it is parsed after the loop so that the sheets its views refer to exist.
        byte[] settings = null;
        for (Map.Entry<String, byte[]> entry : entries.entrySet()) {
            String path = entry.getKey();
            byte[] data = entry.getValue();
            options.getLogger().config("Parsing entry: " + path);

            if (path.equals("mimetype")) continue;

            if (manifest.isEncrypted(path)) {
                OdfEncryptionMetadata meta = manifest.get(path);
                data = OdfEncryption.decrypt(data, meta, options.getPassword());
            }

            if (path.startsWith("Basic/")) {
                if (options.isLoadMacros()) {
                    options.getLogger().finer("Loading macro entry: " + path);
                    spread.getMacroRegistry().readEntry(path, new ByteArrayInputStream(data));
                }
            } else if (path.equals("settings.xml")) {
                settings = data;
            } else if (path.endsWith(".xml")) {
                options.getLogger().info("Parsing XML entry: " + path);
                processContent(path, data);
            } else if (path.startsWith("Pictures/") || isImagePath(path)) {
                // Excel writes the pictures of an ods to media/, so images are taken from any folder by their extension.
                if (options.isLoadImages() && data != null && data.length > 0) {
                    imageObjectRegistry.registerFile(path, guessImageMimeType(path), data);
                } else if (!options.isLoadImages()) {
                    options.getLogger().warning("Skipping image entry (load images disabled): " + path);
                }
            }
        }

        if (settings != null) {
            options.getLogger().info("Parsing XML entry: settings.xml");
            processContent("settings.xml", settings);
        }

        spread.trimSheets();
        options.getLogger().info("Spreadsheet loaded, " + spread.getNumSheets() + " sheet(s)");
        long elapsedMs = (System.nanoTime() - startNs) / 1000000;
        options.getLogger().fine("Spreadsheet load completed in " + elapsedMs + " ms");
    }

    /** Whether {@code path} names an image by its extension, whatever folder it is in. */
    private static boolean isImagePath(String path) {
        String lower = path.toLowerCase(java.util.Locale.ROOT);
        for (String extension : IMAGE_EXTENSIONS) {
            if (lower.endsWith(extension)) return true;
        }
        return false;
    }

    private static final String[] IMAGE_EXTENSIONS = {
            ".png", ".jpg", ".jpeg", ".gif", ".bmp", ".svg", ".wmf", ".emf", ".tif", ".tiff", ".webp", ".svm"
    };

    private void checkMimeType(byte[] buff) throws IOException {
        if (buff == null || buff.length < CORRECT_MIMETYPE.getBytes().length) {
            throw new NotAnOdsException("This file doesn't look like an ODS file");
        }
        String mimetype = new String(buff, 0, CORRECT_MIMETYPE.length());
        options.getLogger().finer("Mimetype read: " + mimetype);
        if (!mimetype.equals(CORRECT_MIMETYPE)) {
            options.getLogger().severe("Invalid mimetype: " + mimetype);
            throw new NotAnOdsException("This file doesn't look like an ODS file. Mimetype: " + mimetype);
        }
    }

    private void processContent(String entryName, byte[] data) throws IOException {
        options.getLogger().info("Processing content entry: " + entryName);
        XmlReaderInstance instance = reader.load(new ByteArrayInputStream(data));
        if (instance == null) {
            options.getLogger().warning("Skipping empty XML entry: " + entryName);
            return;
        }

        if ("settings.xml".equals(entryName)) {
            new SettingsParser(spread).parseSettings(instance);
            reader.close();
            return;
        }

        // The style section is optional: looking for it alone read past office:body to the end of a content.xml that
        // has none, which then gave no sheet (roadmap Q216 (a)). So office:body ends the search for it.
        // zh-CN: 样式部分是可选的: 只查找它时, 对没有样式部分的 content.xml 会越过 office:body 读到末尾, 结果没有工作表
        // (路线图 Q216 (a)). 因此遇到 office:body 时停止查找样式部分.
        XmlReaderInstance contentInstance = null;
        if (options.isLoadStyles()) {
            options.getLogger().finer("Loading styles from: " + entryName);
            XmlReaderInstance stylesInstance = instance.nextElement("office:automatic-styles", "office:styles", "office:body");
            if (stylesInstance != null && stylesInstance.getTag().equals("office:body")) {
                options.getLogger().fine("No styles before the office body in: " + entryName);
                contentInstance = stylesInstance;
            } else {
                stylesParser.parseStyles(stylesInstance);
                options.getLogger().fine("Styles loaded");
            }
        } else {
            options.getLogger().warning("Skipping styles (load styles disabled): " + entryName);
        }

        if (contentInstance == null) contentInstance = instance.nextElement("office:body");

        if (contentInstance != null) {
            options.getLogger().finer("Parsing office body: " + entryName);
            XmlReaderInstance spreadsheetInstance = contentInstance.nextElement("office:spreadsheet", "office:chart");
            if (spreadsheetInstance != null) {
                if (spreadsheetInstance.getTag().equals("office:chart")) {
                    if (options.isLoadGraphs()) {
                        options.getLogger().finer("Parsing chart content from: " + entryName);
                        chartParser.parseContent(spreadsheetInstance, entryName);
                    } else {
                        options.getLogger().warning("Skipping charts (load graphs disabled): " + entryName);
                    }
                } else {
                    options.getLogger().finer("Parsing spreadsheet content from: " + entryName);
                    spreadsheetParser.parseContent(contentInstance);
                }
            } else {
                options.getLogger().warning("No spreadsheet content found in: " + entryName);
            }
        } else {
            options.getLogger().warning("No office body found in: " + entryName);
        }

        reader.close();
    }

    private String guessImageMimeType(String path) {
        if (path == null) return null;
        String lower = path.toLowerCase(Locale.US);
        if (lower.endsWith(".png")) return "image/png";
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) return "image/jpeg";
        if (lower.endsWith(".gif")) return "image/gif";
        if (lower.endsWith(".bmp")) return "image/bmp";
        if (lower.endsWith(".svg")) return "image/svg+xml";
        return null;
    }
}
