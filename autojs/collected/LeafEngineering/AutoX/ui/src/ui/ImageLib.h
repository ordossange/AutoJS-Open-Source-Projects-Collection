#pragma once
// ============================================================
// ImageLib.h - 图片库面板（试做模块，可整体移除）
//   缩略图网格（D3D11 纹理 + OpenCV 解码）· 导入/重命名/删除/复制引用
//   拖拽 "IMAGE" 载荷到步骤列表 → 插入图片识别行
// ============================================================
#include <string>
#include "ui/UiApp.h"

struct ID3D11Device;
struct ID3D11DeviceContext;

namespace axui {

// main.cpp 在 DX11 初始化后调用（缩略图纹理用；不调用则只显示占位块）
void imageLibSetDevice(ID3D11Device* dev, ID3D11DeviceContext* ctx);

// 图片库窗口
void drawImageLib(UiApp& app);

// 按引擎查找顺序解析图片素材是否存在（配置图片目录 / exe目录 / exe目录\image）
// 返回完整路径，找不到返回空串（用于素材缺失黄标）
std::string imageResolvePath(const std::string& imageName);

// 完善：参数检查器图片预览缩略图（按原始比例，最大边 maxSize；缺失画红框 + 缺失文字，
// 悬停 tooltip 显示文件名/解析路径）。复用缩略图纹理缓存，不占图片库窗口的每帧加载预算。
void imageLibDrawPreviewThumb(const std::string& imageName, float maxSize);

} // namespace axui
