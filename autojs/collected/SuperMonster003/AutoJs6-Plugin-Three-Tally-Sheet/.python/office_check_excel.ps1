# Excel worker of .python/office_check.py (roadmap D242, D256, P6.4).
#
# office_check.py writes a job file and runs `powershell -NoProfile -ExecutionPolicy Bypass -File office_check_excel.ps1
# <job.json> <result.json>`. The worker starts its own invisible Excel through COM (DisplayAlerts off), runs the jobs
# (`version`, `fixtures`, `inspect`, `convert`) and writes one JSON result per job. With DisplayAlerts off, Excel refuses
# to open a file that would show the "We found a problem with some content" repair prompt, so a failed normal open of an
# existing file is reported as `repair`. Every open passes a password (a dummy one when none is given) so that Excel never
# waits on a password dialog. The Excel process started here is ended by its PID if Quit leaves it running.
#
# zh-CN: .python/office_check.py 的 Excel 工作脚本 (路线图 D242, D256, P6.4). office_check.py 写出任务文件后运行本脚本, 本脚本经
# COM 启动自己的不可见 Excel (关闭 DisplayAlerts), 执行任务 (`version`, `fixtures`, `inspect`, `convert`), 每个任务写一条 JSON 结果.
# 关闭 DisplayAlerts 时, 会弹出 "发现部分内容有问题" 修复提示的文件 Excel 直接拒绝打开, 所以已存在的文件正常打开失败即报 `repair`.
# 每次打开都传密码 (未给出时传占位密码), Excel 不会停在密码对话框上. 本脚本启动的 Excel 进程在 Quit 后仍未退出时按 PID 结束.

param([string]$JobPath, [string]$ResultPath)

$ErrorActionPreference = 'Stop'
$Missing = [Type]::Missing
$DummyPassword = 'tally-office-check-no-password'

Add-Type -Namespace TallyOfficeCheck -Name Native -MemberDefinition @'
[DllImport("user32.dll")] public static extern uint GetWindowThreadProcessId(IntPtr hWnd, out uint processId);
'@

function Bgr([string]$hex) {
    $v = [Convert]::ToInt32($hex.TrimStart('#'), 16)
    return (($v -band 0xFF) -shl 16) -bor ($v -band 0xFF00) -bor (($v -shr 16) -band 0xFF)
}

function Rgb([double]$bgr) {
    $v = [int]$bgr
    return '#{0:X2}{1:X2}{2:X2}' -f ($v -band 0xFF), (($v -shr 8) -band 0xFF), (($v -shr 16) -band 0xFF)
}

function Points([double]$mm) { return $mm * 72.0 / 25.4 }

function Put($ws, $item) {
    $target = $ws.Range([string]$item.ref)
    switch ($item.type) {
        'string' { $target.Value2 = [string]$item.value; if ($item.value.Contains("`n")) { $target.WrapText = $true } }
        'float' { $target.Value2 = [double]$item.value; if ($item.format) { $target.NumberFormat = $item.format } }
        'date' { $target.Value2 = ([datetime]::ParseExact($item.value, 'yyyy-MM-dd', $null)).ToOADate(); $target.NumberFormat = 'yyyy-mm-dd' }
        'time' { $target.Value2 = [TimeSpan]::Parse($item.value).TotalDays; $target.NumberFormat = 'hh:mm:ss' }
        'boolean' { $target.Value2 = [bool]$item.value }
        'percentage' { $target.Value2 = [double]$item.value; $target.NumberFormat = '0.00%' }
        'currency' { $target.Value2 = [double]$item.value; $target.NumberFormat = '$#,##0.00' }
        'formula' { $target.Formula = [string]$item.excel }
        default { throw "unknown cell type $($item.type)" }
    }
}

function Style($ws, $item) {
    $range = $ws.Range([string]$item.ref)
    $range.Value2 = [string]$item.text
    $s = $item.style
    if ($s.bold) { $range.Font.Bold = $true }
    if ($s.italic) { $range.Font.Italic = $true }
    if ($s.underline) { $range.Font.Underline = 2 }
    if ($s.strike) { $range.Font.Strikethrough = $true }
    if ($s.font) { $range.Font.Name = [string]$s.font }
    if ($s.size) { $range.Font.Size = [double]$s.size }
    if ($s.color) { $range.Font.Color = Bgr $s.color }
    if ($s.fill) { $range.Interior.Color = Bgr $s.fill }
    if ($s.border) { $range.Borders.LineStyle = 1; $range.Borders.Weight = 2 }
    if ($s.align -eq 'center') { $range.HorizontalAlignment = -4108 }
    if ($s.valign -eq 'top') { $range.VerticalAlignment = -4160 }
    if ($s.wrap) { $range.WrapText = $true }
}

function AddChart($ws, $data, $chart) {
    # A new chart starts as a clustered column chart and gets its type after its data: Excel refuses to create a stock or
    # bubble chart before it has series of the right shape (0x800A03EC).
    # zh-CN: 新图表先建为簇状柱形图, 有了数据之后再设类型: 系列形状不对时 Excel 拒绝直接创建股价图或气泡图 (0x800A03EC).
    $anchor = $ws.Range([string]$chart.anchor)
    $shape = $ws.Shapes.AddChart2(-1, 51, $anchor.Left, $anchor.Top, $anchor.Width, $anchor.Height)
    $shape.Name = [string]$chart.id
    $c = $shape.Chart
    try {
        if ($chart.excel_series) {
            while ($c.SeriesCollection().Count -gt 0) { $c.SeriesCollection(1).Delete() }
            $c.ChartType = -4169
            foreach ($s in $chart.excel_series) {
                $series = $c.SeriesCollection().NewSeries()
                $series.Name = [string]$s.name
                if ($s.x) { $series.XValues = $data.Range([string]$s.x) }
                $series.Values = $data.Range([string]$s.values)
            }
            $c.ChartType = [int]$chart.excel_type
            $i = 1
            foreach ($s in $chart.excel_series) {
                if ($s.size) { $c.SeriesCollection($i).BubbleSizes = [string]("='$($data.Name)'!" + $data.Range([string]$s.size).Address()) }
                $i++
            }
        } else {
            $c.SetSourceData($data.Range([string]$chart.excel_source), 2)
            $c.ChartType = [int]$chart.excel_type
        }
        if ($chart.smooth) { for ($i = 1; $i -le $c.SeriesCollection().Count; $i++) { $c.SeriesCollection($i).Smooth = $true } }
        $c.HasTitle = $true
        $c.ChartTitle.Text = [string]$chart.id
    } catch { throw "chart $($chart.id): $($_.Exception.Message)" }
}

function NewBook($x, [int]$sheets) {
    $wb = $x.Workbooks.Add()
    while ($wb.Worksheets.Count -lt $sheets) { [void]$wb.Worksheets.Add([Type]::Missing, $wb.Worksheets.Item($wb.Worksheets.Count)) }
    while ($wb.Worksheets.Count -gt $sheets) { $wb.Worksheets.Item($wb.Worksheets.Count).Delete() }
    return $wb
}

function Save($wb, [string]$path, [string]$fmt) {
    if (Test-Path $path) { Remove-Item $path -Force }
    switch ($fmt) {
        'xlsx' { $wb.SaveAs($path, 51) }
        'ods' { $wb.SaveAs($path, 60) }
        'csv' { $wb.SaveAs($path, 62) }
        'pdf' { $wb.ExportAsFixedFormat(0, $path) }
        default { throw "unknown format $fmt" }
    }
}

function Fixtures($x, $job) {
    $spec = $job.spec
    $out = $job.out
    New-Item -ItemType Directory -Force -Path $out | Out-Null
    $files = New-Object System.Collections.ArrayList
    $layout = $spec.features

    $wb = NewBook $x 3
    try {
        $values = $wb.Worksheets.Item(1); $values.Name = [string]$layout.sheets[0]
        $second = $wb.Worksheets.Item(2); $second.Name = [string]$layout.sheets[1]
        $hidden = $wb.Worksheets.Item(3); $hidden.Name = [string]$layout.sheets[2]
        foreach ($cell in $layout.cells) { Put $values $cell }
        foreach ($item in $layout.styles) { Style $values $item }
        $merge = $values.Range([string]$layout.merge.range)
        $merge.Cells.Item(1, 1).Value2 = [string]$layout.merge.text
        $merge.Merge()
        foreach ($p in $layout.column_widths_mm.PSObject.Properties) {
            $column = $values.Columns.Item([string]$p.Name)
            $column.ColumnWidth = 10
            $column.ColumnWidth = [double](10 * (Points $p.Value) / $column.Width)
        }
        foreach ($p in $layout.row_heights_mm.PSObject.Properties) { $values.Rows.Item([int]$p.Name).RowHeight = [double](Points $p.Value) }
        $values.Range([string]$layout.hidden_column.ref).Value2 = [string]$layout.hidden_column.text
        $values.Columns.Item([string]$layout.hidden_column.column).Hidden = $true
        $values.Range([string]$layout.hidden_row.ref).Value2 = [string]$layout.hidden_row.text
        $values.Rows.Item([int]$layout.hidden_row.row).Hidden = $true
        [void]$values.Range([string]$layout.comment.ref).AddComment([string]$layout.comment.text)
        $pic = $values.Range([string]$layout.picture.ref)
        $size = Points $layout.picture.size_mm
        $picture = $values.Shapes.AddPicture([string]$job.png, 0, -1, $pic.Left, $pic.Top, $size, $size)
        $picture.Name = 'TallyPicture'
        foreach ($cell in $layout.chart_data) { Put $values $cell }
        AddChart $values $values $layout.chart
        $cf = $layout.conditional
        foreach ($cell in $cf.cells) { Put $values $cell }
        $condition = $values.Range([string]$cf.range).FormatConditions.Add(1, 5, [string]"=$($cf.greater_than)")
        $condition.Interior.Color = Bgr $cf.fill
        $values.Tab.Color = Bgr $layout.tab_color
        foreach ($cell in $layout.second_cells) { Put $second $cell }
        $hidden.Range('A1').Value2 = [string]$layout.hidden_sheet_text
        $hidden.Visible = 0
        $values.Activate()
        $window = $wb.Windows.Item(1)
        $window.SplitColumn = [int]$layout.freeze.columns
        $window.SplitRow = [int]$layout.freeze.rows
        $window.FreezePanes = $true
        $path = Join-Path $out 'excel-features.ods'
        Save $wb $path 'ods'
        [void]$files.Add('excel-features.ods')
    } finally { $wb.Close($false) }

    foreach ($set in @(@{ key = 'charts'; stem = 'excel-charts'; formats = @('xlsx', 'ods') }, @{ key = 'charts_3d'; stem = 'excel-charts-3d'; formats = @('xlsx') })) {
        $wb = NewBook $x 2
        try {
            $data = $wb.Worksheets.Item(1); $data.Name = 'Data'
            $sheet = $wb.Worksheets.Item(2); $sheet.Name = 'Charts'
            foreach ($cell in $spec.chart_data) { Put $data $cell }
            foreach ($chart in $spec.($set.key)) { if ($chart.excel_type -ne $null) { AddChart $sheet $data $chart } }
            $data.Activate()
            foreach ($fmt in $set.formats) {
                $name = "$($set.stem).$fmt"
                Save $wb (Join-Path $out $name) $fmt
                [void]$files.Add($name)
            }
        } finally { $wb.Close($false) }
    }
    return @{ files = $files }
}

function OpenBook($x, [string]$file, $password, $origin = $null, $delimiter = $null) {
    if ($origin) {
        # Text import with an explicit code page (Workbooks.OpenText): Origin, StartRow, DataType xlDelimited,
        # TextQualifier xlTextQualifierDoubleQuote, ConsecutiveDelimiter, Tab, Semicolon, Comma.
        # zh-CN: 指定代码页的文本导入 (Workbooks.OpenText).
        $tab = $delimiter -eq 'tab'
        $x.Workbooks.OpenText($file, [int]$origin, 1, 1, 1, $false, $tab, $false, (-not $tab))
        return $x.ActiveWorkbook
    }
    $pw = if ($password) { [string]$password } else { $DummyPassword }
    # Filename, UpdateLinks, ReadOnly, Format, Password, WriteResPassword, IgnoreReadOnlyRecommended, Origin, Delimiter,
    # Editable, Notify, Converter, AddToMru, Local (true: list separator and formats of the system, like a double-click).
    # A read-only open never asks for the write-reservation password; passing one together with
    # IgnoreReadOnlyRecommended makes Excel refuse even a plain file, so it stays missing.
    # zh-CN: 只读打开不会询问写保护密码; 与 IgnoreReadOnlyRecommended 同时传写保护密码时 Excel 连普通文件也拒绝打开, 所以不传.
    return $x.Workbooks.Open($file, 0, $true, $Missing, $pw, $Missing, $true, $Missing, $Missing, $false, $false, $Missing, $false, $true)
}

function CellInfo($wb, [string]$ref) {
    $parts = $ref.Split('!', 2)
    try { $ws = $wb.Worksheets.Item($parts[0]) } catch { return @{ error = 'no sheet' } }
    $cell = $ws.Range($parts[1])
    $info = @{ text = [string]$cell.Text }
    $value = $cell.Value2
    if ($value -ne $null) { $info.value = $value; $info.kind = $value.GetType().Name }
    if ($cell.HasFormula) { $info.formula = [string]$cell.Formula }
    return $info
}

function Inspect($x, $job) {
    $file = $job.file
    if (-not (Test-Path $file)) { return @{ opened = $false; error = 'missing file' } }
    try { $wb = OpenBook $x $file $job.password $job.origin $job.delimiter }
    catch { return @{ opened = $false; repair = $true; error = $_.Exception.Message } }
    try {
        if ($job.recalc) { $x.CalculateFull() }
        $result = @{ opened = $true; repair = $false; sheets = (New-Object System.Collections.ArrayList); cells = @{} }
        foreach ($ws in $wb.Worksheets) {
            $charts = New-Object System.Collections.ArrayList
            foreach ($co in $ws.ChartObjects()) {
                $c = $co.Chart
                $types = New-Object System.Collections.ArrayList
                $count = $c.SeriesCollection().Count
                $smooth = $false
                $points = New-Object System.Collections.ArrayList
                for ($i = 1; $i -le $count; $i++) {
                    try { [void]$types.Add([int]$c.SeriesCollection($i).ChartType) } catch { [void]$types.Add($null) }
                    try { if ($c.SeriesCollection($i).Smooth) { $smooth = $true } } catch { }
                    try { [void]$points.Add([int]$c.SeriesCollection($i).Points().Count) } catch { [void]$points.Add($null) }
                }
                $title = ''
                if ($c.HasTitle) { $title = [string]$c.ChartTitle.Text }
                [void]$charts.Add(@{ title = $title; native = [int]$c.ChartType; series = $count; series_types = $types; smooth = $smooth; points = $points })
            }
            $pictures = 0
            foreach ($shape in $ws.Shapes) { if ($shape.Type -eq 13) { $pictures++ } }
            $used = $ws.UsedRange
            $sheet = @{ name = [string]$ws.Name; visible = ([int]$ws.Visible -eq -1); pictures = $pictures; charts = $charts; used = @{ first = [string]$used.Address($false, $false); rows = [int]$used.Rows.Count; columns = [int]$used.Columns.Count } }
            if ($job.rules) {
                $rules = New-Object System.Collections.ArrayList
                $all = $ws.Cells.FormatConditions
                for ($i = 1; $i -le $all.Count; $i++) {
                    $fc = $all.Item($i)
                    $rule = @{ type = [int]$fc.Type; applies = [string]$fc.AppliesTo.Address($false, $false) }
                    foreach ($name in @('Priority', 'StopIfTrue', 'Operator', 'Formula1', 'Formula2')) { try { $rule[$name] = $fc.$name } catch { } }
                    try { $rule.IconSet = [int]$fc.IconSet.ID } catch { }
                    [void]$rules.Add($rule)
                }
                $sheet.rules = $rules
            }
            [void]$result.sheets.Add($sheet)
        }
        foreach ($ref in $job.cells) { $result.cells[$ref] = CellInfo $wb $ref }
        if ($job.validations) {
            $result.validations = @{}
            foreach ($ref in $job.validations) {
                $parts = $ref.Split('!', 2)
                $v = $wb.Worksheets.Item($parts[0]).Range($parts[1]).Validation
                $info = @{}
                foreach ($name in @('Type', 'Operator', 'Formula1', 'Formula2', 'AlertStyle', 'IgnoreBlank', 'InCellDropdown', 'ShowInput', 'ShowError', 'InputTitle', 'InputMessage', 'ErrorTitle', 'ErrorMessage')) {
                    try { $info[$name] = $v.$name } catch { }
                }
                $result.validations[$ref] = $info
            }
        }
        if ($job.display) {
            $result.display = @{}
            foreach ($ref in $job.display) {
                $parts = $ref.Split('!', 2)
                $cells = New-Object System.Collections.ArrayList
                foreach ($cell in $wb.Worksheets.Item($parts[0]).Range($parts[1]).Cells) {
                    $d = $cell.DisplayFormat
                    [void]$cells.Add(@{ ref = [string]$cell.Address($false, $false); text = [string]$cell.Text; fill = (Rgb $d.Interior.Color); bold = [bool]$d.Font.Bold; italic = [bool]$d.Font.Italic; color = (Rgb $d.Font.Color) })
                }
                $result.display[$ref] = $cells
            }
        }
        return $result
    } finally { $wb.Close($false) }
}

function Convert($x, $job) {
    $wb = OpenBook $x $job.file $job.password
    try {
        New-Item -ItemType Directory -Force -Path $job.out | Out-Null
        $name = [IO.Path]::GetFileNameWithoutExtension($job.file) + '.' + $job.to
        Save $wb (Join-Path $job.out $name) $job.to
        return @{ ok = (Test-Path (Join-Path $job.out $name)); files = @($name) }
    } finally { $wb.Close($false) }
}

$request = Get-Content -Raw -Encoding UTF8 -Path $JobPath | ConvertFrom-Json
$results = New-Object System.Collections.ArrayList
$excel = $null
$excelPid = 0
try {
    $excel = New-Object -ComObject Excel.Application
    $excel.DisplayAlerts = $false
    $excel.Visible = $false
    $excel.ScreenUpdating = $false
    $excel.AskToUpdateLinks = $false
    $excel.EnableEvents = $false
    $excel.AutomationSecurity = 3
    [void][TallyOfficeCheck.Native]::GetWindowThreadProcessId([IntPtr]$excel.Hwnd, [ref]$excelPid)
    foreach ($job in $request.jobs) {
        $watch = [Diagnostics.Stopwatch]::StartNew()
        try {
            switch ($job.op) {
                'version' { $outcome = @{ version = "Microsoft Excel $($excel.Version) build $($excel.Build)" } }
                'fixtures' { $outcome = Fixtures $excel $job }
                'inspect' { $outcome = Inspect $excel $job }
                'convert' { $outcome = Convert $excel $job }
                default { $outcome = @{ error = "unknown op $($job.op)" } }
            }
        } catch {
            $outcome = @{ error = ("{0}: {1}" -f $_.Exception.GetType().Name, $_.Exception.Message); line = $_.InvocationInfo.ScriptLineNumber; trace = [string]$_.ScriptStackTrace }
        }
        $outcome.ms = $watch.ElapsedMilliseconds
        [void]$results.Add($outcome)
    }
} catch {
    [void]$results.Add(@{ error = "excel: $($_.Exception.Message)" })
} finally {
    if ($excel -ne $null) {
        try { $excel.Quit() } catch { }
        [void][Runtime.InteropServices.Marshal]::ReleaseComObject($excel)
        $excel = $null
        [GC]::Collect()
        [GC]::WaitForPendingFinalizers()
    }
    if ($excelPid -ne 0) {
        Start-Sleep -Milliseconds 500
        $left = Get-Process -Id $excelPid -ErrorAction SilentlyContinue
        if ($left) { Stop-Process -Id $excelPid -Force -ErrorAction SilentlyContinue }
    }
}
$json = ConvertTo-Json -InputObject $results -Depth 10 -Compress
[IO.File]::WriteAllText($ResultPath, $json, (New-Object Text.UTF8Encoding($false)))
