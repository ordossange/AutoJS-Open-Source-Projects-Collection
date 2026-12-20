cmake_minimum_required(VERSION 3.20)
project(AutoXBridge LANGUAGES CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

if(NOT CMAKE_SIZEOF_VOID_P EQUAL 8)
    message(FATAL_ERROR "仅支持 x64 构建，请使用 -A x64")
endif()

file(GLOB_RECURSE SOURCES CONFIGURE_DEPENDS
    "${CMAKE_SOURCE_DIR}/src/*.cpp"
)

add_executable(AutoXBridge ${SOURCES})

# Windows 头默认定义 min/max 宏，会与 std::max/std::min 冲突（C2589）
target_compile_definitions(AutoXBridge PRIVATE NOMINMAX WIN32_LEAN_AND_MEAN UNICODE _UNICODE)

target_include_directories(AutoXBridge PRIVATE "${CMAKE_SOURCE_DIR}/src")
target_link_libraries(AutoXBridge PRIVATE gdiplus bcrypt)

if(MSVC)
    target_compile_options(AutoXBridge PRIVATE /utf-8 /W3)
endif()

# 配置样例（构建后复制到输出目录，首次运行时可直接改）
add_custom_command(TARGET AutoXBridge POST_BUILD
    COMMAND ${CMAKE_COMMAND} -E copy_if_different
            "${CMAKE_SOURCE_DIR}/bridge.example.json"
            "$<TARGET_FILE_DIR:AutoXBridge>/bridge.example.json"
)
