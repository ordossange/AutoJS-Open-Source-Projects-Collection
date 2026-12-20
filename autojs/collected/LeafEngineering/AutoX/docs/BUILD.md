# 构建说明

## 依赖

- Windows 10/11 x64、Visual Studio 2022（C++ 桌面工作负载）、CMake >= 3.21（VS 2022 生成器要求）
- OpenCV 4.11：优先读环境变量 `OpenCV_DIR`（或 `-DOpenCV_DIR=...`）；`D:/VisualStudio/tools/OpenCV/opencv/build` 只是作者机器的回退默认值（仅当该路径存在时生效），其它机器请显式设置 `OpenCV_DIR`
  - 可通过环境变量 `OpenCV_DIR` 或 `-DOpenCV_DIR=...` 覆盖；
  - 两个 CMakeLists 均支持（先读环境变量，未显式 `-D` 时作为默认值）。

## 引擎（engine）

```powershell
cmake -S engine -B engine/build -G "Visual Studio 17 2022" -A x64
cmake --build engine/build --config Release
# 产物：engine/build/Release/AutoX.exe（控制台）
```

- 引擎源码 `engine/src/**` 全部编入（`file(GLOB_RECURSE)`）。
- 构建时把 OpenCV DLL 复制到输出目录。

## UI（ui）

```powershell
cmake -S ui -B ui/build -G "Visual Studio 17 2022" -A x64
cmake --build ui/build --config Release
# 产物：ui/build/Release/AutoX.exe（WIN32/GUI 子系统）
```

- UI 直接编译 `../engine/src` 的引擎源码（排除引擎 `main.cpp`），**不复制源码**；
- 同时编译 `third_party/imgui` 与 UI 自身 `src/**`；
- 构建时同样复制 OpenCV DLL。

## 启动表模板

两个项目构建后都会执行 `POST_BUILD`：若输出目录**缺少**启动表，则从仓库内模板复制：

| 项目 | 模板（入库） | 输出目标 |
|---|---|---|
| engine | `engine/script.xlsx`（空白模板） | `engine/build/Release/script.xlsx` |
| ui | `ui/SCRIPT.XLSX`（空白模板） | `ui/build/Release/SCRIPT.XLSX` |

模板只含配置表/动作列表/验证规则，不含用户脚本数据；运行后修改的表不会被下次构建覆盖（仅缺失时复制）。

## 自检

```powershell
engine\build\Release\AutoX.exe -check          # 引擎：转换+载入+配平+配置打印
ui\build\Release\AutoX.exe --test-schema       # UI：动作/参数/表达式自检
ui\build\Release\AutoX.exe --test-excel        # UI：Excel 读回验证
```
