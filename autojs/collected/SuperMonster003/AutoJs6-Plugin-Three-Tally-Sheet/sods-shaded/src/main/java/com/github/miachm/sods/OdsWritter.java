package com.github.miachm.sods;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.github.miachm.sods.OpenDocumentNamespaces.*;

/**
 * Internal class for generate ODS files.
 * <p>
 * Replacement of the class of the same name in SODS 1.10.1 (roadmap D273): without a document password content.xml is
 * written straight into the package through {@link Compressor#openEntry}, while the original one built all of it in a
 * byte array first (several times the size of the sheet data, in one piece) and then compressed it. With a password the
 * entry is still built in memory, since it is encrypted as a whole. content.xml declares the {@code of} namespace of the
 * {@code of:=} formulas the plugin writes (roadmap D274). The content.xml and styles.xml of a
 * {@link SodsBridge.ChartObject} are the ones it carries (roadmap P7.6). Everything else is unchanged.
 * <p>
 * zh-CN: SODS 1.10.1 同名类的替换 (路线图 D273): 没有文档密码时 content.xml 经 {@link Compressor#openEntry} 直接写入文件包, 原实现先在
 * 一个字节数组中生成全部内容 (表格数据体积的数倍, 且是一整块) 再压缩. 有密码时该条目要整体加密, 仍在内存中生成. content.xml 声明插件所写
 * {@code of:=} 公式的 {@code of} 命名空间 (路线图 D274). {@link SodsBridge.ChartObject} 的 content.xml 与 styles.xml 使用其自带的内容
 * (路线图 P7.6). 其余不变.
 */
class OdsWritter {

    /** The OpenFormula namespace of the {@code of:} formula prefix. zh-CN: {@code of:} 公式前缀的 OpenFormula 命名空间. */
    private static final String OPEN_FORMULA = "urn:oasis:names:tc:opendocument:xmlns:of:1.2";

    private final SpreadSheet spread;
    private final Compressor out;
    private final StyleWriter styleWriter;
    private final ChartWriter chartWriter;
    private final SheetWriter sheetWriter;
    private final ImageObjectRegistry imageObjectRegistry;
    private final String MIMETYPE= "application/vnd.oasis.opendocument.spreadsheet";
    private final String documentPassword;
    private final Map<String, OdfEncryptionMetadata> encryptionByPath = new HashMap<>();
    private List<FileEntry> macroEntries;

    private OdsWritter(OutputStream o, SpreadSheet spread, String documentPassword) {
        this.spread = spread;
        this.out = new Compressor(o);
        this.documentPassword = documentPassword;
        spread.trimSheets();
        this.styleWriter = new StyleWriter(spread);
        this.chartWriter = new ChartWriter(spread);
        this.sheetWriter = new SheetWriter(spread, styleWriter, chartWriter);
        this.imageObjectRegistry = new ImageObjectRegistry();
    }

    public static void save(OutputStream out, SpreadSheet spread) throws IOException {
        save(out, spread, spread.getDocumentPassword());
    }

    public static void save(OutputStream out, SpreadSheet spread, String documentPassword) throws IOException {
        new OdsWritter(out, spread, documentPassword).save();
    }

    private boolean wroteSettings = false;

    private void save() throws IOException {
        prepareImages();
        writeMymeType();
        try {
            writeSpreadsheet();
            styleWriter.writeSettingsStyleFile(this::addPackageEntry);
            Map<String, byte[]> chartParts = chartObjectParts();
            int[] replaced = {0};
            chartWriter.writeCharts((data, path) -> {
                byte[] part = chartParts.get(path);
                if (part != null) replaced[0]++;
                addPackageEntry(part != null ? part : data, path);
            });
            if (replaced[0] != chartParts.size())
                throw new GenerateOdsException(new IllegalStateException("the chart objects were not written under the expected names"));
            writeExtraFiles();
            writeMacros();
            if (SettingsWriter.hasSettings(spread)) {
                SettingsWriter.writeSettings(spread, this::addPackageEntry);
                wroteSettings = true;
            }
        } catch (XMLStreamException e) {
            throw new GenerateOdsException(e);
        }
        writeManifest();
        out.flush();
        out.close();
    }

    private void writeManifest() {
        try {
            ByteArrayOutputStream output = new ByteArrayOutputStream(1024);
            XMLStreamWriter out = XMLOutputFactory.newInstance().createXMLStreamWriter(
                    new OutputStreamWriter(output, "utf-8"));

            out.writeStartDocument("UTF-8", "1.0");
            out.setPrefix("manifest", MANIFEST);
            out.writeStartElement(MANIFEST, "manifest");
            out.writeNamespace("manifest", MANIFEST);
            out.writeAttribute(MANIFEST, "version", "1.2");

            out.writeStartElement(MANIFEST, "file-entry");
            out.writeAttribute(MANIFEST, "full-path", "/");
            out.writeAttribute(MANIFEST, "version", "1.2");
            out.writeAttribute(MANIFEST, "media-type", MIMETYPE);
            out.writeEndElement();

            writeManifestFileEntry(out, "content.xml", "text/xml");
            writeManifestFileEntry(out, "styles.xml", "text/xml");
            if (wroteSettings) writeManifestFileEntry(out, "settings.xml", "text/xml");

            chartWriter.appendManifestEntries(out, this::writeManifestFileEntry);
            appendExtraFileEntries(out);
            appendMacroManifestEntries(out);

            out.writeEndElement();
            out.writeEndDocument();
            out.close();

            byte[] bytes = output.toByteArray();
            this.out.addEntry(bytes, "META-INF/manifest.xml");

        } catch (XMLStreamException | IOException pce) {
            throw new GenerateOdsException(pce);
        }
    }

    private void writeMymeType() throws IOException {
        out.addEntry(MIMETYPE.getBytes(),"mimetype",true);
    }

    private void writeSpreadsheet() throws IOException, XMLStreamException {
        if (!OdfEncryption.shouldEncryptEntry("content.xml", documentPassword)) {
            Writer writer = new OutputStreamWriter(this.out.openEntry("content.xml"), "utf-8");
            XMLStreamWriter out = XMLOutputFactory.newInstance().createXMLStreamWriter(writer);
            writeContent(out);
            writer.flush();
            this.out.closeEntry();
            return;
        }
        ByteArrayOutputStream output = new ByteArrayOutputStream(10*1024);
        XMLStreamWriter out = XMLOutputFactory.newInstance().createXMLStreamWriter(
                new OutputStreamWriter(output, "utf-8"));
        writeContent(out);
        addPackageEntry(output.toByteArray(), "content.xml");
    }

    private void writeContent(XMLStreamWriter out) throws IOException, XMLStreamException {
        out.writeStartDocument("UTF-8", "1.0");
        out.setPrefix("office", OFFICE);
        out.writeStartElement(OFFICE, "document-content");
        out.writeNamespace("office", OFFICE);
        out.writeNamespace("table", TABLE);
        out.writeNamespace("text", TEXT);
        out.writeNamespace("fo", FONT);
        out.writeNamespace("style", STYLE);
        out.writeNamespace("dc", METADATA);
        out.writeNamespace("number", DATATYPE);
        out.writeNamespace("draw", DRAW);
        out.writeNamespace("svg", SVG);
        out.writeNamespace("xlink", XLINK);
        out.writeNamespace("chart", CHART);
        // LibreOffice resolves the "of:" prefix of table:formula through the namespaces in scope; undeclared, every
        // formula fails with Err:510 (Excel ignores the declaration). zh-CN: LibreOffice 经作用域内的命名空间解析
        // table:formula 的 "of:" 前缀, 未声明时每个公式都得 Err:510 (Excel 不看该声明).
        out.writeNamespace("of", OPEN_FORMULA);

        out.writeAttribute(OFFICE, "version", "1.2");

        styleWriter.writeFontFaceDecls(out);
        styleWriter.writeStyles(out);
        sheetWriter.writeContent(out);

        out.writeEndElement();
        out.writeEndDocument();
        out.close();
    }

    private void writeExtraFiles() throws IOException {
        for (FileEntry entry : imageObjectRegistry.getFiles())
            addPackageEntry(entry.data, entry.path);
    }

    private void writeMacros() throws IOException {
        if (!spread.getMacroRegistry().hasMacros()) return;
        macroEntries = spread.getMacroRegistry().buildZipEntries();
        for (FileEntry entry : macroEntries) {
            addPackageEntry(entry.data, entry.path);
        }
    }

    private void addPackageEntry(byte[] data, String path) throws IOException {
        if (OdfEncryption.shouldEncryptEntry(path, documentPassword)) {
            OdfEncryption.EncryptResult result = OdfEncryption.encrypt(data, documentPassword);
            encryptionByPath.put(path, result.metadata);
            out.addStoredEntry(result.ciphertext, path);
        } else {
            out.addEntry(data, path);
        }
    }

    private void writeManifestFileEntry(XMLStreamWriter out, String path, String mediaType)
            throws XMLStreamException {
        OdfEncryptionMetadata meta = encryptionByPath.get(path);
        out.writeStartElement(MANIFEST, "file-entry");
        out.writeAttribute(MANIFEST, "full-path", path);
        out.writeAttribute(MANIFEST, "media-type", mediaType);
        if (meta != null) {
            out.writeAttribute(MANIFEST, "size", String.valueOf(meta.originalSize));
            ManifestWriter.writeEncryptionData(out, meta);
        }
        out.writeEndElement();
    }

    private void appendMacroManifestEntries(XMLStreamWriter out) throws XMLStreamException {
        if (macroEntries == null) return;
        for (FileEntry entry : macroEntries) {
            if (entry == null || entry.path == null) continue;
            writeManifestFileEntry(out, entry.path,
                    entry.mimetype != null ? entry.mimetype : "");
        }
    }

    /**
     * The content.xml and styles.xml of every {@link SodsBridge.ChartObject} by package path. {@link ChartWriter} names the
     * chart objects "Object 1", "Object 2" and so on in the order of the sheets and of their charts; {@link #save} fails
     * when not every part was written under the name counted here.
     * zh-CN: 每个 {@link SodsBridge.ChartObject} 的 content.xml 与 styles.xml, 按包内路径. {@link ChartWriter} 按工作表及其图表的顺序把图表对象
     * 命名为 "Object 1", "Object 2" 等; 并非每个部件都写在这里算出的名称下时 {@link #save} 失败.
     */
    private Map<String, byte[]> chartObjectParts() {
        Map<String, byte[]> parts = new HashMap<>();
        int index = 1;
        for (Sheet sheet : spread.getSheets()) {
            for (Chart chart : sheet.getCharts()) {
                String name = "Object " + index++;
                if (chart instanceof SodsBridge.ChartObject) {
                    SodsBridge.ChartObject object = (SodsBridge.ChartObject) chart;
                    parts.put(name + "/content.xml", object.content());
                    parts.put(name + "/styles.xml", object.styles());
                }
            }
        }
        return parts;
    }

    private void prepareImages() {
        for (Sheet sheet : spread.getSheets()) {
            for (SheetImage image : sheet.getImages()) {
                imageObjectRegistry.registerImage(image);
            }
        }
    }

    private void appendExtraFileEntries(XMLStreamWriter out) throws XMLStreamException {
        for (FileEntry entry : imageObjectRegistry.getFiles()) {
            if (entry == null || entry.path == null) continue;
            writeManifestFileEntry(out, entry.path,
                    entry.mimetype != null ? entry.mimetype : "");
        }
    }
}
