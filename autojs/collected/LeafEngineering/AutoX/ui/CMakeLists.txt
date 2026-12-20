cmake_minimum_required(VERSION 3.20)
project(AutoX LANGUAGES CXX)

# ============================================================
# 自动化软件 - AutoX UI 前端（ImGui DX11）
#   引擎源码引用仓库内 ../engine/src（单一真源，本仓库只放 UI 代码）
#   依赖: OpenCV 4.11（默认本机路径，可用环境变量 OpenCV_DIR 或 -DOpenCV_DIR 覆盖）
#         ImGui DX11 精简版（third_party/imgui）
#   构建: cmake -B build -G "Visual Studio 17 2022" -A x64
#         cmake --build build --config Release
# ============================================================

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# 图标资源：AutoX.rc（ID 101 ICON "assets/AutoX.ico"），需要 RC 语言参与编译
enable_language(RC)

if(NOT CMAKE_SIZEOF_VOID_P EQUAL 8)
    message(FATAL_ERROR "仅支持 x64 构建，请使用 -A x64")
endif()

# ---- OpenCV：优先 OpenCV_DIR 环境变量 / -DOpenCV_DIR；作者机器默认路径仅在存在时采用 ----
if(NOT DEFINED OpenCV_DIR AND DEFINED ENV{OpenCV_DIR})
    set(OpenCV_DIR "$ENV{OpenCV_DIR}" CACHE PATH "OpenCVConfig.cmake 所在目录")
endif()
if(NOT DEFINED OpenCV_DIR AND EXISTS "D:/VisualStudio/tools/OpenCV/opencv/build")
    set(OpenCV_DIR "D:/VisualStudio/tools/OpenCV/opencv/build" CACHE PATH "OpenCVConfig.cmake 所在目录")
endif()
if(NOT OpenCV_DIR)
    message(STATUS "未指定 OpenCV_DIR：将尝试系统查找；找不到请设置环境变量 OpenCV_DIR 或 -DOpenCV_DIR=...")
endif()
find_package(OpenCV REQUIRED)

# ---- 引擎源码：引用仓库内 ../engine/src（单一真源，只编译不复制）----
set(ENGINE_DIR "${CMAKE_CURRENT_SOURCE_DIR}/../engine/src")
file(GLOB_RECURSE ENGINE_SOURCES CONFIGURE_DEPENDS
    "${ENGINE_DIR}/*.cpp"
    "${ENGINE_DIR}/*.h")
# 引擎的控制台 main 不参与 UI 构建（UI 用本仓库自己的 main）
list(FILTER ENGINE_SOURCES EXCLUDE REGEX "main\\.cpp$")

# ---- UI 源码（本仓库 src 下只有 UI 文件）----
file(GLOB_RECURSE UI_SOURCES CONFIGURE_DEPENDS
    "${CMAKE_SOURCE_DIR}/src/*.cpp"
    "${CMAKE_SOURCE_DIR}/src/*.h")

# ---- ImGui（DX11 精简版；放 src 外，避免与引擎/UI GLOB 混编）----
set(IMGUI_DIR "${CMAKE_SOURCE_DIR}/third_party/imgui")
set(IMGUI_SOURCES
    ${IMGUI_DIR}/imgui.cpp
    ${IMGUI_DIR}/imgui_draw.cpp
    ${IMGUI_DIR}/imgui_tables.cpp
    ${IMGUI_DIR}/imgui_widgets.cpp
    ${IMGUI_DIR}/imgui_demo.cpp
    ${IMGUI_DIR}/backends/imgui_impl_win32.cpp
    ${IMGUI_DIR}/backends/imgui_impl_dx11.cpp
    ${IMGUI_DIR}/misc/cpp/imgui_stdlib.cpp
)

# WIN32 = GUI 子系统（/SUBSYSTEM:WINDOWS）：UI 版启动时不创建控制台窗口
#（配置「引擎是否替代cmd」=False 时才 AllocConsole 显示 cmd 调试窗口）
add_executable(AutoX WIN32 ${UI_SOURCES} ${ENGINE_SOURCES} ${IMGUI_SOURCES} "${CMAKE_SOURCE_DIR}/AutoX.rc")

target_include_directories(AutoX PRIVATE
    "${CMAKE_SOURCE_DIR}/src"
    "${ENGINE_DIR}"
    ${IMGUI_DIR}
    ${IMGUI_DIR}/backends
    ${IMGUI_DIR}/misc/cpp
    ${OpenCV_INCLUDE_DIRS}
)

target_link_libraries(AutoX PRIVATE ${OpenCV_LIBS} windowsapp imm32 d3d11 dxgi d3dcompiler dxguid comdlg32 shell32 ole32)

if(MSVC)
    # 源文件为 UTF-8 + 中文注释，必须告诉 MSVC 按 UTF-8 解析（引擎/UI/ImGui 全链路 UTF-8）
    target_compile_options(AutoX PRIVATE /utf-8)
    # 防止 Windows.h 的 min/max 宏污染 OpenCV
    target_compile_definitions(AutoX PRIVATE NOMINMAX)
endif()

# 让 exe 运行时不依赖 PATH: 把 OpenCV dll 拷到输出目录
if(EXISTS "${OpenCV_DIR}/x64/vc16/bin")
    file(GLOB OPENCV_DLLS "${OpenCV_DIR}/x64/vc16/bin/*.dll")
    foreach(DLL ${OPENCV_DLLS})
        add_custom_command(TARGET AutoX POST_BUILD
            COMMAND ${CMAKE_COMMAND} -E copy_if_different "${DLL}" $<TARGET_FILE_DIR:AutoX>)
    endforeach()
endif()

# 启动表模板：仅当输出目录缺少表格时才复制（不覆盖用户运行后修改过的表）
add_custom_command(TARGET AutoX POST_BUILD
    COMMAND ${CMAKE_COMMAND}
            -DFROM=${CMAKE_CURRENT_SOURCE_DIR}/SCRIPT.XLSX
            -DTO=$<TARGET_FILE_DIR:AutoX>/SCRIPT.XLSX
            -P ${CMAKE_SOURCE_DIR}/../cmake/copy_if_missing.cmake)

# 按模块分组显示（VS 过滤器）
source_group("ui" FILES ${UI_SOURCES})
source_group("engine" FILES ${ENGINE_SOURCES})
source_group("third_party/imgui" FILES ${IMGUI_SOURCES})
