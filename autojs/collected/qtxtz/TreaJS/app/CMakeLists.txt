cmake_minimum_required(VERSION 3.22.1)
project("TreaJsNodeEngine")

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Include libnode headers from nodejs-mobile
include_directories(libnode/include/node/)

# Import prebuilt libnode.so from jniLibs
# We need to point CMake to the correct ABI-specific path
set(NODE_LIB_PATH "${CMAKE_SOURCE_DIR}/src/main/jniLibs/${ANDROID_ABI}")
add_library(libnode SHARED IMPORTED)
set_target_properties(libnode PROPERTIES
    IMPORTED_LOCATION "${NODE_LIB_PATH}/libnode.so"
)

# JNI bridge - links against libnode for direct node::Start call
add_library(
    treajs_node_bridge
    SHARED
    src/main/cpp/node_bridge.cpp
)

find_library(log-lib log)
target_link_libraries(treajs_node_bridge libnode ${log-lib})
