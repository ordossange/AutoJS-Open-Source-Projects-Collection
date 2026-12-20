cmake_minimum_required(VERSION 3.18)
project(zygisknodeinfo)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# 体积优化 + 去符号（注意：REGISTER_ZYGISK_* 导出的入口符号是 default 可见性，strip 不会误删）
set(CMAKE_CXX_FLAGS "${CMAKE_CXX_FLAGS} -fvisibility=hidden -fvisibility-inlines-hidden -Os -ffunction-sections -fdata-sections")
set(CMAKE_SHARED_LINKER_FLAGS "${CMAKE_SHARED_LINKER_FLAGS} -Wl,--gc-sections -Wl,--strip-all")

# 产物名任意，Magisk 按 zygisk/<abi>.so 加载
add_library(zygisk SHARED module.cpp)

target_include_directories(zygisk PRIVATE ${CMAKE_CURRENT_SOURCE_DIR})
target_link_libraries(zygisk log)
