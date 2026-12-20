cmake_minimum_required(VERSION 3.20)
project(AutoX LANGUAGES CXX)

# ============================================================
# 自动化软件 - 基础功能框架
# 依赖: OpenCV 4.11（默认本机路径，可用环境变量 OpenCV_DIR 或 -DOpenCV_DIR 覆盖）
# 构建: cmake -B build -G "Visual Studio 17 2022" -A x64
#       cmake --build build --config Release
# ============================================================

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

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

file(GLOB_RECURSE SOURCES CONFIGURE_DEPENDS
    "${CMAKE_SOURCE_DIR}/src/*.cpp"
    "${CMAKE_SOURCE_DIR}/src/*.h"
)

add_executable(AutoX ${SOURCES})

target_include_directories(AutoX PRIVATE
    "${CMAKE_SOURCE_DIR}/src"
    ${OpenCV_INCLUDE_DIRS}
)

target_link_libraries(AutoX PRIVATE ${OpenCV_LIBS} windowsapp)

# wmain 入口（支持中文路径参数）
if(MSVC)
    # 源文件为 UTF-8 + 中文注释，必须告诉 MSVC 按 UTF-8 解析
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
            -DFROM=${CMAKE_CURRENT_SOURCE_DIR}/script.xlsx
            -DTO=$<TARGET_FILE_DIR:AutoX>/script.xlsx
            -P ${CMAKE_SOURCE_DIR}/../cmake/copy_if_missing.cmake)

# 按模块分组显示（VS 过滤器）
source_group(TREE "${CMAKE_SOURCE_DIR}/src" FILES ${SOURCES})
