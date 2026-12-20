# 仅当目标文件不存在时才从模板复制。
# 用途：把仓库内的启动表模板放到构建输出目录，但不覆盖用户运行后修改过的表。
# 用法：cmake -DFROM=<模板路径> -DTO=<目标路径> -P copy_if_missing.cmake
if(NOT EXISTS "${TO}")
    get_filename_component(TO_DIR "${TO}" DIRECTORY)
    file(MAKE_DIRECTORY "${TO_DIR}")
    file(COPY "${FROM}" DESTINATION "${TO_DIR}")
    message(STATUS "Startup table template copied: ${TO}")
endif()
