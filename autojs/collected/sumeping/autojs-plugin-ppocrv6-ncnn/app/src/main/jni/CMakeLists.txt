project(ppocrv6ncnn)

cmake_minimum_required(VERSION 3.10)

set(OpenCV_DIR ${CMAKE_SOURCE_DIR}/opencv-mobile-2.4.13.7-android/sdk/native/jni)
find_package(OpenCV REQUIRED core imgproc)

set(ncnn_DIR ${CMAKE_SOURCE_DIR}/ncnn-20260113-android-vulkan/${ANDROID_ABI}/lib/cmake/ncnn)
find_package(ncnn REQUIRED)

add_library(ppocrv6ncnn SHARED ppocrv6ncnn.cpp ppocrv6ncnn_core.cpp)

target_link_libraries(ppocrv6ncnn ncnn ${OpenCV_LIBS} jnigraphics log)
