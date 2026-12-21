"""LibreOffice worker of .python/office_check.py (roadmap D242, D256, P6.4).

Runs under the Python that ships with LibreOffice (`<install>/program/python.exe`, which has the `uno` module), never under
the system Python. office_check.py writes a job file and runs `python.exe office_check_lo.py <job.json> <result.json>`.
The worker starts its own headless soffice with a throwaway user profile (so it never touches the maintainer's profile or
a running LibreOffice), connects over a named pipe, runs the jobs and writes one JSON result per job.

Jobs (`op`): `version`; `fixtures` (build the LibreOffice flavour of the fixtures from the spec of office_check.py);
`inspect` (open a file hidden, record interaction requests such as repair or warning prompts, read cells, sheets, charts
and pictures); `convert` (store as pdf / csv / xlsx / ods).

zh-CN: .python/office_check.py 的 LibreOffice 工作脚本 (路线图 D242, D256, P6.4). 由 LibreOffice 自带的 Python (`<安装目录>/program/
python.exe`, 带 `uno` 模块) 运行, 不用系统 Python. office_check.py 写出任务文件后运行 `python.exe office_check_lo.py <job.json>
<result.json>`. 本脚本用一次性的用户配置目录自行启动无界面的 soffice (不碰维护者的配置, 也不碰正在运行的 LibreOffice), 经命名管道
连接, 执行任务, 每个任务写一条 JSON 结果. 任务 (`op`): `version`; `fixtures` (按 office_check.py 的规格生成 LibreOffice 口味的夹具);
`inspect` (隐藏打开文件, 记录修复或警告等交互请求, 读取单元格, 工作表, 图表与图片); `convert` (另存为 pdf / csv / xlsx / ods).
"""

import datetime
import json
import os
import shutil
import subprocess
import sys
import tempfile
import time
import traceback

import uno
import unohelper
from com.sun.star.awt import Point, Rectangle, Size
from com.sun.star.beans import PropertyValue
from com.sun.star.lang import Locale
from com.sun.star.table import BorderLine2, CellAddress
from com.sun.star.task import XInteractionHandler

FILTERS = {
    "ods": "calc8",
    "xlsx": "Calc MS Excel 2007 XML",
    "pdf": "calc_pdf_Export",
    "csv": "Text - txt - csv (StarCalc)",
}
# Comma, double quote, UTF-8 (76), first line 1, cell format standard, quote all text off, detect special numbers on,
# save as shown on, export formulas off, remove spaces off, then -1: every sheet into its own file (name-Sheet.csv).
# zh-CN: 逗号, 双引号, UTF-8 (76), 首行 1, 标准单元格格式, 不给所有文本加引号, 识别特殊数字, 按显示内容保存, 不导出公式, 不去空格,
# 最后 -1: 每个 sheet 各存一个文件 (名称-Sheet.csv).
CSV_OPTIONS = "44,34,76,1,,0,false,true,true,false,false,-1"

# ODF versions of org.openoffice.Office.Common/Save/ODF/DefaultVersion (SvtSaveOptions::ODFDefaultVersion).
# zh-CN: org.openoffice.Office.Common/Save/ODF/DefaultVersion 的 ODF 版本取值 (SvtSaveOptions::ODFDefaultVersion).
ODF_VERSIONS = {"1.1": 2, "1.2": 4, "1.2-extended": 9, "1.3": 10, "1.3-extended": 11, "1.4": 12, "1.4-extended": 13, "latest": 3}

EPOCH = datetime.date(1899, 12, 30)


def pv(name, value):
    prop = PropertyValue()
    prop.Name = name
    prop.Value = value
    return prop


def rgb(text):
    return int(text.lstrip("#"), 16)


class Handler(unohelper.Base, XInteractionHandler):
    """Records every interaction request (repair question, load warning, password prompt) and declines it."""

    def __init__(self):
        self.requests = []

    def handle(self, request):
        detail = request.getRequest()
        name = getattr(detail, "typeName", None) or type(detail).__name__
        message = getattr(detail, "Message", "") or ""
        self.requests.append((name + (": " + message if message else ""))[:300])
        chosen = None
        for preferred in ("com.sun.star.task.XInteractionAbort", "com.sun.star.task.XInteractionDisapprove"):
            for continuation in request.getContinuations():
                try:
                    if continuation.queryInterface(uno.getTypeByName(preferred)):
                        chosen = continuation
                        break
                except Exception:
                    continue
            if chosen is not None:
                break
        (chosen or request.getContinuations()[0]).select()


class Office:
    def __init__(self, soffice):
        self.profile = tempfile.mkdtemp(prefix="tally-office-check-lo-")
        self.pipe = "tally_office_check_%d" % os.getpid()
        self.process = subprocess.Popen(
            [soffice, "--headless", "--invisible", "--nologo", "--norestore", "--nodefault", "--nolockcheck",
             "-env:UserInstallation=" + uno.systemPathToFileUrl(self.profile),
             "--accept=pipe,name=%s;urp;StarOffice.ComponentContext" % self.pipe],
            stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
        local = uno.getComponentContext()
        resolver = local.ServiceManager.createInstanceWithContext("com.sun.star.bridge.UnoUrlResolver", local)
        deadline = time.time() + 90
        while True:
            try:
                self.ctx = resolver.resolve("uno:pipe,name=%s;urp;StarOffice.ComponentContext" % self.pipe)
                break
            except Exception:
                if time.time() > deadline or self.process.poll() is not None:
                    raise RuntimeError("soffice did not accept the connection")
                time.sleep(0.5)
        self.smgr = self.ctx.ServiceManager
        self.desktop = self.smgr.createInstanceWithContext("com.sun.star.frame.Desktop", self.ctx)
        self.config = self.smgr.createInstanceWithContext("com.sun.star.configuration.ConfigurationProvider", self.ctx)

    def setting(self, path, name, value=None):
        access = "com.sun.star.configuration.Configuration" + ("Update" if value is not None else "") + "Access"
        node = self.config.createInstanceWithArguments(access, (pv("nodepath", path),))
        if value is None:
            return node.getByName(name)
        node.replaceByName(name, value)
        node.commitChanges()
        return value

    def version(self):
        return self.setting("/org.openoffice.Setup/Product", "ooName") + " " + \
            self.setting("/org.openoffice.Setup/Product", "ooSetupVersionAboutBox")

    def new_calc(self):
        return self.desktop.loadComponentFromURL("private:factory/scalc", "_blank", 0, (pv("Hidden", True),))

    def load(self, path, password=None):
        handler = Handler()
        props = [pv("Hidden", True), pv("ReadOnly", True), pv("RepairPackage", False), pv("InteractionHandler", handler)]
        if password is not None:
            props.append(pv("Password", password))
        doc = self.desktop.loadComponentFromURL(uno.systemPathToFileUrl(os.path.abspath(path)), "_blank", 0, tuple(props))
        return doc, handler

    def store(self, doc, path, fmt, password=None):
        props = [pv("FilterName", FILTERS[fmt]), pv("Overwrite", True)]
        if fmt == "csv":
            props.append(pv("FilterOptions", CSV_OPTIONS))
        if password is not None:
            props.append(pv("Password", password))
        doc.storeToURL(uno.systemPathToFileUrl(os.path.abspath(path)), tuple(props))

    def close(self):
        try:
            self.desktop.terminate()
        except Exception:
            pass
        try:
            self.process.wait(60)
        except subprocess.TimeoutExpired:
            self.process.kill()
        shutil.rmtree(self.profile, ignore_errors=True)


# ---- fixtures ----------------------------------------------------------------------------------------------------------

def serial(kind, text):
    if kind == "date":
        return float((datetime.date.fromisoformat(text) - EPOCH).days)
    hours, minutes, seconds = (int(part) for part in text.split(":"))
    return (hours * 3600 + minutes * 60 + seconds) / 86400.0


class Builder:
    def __init__(self, office, doc):
        self.office = office
        self.doc = doc
        self.formats = doc.getNumberFormats()
        self.locale = Locale("en", "US", "")

    def sheet(self, index, name):
        sheets = self.doc.getSheets()
        while sheets.getCount() <= index:
            sheets.insertNewByName("Sheet%d" % (sheets.getCount() + 1), sheets.getCount())
        sheet = sheets.getByIndex(index)
        sheet.setName(name)
        return sheet

    def format_key(self, code=None, standard=None):
        if standard is not None:
            return self.formats.getStandardFormat(standard, self.locale)
        key = self.formats.queryKey(code, self.locale, False)
        return key if key >= 0 else self.formats.addNew(code, self.locale)

    def put(self, sheet, cell):
        target = sheet.getCellRangeByName(cell["ref"])
        kind, value = cell["type"], cell.get("value")
        if kind == "string":
            target.setString(value)
            if "\n" in value:
                target.IsTextWrapped = True
        elif kind == "float":
            target.setValue(value)
            if cell.get("format"):
                target.NumberFormat = self.format_key(cell["format"])
        elif kind in ("date", "time"):
            target.setValue(serial(kind, value))
            target.NumberFormat = self.format_key("YYYY-MM-DD" if kind == "date" else "HH:MM:SS")
        elif kind == "boolean":
            target.setValue(1.0 if value else 0.0)
            target.NumberFormat = self.format_key(standard=1024)  # com.sun.star.util.NumberFormat.LOGICAL
        elif kind == "percentage":
            target.setValue(value)
            target.NumberFormat = self.format_key("0.00%")
        elif kind == "currency":
            target.setValue(value)
            target.NumberFormat = self.format_key(standard=8)  # com.sun.star.util.NumberFormat.CURRENCY (en-US: $)
        elif kind == "formula":
            target.setFormula(cell["lo"])
        else:
            raise ValueError("unknown cell type " + kind)

    def style(self, sheet, item):
        cell = sheet.getCellRangeByName(item["ref"])
        cell.setString(item["text"])
        style = item["style"]
        if style.get("bold"):
            cell.CharWeight = 150.0
        if style.get("italic"):
            cell.CharPosture = uno.Enum("com.sun.star.awt.FontSlant", "ITALIC")
        if style.get("underline"):
            cell.CharUnderline = 1
        if style.get("strike"):
            cell.CharStrikeout = 1
        if style.get("font"):
            cell.CharFontName = style["font"]
        if style.get("size"):
            cell.CharHeight = float(style["size"])
        if style.get("color"):
            cell.CharColor = rgb(style["color"])
        if style.get("fill"):
            cell.CellBackColor = rgb(style["fill"])
        if style.get("border"):
            line = BorderLine2()
            line.Color = 0
            line.OuterLineWidth = 26
            line.LineWidth = 26
            line.LineStyle = 0
            for side in ("TopBorder", "BottomBorder", "LeftBorder", "RightBorder"):
                setattr(cell, side, line)
        if style.get("align") == "center":
            cell.HoriJustify = uno.Enum("com.sun.star.table.CellHoriJustify", "CENTER")
        if style.get("valign") == "top":
            cell.VertJustify = 1  # com.sun.star.table.CellVertJustify2.TOP
        if style.get("wrap"):
            cell.IsTextWrapped = True

    def picture(self, sheet, ref, png, size_mm):
        provider = self.office.smgr.createInstanceWithContext("com.sun.star.graphic.GraphicProvider", self.office.ctx)
        graphic = provider.queryGraphic((pv("URL", uno.systemPathToFileUrl(png)),))
        shape = self.doc.createInstance("com.sun.star.drawing.GraphicObjectShape")
        shape.Graphic = graphic
        sheet.getDrawPage().add(shape)
        cell = sheet.getCellRangeByName(ref)
        shape.setPosition(cell.Position)
        shape.setSize(Size(size_mm * 100, size_mm * 100))
        shape.Anchor = cell
        shape.Name = "TallyPicture"

    def chart(self, sheet, chart, source_sheet):
        anchor = sheet.getCellRangeByName(chart["anchor"])
        position, size = anchor.Position, anchor.Size
        rect = Rectangle(position.X, position.Y, size.Width, size.Height)
        ranges = tuple(source_sheet.getCellRangeByName(r).getRangeAddress() for r in chart["lo_ranges"])
        sheet.getCharts().addNewByName(chart["id"], rect, ranges, True, chart.get("lo_row_headers", True))
        doc = sheet.getCharts().getByName(chart["id"]).getEmbeddedObject()
        kind, grouping = chart["type"], chart.get("grouping", "clustered")
        service = {
            "column": "BarDiagram", "bar": "BarDiagram", "line": "LineDiagram", "pie": "PieDiagram",
            "doughnut": "DonutDiagram", "area": "AreaDiagram", "scatter": "XYDiagram", "radar": "NetDiagram",
            "bubble": "BubbleDiagram", "stock": "StockDiagram",
        }[kind]
        diagram = doc.createInstance("com.sun.star.chart." + service)
        doc.setDiagram(diagram)
        diagram = doc.getDiagram()
        if kind in ("column", "bar"):
            diagram.Vertical = kind == "bar"
        if kind in ("column", "bar", "line", "area"):
            diagram.Stacked = grouping in ("stacked", "percentStacked")
            diagram.Percent = grouping == "percentStacked"
        if chart.get("smooth"):
            diagram.SplineType = 1
        if chart.get("dim3d"):
            diagram.Dim3D = True
        doc.HasMainTitle = True
        doc.getTitle().String = chart["id"]


def build_features(office, spec, png, out):
    doc = office.new_calc()
    try:
        b = Builder(office, doc)
        layout = spec["features"]
        values = b.sheet(0, layout["sheets"][0])
        second = b.sheet(1, layout["sheets"][1])
        hidden = b.sheet(2, layout["sheets"][2])
        for cell in layout["cells"]:
            b.put(values, cell)
        for item in layout["styles"]:
            b.style(values, item)
        merge = values.getCellRangeByName(layout["merge"]["range"])
        merge.getCellByPosition(0, 0).setString(layout["merge"]["text"])
        merge.merge(True)
        for column, width_mm in layout["column_widths_mm"].items():
            values.getColumns().getByName(column).Width = int(width_mm * 100)
        for row, height_mm in layout["row_heights_mm"].items():
            values.getRows().getByIndex(int(row) - 1).Height = int(height_mm * 100)
        values.getCellRangeByName(layout["hidden_column"]["ref"]).setString(layout["hidden_column"]["text"])
        values.getColumns().getByName(layout["hidden_column"]["column"]).IsVisible = False
        values.getCellRangeByName(layout["hidden_row"]["ref"]).setString(layout["hidden_row"]["text"])
        values.getRows().getByIndex(int(layout["hidden_row"]["row"]) - 1).IsVisible = False
        comment = layout["comment"]
        address = values.getCellRangeByName(comment["ref"]).getCellAddress()
        values.getAnnotations().insertNew(CellAddress(address.Sheet, address.Column, address.Row), comment["text"])
        b.picture(values, layout["picture"]["ref"], png, layout["picture"]["size_mm"])
        for cell in layout["chart_data"]:
            b.put(values, cell)
        b.chart(values, layout["chart"], values)
        cf = layout["conditional"]
        for cell in cf["cells"]:
            b.put(values, cell)
        styles = doc.getStyleFamilies().getByName("CellStyles")
        if not styles.hasByName("TallyHigh"):
            cell_style = doc.createInstance("com.sun.star.style.CellStyle")
            styles.insertByName("TallyHigh", cell_style)
            cell_style.CellBackColor = rgb(cf["fill"])
        target = values.getCellRangeByName(cf["range"])
        entries = target.ConditionalFormat
        entries.addNew((pv("Operator", uno.Enum("com.sun.star.sheet.ConditionOperator", "GREATER")),
                        pv("Formula1", str(cf["greater_than"])), pv("StyleName", "TallyHigh")))
        target.ConditionalFormat = entries
        values.TabColor = rgb(layout["tab_color"])
        for cell in layout["second_cells"]:
            b.put(second, cell)
        hidden.getCellRangeByName("A1").setString(layout["hidden_sheet_text"])
        hidden.IsVisible = False
        doc.getSheets()  # keep the sheet order
        doc.getCurrentController().setActiveSheet(values)
        doc.getCurrentController().freezeAtPosition(layout["freeze"]["columns"], layout["freeze"]["rows"])
        path = os.path.join(out, "lo-features.ods")
        office.store(doc, path, "ods")
        return [path]
    finally:
        doc.close(True)


def build_charts(office, spec, out, key, stem, formats):
    doc = office.new_calc()
    try:
        b = Builder(office, doc)
        layout = spec[key]
        data = b.sheet(0, "Data")
        charts = b.sheet(1, "Charts")
        for cell in spec["chart_data"]:
            b.put(data, cell)
        for chart in layout:
            if "lo_ranges" not in chart:
                continue
            b.chart(charts, chart, data)
        written = []
        for fmt in formats:
            path = os.path.join(out, "%s.%s" % (stem, fmt))
            office.store(doc, path, fmt)
            written.append(path)
        return written
    finally:
        doc.close(True)


def build_encrypted(office, spec, out):
    written = []
    previous = office.setting("/org.openoffice.Office.Common/Save/ODF", "DefaultVersion")
    try:
        for item in spec["encrypted"]["libreoffice"]:
            office.setting("/org.openoffice.Office.Common/Save/ODF", "DefaultVersion", ODF_VERSIONS[item["odf"]])
            doc = office.new_calc()
            try:
                sheet = Builder(office, doc).sheet(0, spec["encrypted"]["sheet"])
                for cell in spec["encrypted"]["cells"]:
                    Builder(office, doc).put(sheet, cell)
                path = os.path.join(out, item["file"])
                office.store(doc, path, "ods", spec["encrypted"]["password"])
                written.append(path)
            finally:
                doc.close(True)
    finally:
        office.setting("/org.openoffice.Office.Common/Save/ODF", "DefaultVersion", previous)
    return written


def fixtures(office, job):
    spec, out, png = job["spec"], job["out"], job["png"]
    os.makedirs(out, exist_ok=True)
    written = build_features(office, spec, png, out)
    written += build_charts(office, spec, out, "charts", "lo-charts", ["xlsx", "ods"])
    written += build_charts(office, spec, out, "charts_3d", "lo-charts-3d", ["xlsx"])
    written += build_encrypted(office, spec, out)
    return {"files": [os.path.basename(p) for p in written]}


# ---- inspect -----------------------------------------------------------------------------------------------------------

def chart_info(table_chart):
    doc = table_chart.getEmbeddedObject()
    diagram = doc.getDiagram()
    kind = diagram.getDiagramType().rsplit(".", 1)[-1]
    info = {"title": doc.getTitle().String if doc.HasMainTitle else "", "native": kind}

    def prop(name, default=None):
        try:
            return diagram.getPropertyValue(name)
        except Exception:
            return default

    mapping = {"BarDiagram": "bar" if prop("Vertical", False) else "column", "LineDiagram": "line", "PieDiagram": "pie",
               "DonutDiagram": "doughnut", "AreaDiagram": "area", "XYDiagram": "scatter", "NetDiagram": "radar",
               "BubbleDiagram": "bubble", "StockDiagram": "stock", "FilledNetDiagram": "radar"}
    info["type"] = mapping.get(kind, kind)
    if info["type"] in ("column", "bar", "line", "area"):
        plain = "clustered" if info["type"] in ("column", "bar") else "standard"
        info["grouping"] = "percentStacked" if prop("Percent", False) else ("stacked" if prop("Stacked", False) else plain)
    info["dim3d"] = bool(prop("Dim3D", False))
    if prop("SplineType", 0):
        info["smooth"] = True
    series = 0
    points = []
    try:
        for system in doc.getFirstDiagram().getCoordinateSystems():
            for chart_type in system.getChartTypes():
                for data_series in chart_type.getDataSeries():
                    series += 1
                    try:
                        sequences = data_series.getDataSequences()
                        points.append(max((len(s.getValues().getData()) for s in sequences if s.getValues() is not None), default=0))
                    except Exception:
                        points.append(None)
    except Exception:
        series = -1
    info["series"] = series
    info["points"] = points
    return info


def cell_info(doc, ref):
    sheet_name, address = ref.split("!", 1)
    sheets = doc.getSheets()
    if not sheets.hasByName(sheet_name):
        return {"error": "no sheet"}
    cell = sheets.getByName(sheet_name).getCellRangeByName(address)
    kind = cell.getType().value  # EMPTY, VALUE, TEXT, FORMULA
    info = {"text": cell.getString(), "kind": kind}
    if kind == "VALUE" or (kind == "FORMULA" and cell.FormulaResultType2 == 1):
        info["value"] = cell.getValue()
    if kind == "FORMULA":
        info["formula"] = cell.getFormula()
    return info


def inspect(office, job):
    path = job["file"]
    try:
        doc, handler = office.load(path, job.get("password"))
    except Exception as error:
        return {"opened": False, "error": str(error)[:300]}
    if doc is None:
        return {"opened": False, "prompts": handler.requests, "error": "load returned nothing"}
    try:
        if job.get("recalc"):
            doc.calculateAll()
        args = {p.Name: p.Value for p in doc.getArgs()}
        result = {"opened": True, "prompts": handler.requests, "filter": args.get("FilterName", ""), "sheets": []}
        sheets = doc.getSheets()
        for index in range(sheets.getCount()):
            sheet = sheets.getByIndex(index)
            charts = sheet.getCharts()
            names = charts.getElementNames()
            page = sheet.getDrawPage()
            pictures = sum(1 for i in range(page.getCount())
                           if page.getByIndex(i).getShapeType() == "com.sun.star.drawing.GraphicObjectShape")
            result["sheets"].append({"name": sheet.getName(), "visible": bool(sheet.IsVisible), "pictures": pictures,
                                     "charts": [chart_info(charts.getByName(n)) for n in names]})
        result["cells"] = {ref: cell_info(doc, ref) for ref in job.get("cells", [])}
        return result
    finally:
        doc.close(True)


def convert(office, job):
    doc, handler = office.load(job["file"], job.get("password"))
    if doc is None:
        return {"ok": False, "prompts": handler.requests}
    try:
        base = os.path.splitext(os.path.basename(job["file"]))[0]
        os.makedirs(job["out"], exist_ok=True)
        target = os.path.join(job["out"], base + "." + job["to"])
        before = set(os.listdir(job["out"]))
        office.store(doc, target, job["to"])
        produced = sorted((set(os.listdir(job["out"])) - before) | ({os.path.basename(target)} & set(os.listdir(job["out"]))))
        return {"ok": bool(produced), "files": produced, "prompts": handler.requests}
    finally:
        doc.close(True)


def main():
    job_path, result_path = sys.argv[1], sys.argv[2]
    with open(job_path, encoding="utf-8") as stream:
        request = json.load(stream)
    results = []
    office = None
    try:
        office = Office(request["soffice"])
        for job in request["jobs"]:
            started = time.time()
            try:
                op = job["op"]
                if op == "version":
                    outcome = {"version": office.version()}
                elif op == "fixtures":
                    outcome = fixtures(office, job)
                elif op == "inspect":
                    outcome = inspect(office, job)
                elif op == "convert":
                    outcome = convert(office, job)
                else:
                    outcome = {"error": "unknown op " + op}
            except Exception as error:
                outcome = {"error": "%s: %s" % (type(error).__name__, str(error)[:300]),
                           "trace": traceback.format_exc().splitlines()[-4:]}
            outcome["ms"] = int((time.time() - started) * 1000)
            results.append(outcome)
    except Exception as error:
        results.append({"error": "office: %s" % error})
    finally:
        if office is not None:
            office.close()
    with open(result_path, "w", encoding="utf-8") as stream:
        json.dump(results, stream, ensure_ascii=False)


if __name__ == "__main__":
    main()
