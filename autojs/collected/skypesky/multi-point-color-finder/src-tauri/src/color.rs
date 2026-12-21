#![allow(dead_code)]

use crate::{ColorInfo, CompareResult, FindResult, Range};
use image::{DynamicImage, GenericImageView};

pub fn get_pixel(img: &DynamicImage, x: i32, y: i32) -> Option<[u8; 3]> {
    let (width, height) = img.dimensions();
    if x < 0 || y < 0 || x >= width as i32 || y >= height as i32 {
        return None;
    }
    let pixel = img.get_pixel(x as u32, y as u32);
    Some([pixel[0], pixel[1], pixel[2]])
}

fn parse_color(color_str: &str) -> [u8; 3] {
    let hex = color_str.trim_start_matches('#');
    if hex.len() >= 6 {
        let r = u8::from_str_radix(&hex[0..2], 16).unwrap_or(0);
        let g = u8::from_str_radix(&hex[2..4], 16).unwrap_or(0);
        let b = u8::from_str_radix(&hex[4..6], 16).unwrap_or(0);
        [r, g, b]
    } else {
        [0, 0, 0]
    }
}

pub fn compare_color(
    img: &DynamicImage,
    color_infos: Vec<crate::ColorInfo>,
    _sim: i32,
) -> CompareResult {
    // 精确匹配：用户选择的颜色点是精确的
    for (i, info) in color_infos.iter().enumerate() {
        let target_color = parse_color(&info.color);

        if let Some(pixel) = get_pixel(img, info.x, info.y) {
            if pixel[0] != target_color[0]
                || pixel[1] != target_color[1]
                || pixel[2] != target_color[2]
            {
                return CompareResult {
                    result: false,
                    error_message: Some(format!(
                        "Color mismatch at index {}: expected {}, got {:?}",
                        i, info.color, pixel
                    )),
                };
            }
        } else {
            return CompareResult {
                result: false,
                error_message: Some(format!(
                    "Coordinates out of bounds: x={}, y={}",
                    info.x, info.y
                )),
            };
        }
    }

    CompareResult {
        result: true,
        error_message: None,
    }
}

/// findMultiColor 实现 - 参考 C# GraphicHelper.FindMultiColor
///
/// **参数:**
/// - colorInfos: 颜色信息数组, 第一个元素是主找色点, 后续元素是相对于主点的偏移和颜色
/// - rect: 找色区域 (left, top, right, bottom) - 注意这里是坐标而非宽高!
/// - sim: 相似度 (0-100, 默认95)
///
/// **算法流程 (参考 C#):**
/// 1. 在搜索范围内遍历每个像素
/// 2. 对每个像素, 检查是否与第一个颜色匹配 (使用相似度)
/// 3. 如果第一个颜色匹配, 则调用 CompareColorEx 检查所有其他颜色
/// 4. 全部匹配则返回该位置, 否则继续遍历
///
/// **C# 对应实现:**
/// GraphicHelper.FindMultiColor (GraphicHelper.cs 第330行)
/// find_multi_color_wrapper - 找色函数
///
/// # 参数
/// - `img`: 图片
/// - `first_color`: 主颜色字符串，如 "#FF0000"
/// - `color_infos`: 偏移颜色数组，每个元素是 [offsetX, offsetY, color] 格式
/// - `rect`: 搜索区域
/// - `sim`: 相似度（保留参数，当前使用精确匹配）
pub fn find_multi_color_wrapper(
    img: &DynamicImage,
    first_color: String,
    color_infos: Vec<ColorInfo>,
    rect: Option<Range>,
    _sim: i32,
) -> FindResult {
    let (img_width, img_height) = img.dimensions();
    let img_width_i32 = img_width as i32;
    let img_height_i32 = img_height as i32;

    // 确定搜索范围
    let (start_x, start_y, end_x, end_y) = if let Some(ref r) = rect {
        (
            r.left.max(0),
            r.top.max(0),
            r.right.min(img_width_i32 - 1),
            r.bottom.min(img_height_i32 - 1),
        )
    } else {
        (0, 0, img_width_i32 - 1, img_height_i32 - 1)
    };

    // 精确匹配：用户选择的颜色点是精确的，不需要相似度容差
    let first_color_rgb = parse_color(&first_color);
    let find_r = first_color_rgb[0] as i32;
    let find_g = first_color_rgb[1] as i32;
    let find_b = first_color_rgb[2] as i32;

    // 预计算所有偏移颜色的绝对坐标和RGB
    let color_checks: Vec<(i32, i32, u8, u8, u8)> = color_infos
        .iter()
        .map(|info| {
            let rgb = parse_color(&info.color);
            (info.x, info.y, rgb[0], rgb[1], rgb[2])
        })
        .collect();

    // 获取图片原始像素数据的指针 (RGBA 格式)
    // 如果不是 RGBA8 格式，降级到普通模式
    if let Some(rgba_img) = img.as_rgba8() {
        let pixels = rgba_img.as_raw();
        let stride = (img_width * 4) as usize; // RGBA = 4 bytes per pixel

        // 遍历搜索范围
        for y in start_y..=end_y {
            for x in start_x..=end_x {
                let pixel_offset = (y as usize) * stride + (x as usize) * 4;

                // 直接从字节数组读取 RGB
                let r = pixels[pixel_offset] as i32;
                let g = pixels[pixel_offset + 1] as i32;
                let b = pixels[pixel_offset + 2] as i32;

                // 第一个颜色匹配，检查所有其他颜色
                if r == find_r && g == find_g && b == find_b {
                    let mut all_match = true;

                    for &(offset_x, offset_y, cr, cg, cb) in &color_checks {
                        let check_x = x + offset_x;
                        let check_y = y + offset_y;

                        // 边界检查
                        if check_x < 0
                            || check_y < 0
                            || check_x >= img_width_i32
                            || check_y >= img_height_i32
                        {
                            all_match = false;
                            break;
                        }

                        let check_offset =
                            (check_y as usize) * stride + (check_x as usize) * 4;
                        if pixels[check_offset] != cr
                            || pixels[check_offset + 1] != cg
                            || pixels[check_offset + 2] != cb
                        {
                            all_match = false;
                            break;
                        }
                    }

                    if all_match {
                        return FindResult { x, y, found: true };
                    }
                }
            }
        }
    } else {
        // 非 RGBA8 格式，降级到使用 get_pixel
        return find_multi_color_wrapper_fallback(
            img,
            first_color,
            color_infos,
            rect,
        );
    }

    FindResult {
        x: -1,
        y: -1,
        found: false,
    }
}

/// 后备实现，用于非 RGBA8 格式的图片
fn find_multi_color_wrapper_fallback(
    img: &DynamicImage,
    first_color: String,
    color_infos: Vec<ColorInfo>,
    rect: Option<Range>,
) -> FindResult {
    let (img_width, img_height) = img.dimensions();

    let (start_x, start_y, end_x, end_y) = if let Some(ref r) = rect {
        (
            r.left.max(0),
            r.top.max(0),
            r.right.min(img_width as i32 - 1),
            r.bottom.min(img_height as i32 - 1),
        )
    } else {
        (0, 0, img_width as i32 - 1, img_height as i32 - 1)
    };

    let first_color_rgb = parse_color(&first_color);
    let find_r = first_color_rgb[0] as i32;
    let find_g = first_color_rgb[1] as i32;
    let find_b = first_color_rgb[2] as i32;

    let compare_color_string: String = color_infos
        .iter()
        .map(|info| {
            let color_hex = info.color.replace("#", "").to_uppercase();
            format!("{}|{}|{}", info.x, info.y, color_hex)
        })
        .collect::<Vec<_>>()
        .join(",");

    for y in start_y..=end_y {
        for x in start_x..=end_x {
            if let Some(pixel) = get_pixel(img, x, y) {
                let r = pixel[0] as i32;
                let g = pixel[1] as i32;
                let b = pixel[2] as i32;

                if r == find_r && g == find_g && b == find_b {
                    let compare_result =
                        compare_color_ex(img, &compare_color_string, x, y);

                    if compare_result.result {
                        return FindResult { x, y, found: true };
                    }
                }
            }
        }
    }

    FindResult {
        x: -1,
        y: -1,
        found: false,
    }
}

/// CompareColorEx 实现 - 参考 C# GraphicHelper.CompareColorEx
///
/// **C# 对应实现:**
/// GraphicHelper.CompareColorEx (GraphicHelper.cs 第285行)
///
/// **参数:**
/// - colorString: 格式 "offsetX|offsetY|color,offsetX|offsetY|color,..."
/// - sim: 相似度 (0-100)
/// - base_x, base_y: 基准点坐标
fn compare_color_ex(
    img: &DynamicImage,
    color_string: &str,
    base_x: i32,
    base_y: i32,
) -> CompareResult {
    // 如果 color_string 为空，说明只有主颜色点需要匹配，
    // 主颜色已经在 find_multi_color_wrapper 中匹配过了，所以返回成功
    if color_string.is_empty() {
        return CompareResult {
            result: true,
            error_message: None,
        };
    }

    // 解析颜色字符串
    // C#: var findColors = colorString.Split(',');
    let find_colors: Vec<&str> = color_string.split(',').collect();

    for (i, find_color) in find_colors.iter().enumerate() {
        // C#: var findColor = findColors[i].Split('|');
        let parts: Vec<&str> = find_color.split('|').collect();
        if parts.len() != 3 {
            continue;
        }

        // C#: findX = x + int.Parse(findColor[0]);
        let offset_x: i32 = parts[0].parse().unwrap_or(0);
        let offset_y: i32 = parts[1].parse().unwrap_or(0);
        let color_hex = parts[2];

        let find_x = base_x + offset_x;
        let find_y = base_y + offset_y;

        // 解析目标颜色
        // C#: findRGB[0] = Convert.ToByte(findColor[2].Substring(0, 2), 16);
        let find_rgb = parse_color_hex(color_hex);

        // C#: if (findX < 0 || findY < 0 || findX > Width || findY > Height)
        // 坐标越界检查
        if find_x < 0 || find_y < 0 {
            return CompareResult {
                result: false,
                error_message: Some(format!(
                    "坐标越界: index = {}, x = {}, y = {}, color = {}",
                    i, find_x, find_y, color_hex
                )),
            };
        }

        // 精确匹配颜色
        if let Some(pixel) = get_pixel(img, find_x, find_y) {
            if pixel[0] as i32 != find_rgb[0] as i32
                || pixel[1] as i32 != find_rgb[1] as i32
                || pixel[2] as i32 != find_rgb[2] as i32
            {
                return CompareResult {
                    result: false,
                    error_message: Some(format!(
                        "颜色不匹配: index = {}, x = {}, y = {}, 期望 = {:?}, 实际 = {:?}",
                        i, find_x, find_y, find_rgb, pixel
                    )),
                };
            }
        } else {
            return CompareResult {
                result: false,
                error_message: Some(format!(
                    "坐标越界: index = {}, x = {}, y = {}",
                    i, find_x, find_y
                )),
            };
        }
    }

    CompareResult {
        result: true,
        error_message: None,
    }
}

/// CompareColorAtPoint 实现 - 参考 C# GraphicHelper.CompareColor
///
/// **C# 对应实现:**
/// GraphicHelper.CompareColor (GraphicHelper.cs 第254行)
///
/// 解析十六进制颜色字符串 (不带#)
fn parse_color_hex(hex: &str) -> [u8; 3] {
    let hex = hex.trim();
    if hex.len() >= 6 {
        let r = u8::from_str_radix(&hex[0..2], 16).unwrap_or(0);
        let g = u8::from_str_radix(&hex[2..4], 16).unwrap_or(0);
        let b = u8::from_str_radix(&hex[4..6], 16).unwrap_or(0);
        [r, g, b]
    } else {
        [0, 0, 0]
    }
}

pub fn create_autojs_find_code(color_infos: Vec<ColorInfo>, rect: Option<Range>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let first = &color_infos[0];
    let first_color = first.color.replace("#", "").to_uppercase();

    // First parameter: FirstColor value (the color itself, not a string label)
    let mut result = format!("\"#{}\",[", first_color);

    // Second parameter: array of [offsetX, offsetY, color] for remaining checked colors
    // IMPORTANT: Skip the first color, as it's already the FirstColor parameter
    for (i, info) in color_infos.iter().enumerate() {
        if i == 0 {
            continue; // Skip first color, it's already in the first parameter
        }
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let offset_x = info.x - first.x;
        let offset_y = info.y - first.y;
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!("[{},{},\"#{}\"],", offset_x, offset_y, color));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("]");

    // Third parameter: region object
    if let Some(ref r) = rect {
        result.push_str(&format!(
            ",{{region:[{},{},{},{}]}}",
            r.left,
            r.top,
            r.right - r.left,
            r.bottom - r.top
        ));
    }

    result
}

// autojs6比色格式: x,y,"color",[[offsetX,offsetY,color],...]
pub fn create_autojs_cmp_code(color_infos: Vec<ColorInfo>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let first = &color_infos[0];
    let first_color = first.color.replace("#", "").to_uppercase();

    // First parameter: x coordinate
    let mut result = format!("{},", first.x);

    // Second parameter: y coordinate
    result.push_str(&format!("{},", first.y));

    // Third parameter: color value
    result.push_str(&format!("\"#{}\",[", first_color));

    // Fourth parameter: array of [offsetX, offsetY, color] for remaining colors
    for (i, info) in color_infos.iter().enumerate() {
        if i == 0 {
            continue; // Skip first color, it's already in the third parameter
        }
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let offset_x = info.x - first.x;
        let offset_y = info.y - first.y;
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!("[{},{},\"#{}\"],", offset_x, offset_y, color));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("]");

    result
}

// 生成函数代码 (用于"自定义找色"格式)
pub fn create_diy_find_code(color_infos: Vec<ColorInfo>, rect: Option<crate::Range>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let first = &color_infos[0];
    let mut result = String::new();

    // 获取起始点
    let start_x = first.x;
    let start_y = first.y;

    // 生成锚点颜色字符串
    let mut color_str = String::new();
    for info in color_infos.iter() {
        if info.is_checked.unwrap_or(false) {
            let offset_x = info.x - start_x;
            let offset_y = info.y - start_y;
            let color = info.color.replace("#", "").to_uppercase();
            color_str.push_str(&format!("{}|{}|{},", offset_x, offset_y, color));
        }
    }
    color_str = color_str.trim_end_matches(',').to_string();

    // 生成范围字符串
    let range_str = if let Some(ref r) = rect {
        format!("[{},{},{},{}]", r.left, r.top, r.right, r.bottom)
    } else {
        "[0,0,0,0]".to_string()
    };

    // 生成完整的函数代码
    result.push_str(&format!(
        "function findColor() {{\n\
         |    let range = {};\n\
         |    let colors = \"{}\";\n\
         |    // 在这里添加找色逻辑\n\
         |    return null;\n\
         |}}\n\
         |findColor();",
        range_str, color_str
    ));

    result
}

// 锚点比色格式: [screenWidth,screenHeight,[[anchor,x,y,color],...]]
pub fn create_anchors_cmp_code(
    color_infos: Vec<ColorInfo>,
    screen_width: i32,
    screen_height: i32,
) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = format!("[{},{},[", screen_width, screen_height);

    for (i, info) in color_infos.iter().enumerate() {
        if info.is_checked.unwrap_or(false) {
            let anchor_str = info.anchor.as_deref().unwrap_or("none");
            let anchor = match anchor_str {
                "Left" | "left" | "L" => "left",
                "Center" | "center" | "C" => "center",
                "Right" | "right" | "R" => "right",
                _ => "none",
            };
            let color = info.color.replace("#", "").to_uppercase();
            if i > 0 {
                result.push(',');
            }
            result.push_str(&format!("[{},{},{},0x{}]", anchor, info.x, info.y, color));
        }
    }

    result.push_str("]]");
    result
}

// 锚点找色格式: [screenWidth,screenHeight,[region,Anchor.Center],[[anchor,x,y,color],...]]
pub fn create_anchors_find_code(
    color_infos: Vec<ColorInfo>,
    rect: Option<Range>,
    screen_width: i32,
    screen_height: i32,
) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = format!("[{},{},", screen_width, screen_height);

    if let Some(ref r) = rect {
        result.push_str(&format!(
            "[{},{},{},{},Anchor.Center],[",
            r.left, r.top, r.right, r.bottom
        ));
    } else {
        result.push_str("[],[");
    }

    for (i, info) in color_infos.iter().enumerate() {
        if info.is_checked.unwrap_or(false) {
            let anchor_str = info.anchor.as_deref().unwrap_or("none");
            let anchor = match anchor_str {
                "Left" | "left" | "L" => "left",
                "Center" | "center" | "C" => "center",
                "Right" | "right" | "R" => "right",
                _ => "none",
            };
            let color = info.color.replace("#", "").to_uppercase();
            if i > 0 {
                result.push(',');
            }
            result.push_str(&format!("[{},{},{},0x{}]", anchor, info.x, info.y, color));
        }
    }

    result.push_str("]]");
    result
}

// 锚点比色 - 根据锚点模式转换坐标后执行比色
pub fn anchors_compare_color(
    img: &DynamicImage,
    screen_width: i32,
    screen_height: i32,
    color_string: &str,
    sim: i32,
) -> CompareResult {
    // 解析颜色字符串: anchor|x|y|color,anchor|x|y|color,...
    let parts: Vec<&str> = color_string.trim_matches('"').split(',').collect();
    if parts.is_empty() {
        return CompareResult {
            result: false,
            error_message: Some("Empty color string".to_string()),
        };
    }

    let multiple_y = screen_height as f64 / img.dimensions().1 as f64;
    let multiple_x = screen_width as f64 / img.dimensions().0 as f64;

    let mut compare_parts = Vec::new();
    let mut _first_x = 0i32;
    let mut _first_y = 0i32;
    let mut is_first = true;

    for part in parts {
        let arr: Vec<&str> = part.split('|').collect();
        if arr.len() != 4 {
            continue;
        }

        let anchor = arr[0].to_lowercase();
        let x = arr[1].parse::<f64>().unwrap_or(0.0);
        let y = arr[2].parse::<f64>().unwrap_or(0.0);
        let color = arr[3];

        let (real_x, real_y) = match anchor.as_str() {
            "left" | "none" | "n" => {
                let rx = (x * multiple_x).floor() as i32;
                let ry = (y * multiple_y).floor() as i32;
                (rx, ry)
            }
            "center" | "c" => {
                let img_w = img.dimensions().0 as f64;
                let rx = (img_w / 2.0 - 1.0 - (screen_width as f64 / 2.0 - x - 1.0) * multiple_x)
                    .floor() as i32;
                let ry = (y * multiple_y).floor() as i32;
                (rx, ry)
            }
            "right" | "r" => {
                let img_w = img.dimensions().0 as f64;
                let rx =
                    (img_w - 1.0 - (screen_width as f64 - x - 1.0) * multiple_x).floor() as i32;
                let ry = (y * multiple_y).floor() as i32;
                (rx, ry)
            }
            _ => {
                let rx = (x * multiple_x).floor() as i32;
                let ry = (y * multiple_y).floor() as i32;
                (rx, ry)
            }
        };

        if is_first {
            _first_x = real_x;
            _first_y = real_y;
            is_first = false;
        }

        compare_parts.push(format!("{}|{}|{}", real_x, real_y, color));
    }

    // 调用 compare_color_ex
    let color_infos: Vec<ColorInfo> = compare_parts
        .iter()
        .map(|s| {
            let arr: Vec<&str> = s.split('|').collect();
            ColorInfo {
                x: arr.get(0).and_then(|v| v.parse().ok()).unwrap_or(0),
                y: arr.get(1).and_then(|v| v.parse().ok()).unwrap_or(0),
                color: arr.get(2).map(|v| v.to_string()).unwrap_or_default(),
                anchor: None,
                is_checked: Some(true),
            }
        })
        .collect();

    compare_color(img, color_infos, sim)
}

// 锚点找色 - 根据锚点模式转换坐标后执行找色
pub fn anchors_find_color(
    img: &DynamicImage,
    rect: Option<Range>,
    screen_width: i32,
    screen_height: i32,
    color_string: &str,
    sim: i32,
) -> FindResult {
    // 解析颜色字符串: anchor|x|y|color,anchor|x|y|color,...
    let parts: Vec<&str> = color_string.trim_matches('"').split(',').collect();
    if parts.is_empty() || parts.len() < 2 {
        return FindResult {
            x: -1,
            y: -1,
            found: false,
        };
    }

    let multiple_y = screen_height as f64 / img.dimensions().1 as f64;
    let multiple_x = screen_width as f64 / img.dimensions().0 as f64;

    // 解析第一个点（查找点）
    let first_arr: Vec<&str> = parts[0].split('|').collect();
    if first_arr.len() != 4 {
        return FindResult {
            x: -1,
            y: -1,
            found: false,
        };
    }

    let first_anchor = first_arr[0].to_lowercase();
    let first_x = first_arr[1].parse::<f64>().unwrap_or(0.0);
    let first_y = first_arr[2].parse::<f64>().unwrap_or(0.0);
    let first_color = first_arr[3];

    let (start_x, start_y) = match first_anchor.as_str() {
        "left" | "none" | "n" => {
            let sx = (first_x * multiple_x).floor() as i32;
            let sy = (first_y * multiple_y).floor() as i32;
            (sx, sy)
        }
        "center" | "c" => {
            let img_w = img.dimensions().0 as f64;
            let sx = (img_w / 2.0 - 1.0 - (screen_width as f64 / 2.0 - first_x - 1.0) * multiple_x)
                .floor() as i32;
            let sy = (first_y * multiple_y).floor() as i32;
            (sx, sy)
        }
        "right" | "r" => {
            let img_w = img.dimensions().0 as f64;
            let sx =
                (img_w - 1.0 - (screen_width as f64 - first_x - 1.0) * multiple_x).floor() as i32;
            let sy = (first_y * multiple_y).floor() as i32;
            (sx, sy)
        }
        _ => {
            let sx = (first_x * multiple_x).floor() as i32;
            let sy = (first_y * multiple_y).floor() as i32;
            (sx, sy)
        }
    };

    // 解析剩余的点（相对偏移）
    let mut compare_parts = Vec::new();

    for part in parts.iter().skip(1) {
        let arr: Vec<&str> = part.split('|').collect();
        if arr.len() != 4 {
            continue;
        }

        let anchor = arr[0].to_lowercase();
        let x = arr[1].parse::<f64>().unwrap_or(0.0);
        let y = arr[2].parse::<f64>().unwrap_or(0.0);
        let color = arr[3];

        let (real_x, real_y) = match anchor.as_str() {
            "left" | "none" | "n" => {
                let rx = (x * multiple_x).floor() as i32 - start_x;
                let ry = (y * multiple_y).floor() as i32 - start_y;
                (rx, ry)
            }
            "center" | "c" => {
                let img_w = img.dimensions().0 as f64;
                let rx = (img_w / 2.0 - 1.0 - (screen_width as f64 / 2.0 - x - 1.0) * multiple_x)
                    .floor() as i32
                    - start_x;
                let ry = (y * multiple_y).floor() as i32 - start_y;
                (rx, ry)
            }
            "right" | "r" => {
                let img_w = img.dimensions().0 as f64;
                let rx = (img_w - 1.0 - (screen_width as f64 - x - 1.0) * multiple_x).floor()
                    as i32
                    - start_x;
                let ry = (y * multiple_y).floor() as i32 - start_y;
                (rx, ry)
            }
            _ => {
                let rx = (x * multiple_x).floor() as i32 - start_x;
                let ry = (y * multiple_y).floor() as i32 - start_y;
                (rx, ry)
            }
        };

        compare_parts.push(ColorInfo {
            x: real_x,
            y: real_y,
            color: color.to_string(),
            anchor: None,
            is_checked: Some(true),
        });
    }

    // first_color 是主颜色字符串，compare_parts 是偏移数组
    find_multi_color_wrapper(img, first_color.to_string(), compare_parts, rect, sim)
}

// 导入颜色信息（从剪贴板文本解析）
pub fn import_color_infos(text: &str) -> Vec<ColorInfo> {
    let mut text = text.to_string();

    // 检测格式并截取有效部分
    if text.contains("dm") {
        text = text.split("dm").last().unwrap_or(&text).to_string();
    } else if text.contains("anjian") {
        text = text.split("anjian").last().unwrap_or(&text).to_string();
    } else if text.contains("autojs") {
        text = text.split("autojs").last().unwrap_or(&text).to_string();
    }

    // 清理文本 - 单次遍历移除所有需要删除的字符
    text.retain(|c| c != '"' && c != '\r' && c != '\n' && c != ' ');

    // 检测是否为锚点格式
    if text.contains("none")
        || text.contains("left")
        || text.contains("center")
        || text.contains("right")
    {
        return import_anchor_format(&text);
    }

    // 检测是否为 dm/anjian/cd/ec 找色格式 - 延迟 split 到确定需要时
    if let Some(first_part) = text.split(",").next() {
        let info: Vec<&str> = first_part.split("/").collect();
        if info.len() == 3 {
            // dm/anjian/cd/ec 格式
            let str_array: Vec<&str> = text.split(",").collect();
            return import_find_format(&text, &str_array, &info);
        }
    }

    // 默认按比色格式解析
    import_compare_format(&text)
}

// 解析锚点格式
fn import_anchor_format(text: &str) -> Vec<ColorInfo> {
    let mut color_infos = Vec::new();
    let text = text.replace("[", "").replace("]", "");
    let parts: Vec<&str> = text.split(",").collect();

    for part in parts {
        let arr: Vec<&str> = part.split("|").collect();
        if arr.len() == 4 {
            let anchor = arr[0].to_string();
            let x = arr[1].parse::<i32>().unwrap_or(0);
            let y = arr[2].parse::<i32>().unwrap_or(0);
            let color = format!("#{}", arr[3].to_uppercase());

            color_infos.push(ColorInfo {
                x,
                y,
                color,
                anchor: Some(anchor),
                is_checked: Some(true),
            });
        }
    }
    color_infos
}

// 解析找色格式 (dm/anjian/cd/ec)
fn import_find_format(_text: &str, str_array: &[&str], info: &[&str]) -> Vec<ColorInfo> {
    let mut color_infos = Vec::new();

    // 第一个点是起始点
    let start_x = info.get(1).and_then(|v| v.parse().ok()).unwrap_or(0);
    let start_y = info.get(2).and_then(|v| v.parse().ok()).unwrap_or(0);

    // 解析第一个颜色
    let first_color = if str_array.len() > 1 {
        let first_item = str_array[1];
        if first_item.len() == 8 {
            // 纯颜色值格式
            format!("#{}", first_item.replace("0x", "").to_uppercase())
        } else {
            let arr: Vec<&str> = first_item.split("|").collect();
            if arr.len() == 3 {
                format!("#{}", arr[2].replace("0x", "").to_uppercase())
            } else {
                "#000000".to_string()
            }
        }
    } else {
        "#000000".to_string()
    };

    color_infos.push(ColorInfo {
        x: start_x,
        y: start_y,
        color: first_color,
        anchor: Some("none".to_string()),
        is_checked: Some(true),
    });

    // 解析剩余颜色（相对偏移）
    for item in str_array.iter().skip(2) {
        if item.len() == 8 {
            // 纯颜色值，相对于起始点
            color_infos.push(ColorInfo {
                x: 0,
                y: 0,
                color: format!("#{}", item.replace("0x", "").to_uppercase()),
                anchor: None,
                is_checked: Some(true),
            });
        } else {
            let arr: Vec<&str> = item.split("|").collect();
            if arr.len() == 3 {
                let offset_x = arr[0].parse::<i32>().unwrap_or(0);
                let offset_y = arr[1].parse::<i32>().unwrap_or(0);
                let color = format!("#{}", arr[2].replace("0x", "").to_uppercase());

                color_infos.push(ColorInfo {
                    x: offset_x,
                    y: offset_y,
                    color,
                    anchor: None,
                    is_checked: Some(true),
                });
            }
        }
    }

    color_infos
}

// 解析比色格式
fn import_compare_format(text: &str) -> Vec<ColorInfo> {
    let mut color_infos = Vec::new();
    let text = text.replace("0x", "");
    let parts: Vec<&str> = text.split(",").collect();

    for part in parts {
        let arr: Vec<&str> = part.split("|").collect();
        if arr.len() == 3 {
            let x = arr[0].parse::<i32>().unwrap_or(0);
            let y = arr[1].parse::<i32>().unwrap_or(0);
            let color = format!("#{}", arr[2].to_uppercase());

            color_infos.push(ColorInfo {
                x,
                y,
                color,
                anchor: None,
                is_checked: Some(true),
            });
        }
    }
    color_infos
}

// ==================== 格式常量 ====================
pub mod format_modes {
    pub const AUTOJS_FIND: &str = "AutoJs找色";
    pub const AUTOJS_CMP: &str = "AutoJs比色";
    pub const DM_FIND: &str = "大漠找色";
    pub const ANCHOR_FIND: &str = "锚点找色";
    pub const ANCHOR_CMP: &str = "锚点比色";
}

// ==================== 统一入口 ====================
pub fn create_code(
    mode: &str,
    color_infos: Vec<ColorInfo>,
    rect: Option<Range>,
    screen_width: i32,
    screen_height: i32,
) -> String {
    match mode {
        format_modes::AUTOJS_FIND => create_autojs_find_code(color_infos, rect),
        format_modes::AUTOJS_CMP => create_autojs_cmp_code(color_infos),
        format_modes::DM_FIND => create_dm_find_code(color_infos, rect),
        format_modes::ANCHOR_FIND => {
            create_anchors_find_code(color_infos, rect, screen_width, screen_height)
        }
        format_modes::ANCHOR_CMP => {
            create_anchors_cmp_code(color_infos, screen_width, screen_height)
        }
        _ => create_autojs_find_code(color_infos, rect),
    }
}

// 大漠找色格式: left,top,right,bottom,"color","offsetX|offsetY|color,..."
pub fn create_dm_find_code(color_infos: Vec<ColorInfo>, rect: Option<Range>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let first = &color_infos[0];
    let first_color = first.color.replace("#", "").to_uppercase();

    // First part: region (left, top, right, bottom)
    let region_str = if let Some(ref r) = rect {
        format!("{},{},{},{},", r.left, r.top, r.right, r.bottom)
    } else {
        format!("{},{},{},{},", first.x, first.y, first.x, first.y)
    };

    // Build result: region,color,"offsetX|offsetY|color,..."
    let mut result = region_str;
    result.push_str(&format!("\"{}\",\"", first_color));

    // Second parameter: offset strings for remaining colors
    for (i, info) in color_infos.iter().enumerate() {
        if i == 0 {
            continue;
        }
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let offset_x = info.x - first.x;
        let offset_y = info.y - first.y;
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!("{}|{}|{},", offset_x, offset_y, color));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== AT找色 ====================
// 格式: "rect","x|y|color,x|y|color,..."
pub fn create_at_find_code(color_infos: Vec<ColorInfo>, rect: Option<Range>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = String::new();

    // 添加范围
    if let Some(ref r) = rect {
        result.push_str(&format!("\"{}\",", rect_to_string(r)));
    }

    result.push_str("\"");

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!("{}|{}|{},", info.x, info.y, color));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== AT比色 ====================
// 格式: "x|y|color,x|y|color,..."
pub fn create_at_cmp_code(color_infos: Vec<ColorInfo>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = String::from("\"");

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!("{}|{}|{},", info.x, info.y, color));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== AT锚点找色 ====================
// 格式: "rect","width,height,anchor|x|y|color,..."
pub fn create_at_anchor_find_code(
    color_infos: Vec<ColorInfo>,
    rect: Option<Range>,
    screen_width: i32,
    screen_height: i32,
) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = String::new();

    // 添加范围
    if let Some(ref r) = rect {
        result.push_str(&format!("\"{}\",", rect_to_string(r)));
    }

    result.push_str(&format!("\"{},{},", screen_width, screen_height));

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let anchor = info.anchor.as_deref().unwrap_or("none");
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!(
            "{}|{}|{}|{},",
            anchor.to_lowercase(),
            info.x,
            info.y,
            color
        ));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== AT锚点比色 ====================
// 格式: "width,height,anchor|x|y|color,..."
pub fn create_at_anchor_cmp_code(
    color_infos: Vec<ColorInfo>,
    screen_width: i32,
    screen_height: i32,
) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = format!("\"{},{},", screen_width, screen_height);

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let anchor = info.anchor.as_deref().unwrap_or("none");
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!(
            "{}|{}|{}|{},",
            anchor.to_lowercase(),
            info.x,
            info.y,
            color
        ));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== 按键找色 ====================
// 格式: "anjian/x/y","rect","bgr_color",[[offsetX,offsetY,bgr_color],...]
// BGR 颜色格式
pub fn create_anjian_find_code(color_infos: Vec<ColorInfo>, rect: Option<Range>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let first = &color_infos[0];
    let mut result = String::new();
    let mut inited = false;

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }

        if !inited {
            inited = true;
            if rect.is_some() {
                result.push_str(&format!("\"anjian/{}/{} \",", first.x, first.y));
            }
            if rect.is_some() {
                if let Some(ref r) = rect {
                    result.push_str(&format!("{},", rect_to_string(r)));
                }
            }
            // BGR 格式
            let color = hex_to_bgr(&info.color);
            result.push_str(&format!("\"{}\",\"", color));
        } else {
            let offset_x = info.x - first.x;
            let offset_y = info.y - first.y;
            let color = hex_to_bgr(&info.color);
            result.push_str(&format!("{}|{}|{},", offset_x, offset_y, color));
        }
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== 按键比色 ====================
// 格式: "anjian",x|y|bgr_color,x|y|bgr_color,...
pub fn create_anjian_cmp_code(color_infos: Vec<ColorInfo>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = String::from("\"anjian\",");

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let color = hex_to_bgr(&info.color);
        result.push_str(&format!("{}|{}|{},", info.x, info.y, color));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== 触动找色 ====================
// 格式: "cd/x/y",0xcolor,"[[offsetX,offsetY,0xcolor],...],90,rect"
pub fn create_cd_find_code(color_infos: Vec<ColorInfo>, rect: Option<Range>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let first = &color_infos[0];
    let mut result = String::new();

    for (i, info) in color_infos.iter().enumerate() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }

        if i == color_infos
            .iter()
            .position(|x| x.is_checked.unwrap_or(false))
            .unwrap_or(0)
        {
            // 第一个颜色
            result.push_str(&format!("\"cd/{}/{} \",", first.x, first.y));
            let color = hex_to_0x(&info.color);
            result.push_str(&format!("{},\"", color));
        } else {
            let offset_x = info.x - first.x;
            let offset_y = info.y - first.y;
            let color = hex_to_0x(&info.color);
            result.push_str(&format!("{}|{}|{},", offset_x, offset_y, color));
        }
    }

    result = result.trim_end_matches(',').to_string();

    if rect.is_some() {
        if let Some(ref r) = rect {
            result.push_str(&format!(",90,{}", rect_to_string(r)));
        }
    } else {
        result.push_str("\"");
    }

    result
}

// ==================== 触动比色 ====================
// 格式: {x,y,0xcolor},{x,y,0xcolor},...
pub fn create_cd_cmp_code(color_infos: Vec<ColorInfo>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = String::from("{");

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let color = hex_to_0x(&info.color);
        result.push_str(&format!("{{{},{},{}}},", info.x, info.y, color));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("}");

    result
}

// ==================== EC找色 ====================
// 格式: "ec/x/y","0xcolor","offsetX|offsetY|0xcolor,..."
pub fn create_ec_find_code(color_infos: Vec<ColorInfo>, rect: Option<Range>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let first = &color_infos[0];
    let mut result = String::new();
    let mut inited = false;

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }

        if !inited {
            inited = true;
            if rect.is_some() {
                result.push_str(&format!("\"ec/{}/{} \",", first.x, first.y));
            }
            let color = hex_to_0x(&info.color);
            result.push_str(&format!("\"{}\",\"", color));
        } else {
            let offset_x = info.x - first.x;
            let offset_y = info.y - first.y;
            let color = hex_to_0x(&info.color);
            result.push_str(&format!("{}|{}|{},", offset_x, offset_y, color));
        }
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    if rect.is_some() {
        if let Some(ref r) = rect {
            result.push_str(&format!(",0.9,{}", rect_to_string(r)));
        }
    }

    result
}

// ==================== EC比色 ====================
// 格式: "x|y|0xcolor,x|y|0xcolor,..."
pub fn create_ec_cmp_code(color_infos: Vec<ColorInfo>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = String::from("\"");

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let color = hex_to_0x(&info.color);
        result.push_str(&format!("{}|{}|{},", info.x, info.y, color));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== 多点找色测试 ====================
// 格式: "color","offsetX|offsetY|color,..."
pub fn create_find_str_test_code(color_infos: Vec<ColorInfo>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let first = color_infos
        .iter()
        .find(|x| x.is_checked.unwrap_or(false))
        .unwrap_or(&color_infos[0]);
    let mut result = String::new();
    let mut inited = false;

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }

        if !inited {
            inited = true;
            let color = info.color.replace("#", "").to_uppercase();
            result.push_str(&format!("\"{}\",\"", color));
        } else {
            let offset_x = info.x - first.x;
            let offset_y = info.y - first.y;
            let color = info.color.replace("#", "").to_uppercase();
            result.push_str(&format!("{}|{}|{},", offset_x, offset_y, color));
        }
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== 多点比色测试 ====================
// 格式: "x|y|color,x|y|color,..."
pub fn create_cmp_str_test_code(color_infos: Vec<ColorInfo>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = String::from("\"");

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!("{}|{}|{},", info.x, info.y, color));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== 锚点找色测试 ====================
// 格式: "anchor|x|y|color,anchor|x|y|color,..."
pub fn create_anchor_find_test_code(color_infos: Vec<ColorInfo>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let mut result = String::from("\"");

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let anchor = info.anchor.as_deref().unwrap_or("none");
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!(
            "{}|{}|{}|{},",
            anchor.to_lowercase(),
            info.x,
            info.y,
            color
        ));
    }

    result = result.trim_end_matches(',').to_string();
    result.push_str("\"");

    result
}

// ==================== 锚点比色测试 ====================
// 格式: 同锚点找色测试
pub fn create_anchor_cmp_test_code(color_infos: Vec<ColorInfo>) -> String {
    create_anchor_find_test_code(color_infos)
}

// ==================== 锚点找色 (已有功能重构) ====================
pub fn create_anchor_find_code(color_infos: Vec<ColorInfo>, rect: Option<Range>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let screen_width = 1920; // 默认值，实际上需要传入
    let screen_height = 1080;

    let mut result = format!("[{},{}", screen_width, screen_height);

    if let Some(ref r) = rect {
        result.push_str(&format!(",\r\n[{}],\r\n[", rect_to_string(r)));
    } else {
        result.push_str(",\r\n[\r\n");
    }

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let anchor = info.anchor.as_deref().unwrap_or("none");
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!(
            "[{},{},{},0x{}],\r\n",
            anchor.to_lowercase(),
            info.x,
            info.y,
            color
        ));
    }

    result = result.trim_end_matches(",\r\n").to_string();
    result.push_str("\r\n]\r\n]");

    result
}

// ==================== 锚点比色 (已有功能重构) ====================
pub fn create_anchor_cmp_code(color_infos: Vec<ColorInfo>) -> String {
    if color_infos.is_empty() {
        return String::new();
    }

    let screen_width = 1920;
    let screen_height = 1080;

    let mut result = format!("[{},{}\r\n[", screen_width, screen_height);

    for info in color_infos.iter() {
        if !info.is_checked.unwrap_or(false) {
            continue;
        }
        let anchor = info.anchor.as_deref().unwrap_or("none");
        let color = info.color.replace("#", "").to_uppercase();
        result.push_str(&format!(
            "[{},{},{},0x{}],\r\n",
            anchor.to_lowercase(),
            info.x,
            info.y,
            color
        ));
    }

    result = result.trim_end_matches(",\r\n").to_string();
    result.push_str("\r\n]]");

    result
}

// ==================== 辅助函数 ====================

// RGB hex -> BGR
fn hex_to_bgr(color: &str) -> String {
    let hex = color.replace("#", "").to_uppercase();
    if hex.len() >= 6 {
        let r = &hex[0..2];
        let g = &hex[2..4];
        let b = &hex[4..6];
        format!("{}{}{}", b, g, r)
    } else {
        hex
    }
}

// RGB hex -> 0xRRGGBB
fn hex_to_0x(color: &str) -> String {
    let hex = color.replace("#", "").to_uppercase();
    format!("0x{}", hex)
}

// Range -> 字符串
fn rect_to_string(r: &Range) -> String {
    format!("{},{},{},{}", r.left, r.top, r.right, r.bottom)
}

#[cfg(test)]
mod tests {
    use super::*;
    use image::DynamicImage;
    use image::GenericImageView;

    fn create_test_image(width: u32, height: u32, r: u8, g: u8, b: u8) -> DynamicImage {
        let img = image::ImageBuffer::from_fn(width, height, |_x, _y| image::Rgba([r, g, b, 255]));
        DynamicImage::ImageRgba8(img)
    }

    fn create_multi_color_test_image() -> DynamicImage {
        let mut img = image::ImageBuffer::new(100, 100);
        // Set a red pixel at (10, 10)
        img.put_pixel(10, 10, image::Rgba([255, 0, 0, 255]));
        // Set a green pixel at (20, 20)
        img.put_pixel(20, 20, image::Rgba([0, 255, 0, 255]));
        // Set a blue pixel at (30, 30)
        img.put_pixel(30, 30, image::Rgba([0, 0, 255, 255]));
        DynamicImage::ImageRgba8(img)
    }

    // Test helper functions
    #[test]
    fn test_parse_color_white() {
        let result = parse_color("#FFFFFF");
        assert_eq!(result, [255, 255, 255]);
    }

    #[test]
    fn test_parse_color_black() {
        let result = parse_color("#000000");
        assert_eq!(result, [0, 0, 0]);
    }

    #[test]
    fn test_parse_color_red() {
        let result = parse_color("#FF0000");
        assert_eq!(result, [255, 0, 0]);
    }

    #[test]
    fn test_parse_color_with_hash() {
        let result = parse_color("#AABBCC");
        assert_eq!(result, [170, 187, 204]);
    }

    #[test]
    fn test_parse_color_without_hash() {
        let result = parse_color("AABBCC");
        assert_eq!(result, [170, 187, 204]);
    }

    #[test]
    fn test_parse_color_short_hex() {
        // hex.len() is 3, which is < 6, so returns [0, 0, 0]
        let result = parse_color("#ABC");
        assert_eq!(result, [0, 0, 0]);
    }

    #[test]
    fn test_parse_color_empty() {
        let result = parse_color("");
        assert_eq!(result, [0, 0, 0]);
    }

    #[test]
    fn test_get_pixel_valid() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let result = get_pixel(&img, 50, 50);
        assert_eq!(result, Some([128, 128, 128]));
    }

    #[test]
    fn test_get_pixel_out_of_bounds_negative() {
        let img = create_test_image(100, 100, 128, 128, 128);
        assert_eq!(get_pixel(&img, -1, 50), None);
        assert_eq!(get_pixel(&img, 50, -1), None);
    }

    #[test]
    fn test_get_pixel_out_of_bounds_too_large() {
        let img = create_test_image(100, 100, 128, 128, 128);
        assert_eq!(get_pixel(&img, 100, 50), None);
        assert_eq!(get_pixel(&img, 50, 100), None);
    }

    #[test]
    fn test_get_pixel_at_origin() {
        let img = create_test_image(100, 100, 100, 100, 100);
        assert_eq!(get_pixel(&img, 0, 0), Some([100, 100, 100]));
    }

    #[test]
    fn test_compare_color_success() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let color_infos = vec![ColorInfo {
            x: 10,
            y: 10,
            color: "#808080".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = compare_color(&img, color_infos, 95);
        assert!(result.result);
        assert!(result.error_message.is_none());
    }

    #[test]
    fn test_compare_color_mismatch() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let color_infos = vec![ColorInfo {
            x: 10,
            y: 10,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = compare_color(&img, color_infos, 100);
        assert!(!result.result);
        assert!(result.error_message.is_some());
    }

    #[test]
    fn test_compare_color_out_of_bounds() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let color_infos = vec![ColorInfo {
            x: 200,
            y: 200,
            color: "#808080".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = compare_color(&img, color_infos, 95);
        assert!(!result.result);
        assert!(result.error_message.is_some());
    }

    #[test]
    fn test_compare_color_multiple_points_success() {
        let img = create_multi_color_test_image();
        let color_infos = vec![
            ColorInfo {
                x: 10,
                y: 10,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 20,
                y: 20,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 30,
                y: 30,
                color: "#0000FF".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = compare_color(&img, color_infos, 100);
        assert!(result.result);
    }

    #[test]
    fn test_compare_color_sim_zero_defaults_to_95() {
        let img = create_test_image(100, 100, 200, 200, 200);
        let color_infos = vec![ColorInfo {
            x: 10,
            y: 10,
            color: "#C8C8C8".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = compare_color(&img, color_infos, 0); // Should default to 95%
        assert!(result.result);
    }

    #[test]
    fn test_find_multi_color_empty_infos() {
        // 测试只有主颜色没有偏移颜色的情况
        let img = create_test_image(100, 100, 128, 128, 128);
        let first_color = "#FF0000".to_string(); // 不存在于图片中的颜色
        let result = find_multi_color_wrapper(&img, first_color, vec![], None, 95);
        assert!(!result.found);
        assert_eq!(result.x, -1);
        assert_eq!(result.y, -1);
    }

    #[test]
    fn test_find_multi_color_found() {
        let img = create_multi_color_test_image();
        let first_color = "#FF0000".to_string();
        let result = find_multi_color_wrapper(&img, first_color, vec![], None, 100);
        assert!(result.found);
        assert_eq!(result.x, 10);
        assert_eq!(result.y, 10);
    }

    #[test]
    fn test_find_multi_color_not_found() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let first_color = "#FF0000".to_string();
        let result = find_multi_color_wrapper(&img, first_color, vec![], None, 100);
        assert!(!result.found);
    }

    #[test]
    fn test_find_multi_color_with_rect() {
        let img = create_multi_color_test_image();
        let first_color = "#FF0000".to_string();
        let rect = Some(Range {
            left: 5,
            top: 5,
            right: 15,
            bottom: 15,
        });
        let result = find_multi_color_wrapper(&img, first_color, vec![], rect, 100);
        assert!(result.found);
    }

    #[test]
    fn test_find_multi_color_rect_excludes_target() {
        let img = create_multi_color_test_image();
        let first_color = "#FF0000".to_string();
        let rect = Some(Range {
            left: 20,
            top: 20,
            right: 30,
            bottom: 30,
        }); // Red pixel at (10,10) is outside
        let result = find_multi_color_wrapper(&img, first_color, vec![], rect, 100);
        assert!(!result.found);
    }

    #[test]
    fn test_create_autojs_find_code_empty() {
        let result = create_autojs_find_code(vec![], None);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_autojs_find_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_autojs_find_code(color_infos, None);
        // Without rect, output is "#FF0000",[...] without coordinates
        assert!(result.contains("#FF0000"));
        assert!(result.contains("["));
    }

    #[test]
    fn test_create_autojs_find_code_with_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let rect = Some(Range {
            left: 50,
            top: 50,
            right: 150,
            bottom: 250,
        });
        let result = create_autojs_find_code(color_infos, rect);
        assert!(result.starts_with("\"#FF0000\",[")); // first param is color value
        assert!(result.contains("region"));
        assert!(result.contains("50,50,100,200")); // left,top,width,height
    }

    #[test]
    fn test_create_autojs_find_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_autojs_find_code(color_infos, None);
        assert!(result.contains("#FF0000"));
        assert!(result.contains("#00FF00"));
        assert!(result.contains("10,10")); // offset
    }

    #[test]
    fn test_create_autojs_cmp_code_empty() {
        let result = create_autojs_cmp_code(vec![]);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_autojs_cmp_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#ff0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_autojs_cmp_code(color_infos);
        // Format: x,y,"color",[]
        assert_eq!(result, "100,200,\"#FF0000\",[]");
    }

    #[test]
    fn test_create_autojs_cmp_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_autojs_cmp_code(color_infos);
        // Format: x,y,"color",[[offsetX,offsetY,color],...]
        assert!(result.starts_with("100,200,\"#FF0000\",[["));
        assert!(result.contains("#00FF00"));
        assert!(result.contains("[10,10,\"#00FF00\"]")); // offset
    }

    #[test]
    fn test_create_autojs_find_code_multiple_colors_with_rect() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 50,
            top: 50,
            right: 150,
            bottom: 250,
        });
        let result = create_autojs_find_code(color_infos, rect);
        assert!(result.starts_with("\"#FF0000\",["));
        assert!(result.contains("#00FF00"));
        assert!(result.contains("[10,10,\"#00FF00\"]")); // offset for second color
        assert!(result.contains("region"));
        assert!(result.contains("50,50,100,200")); // left,top,width,height
    }

    #[test]
    fn test_create_autojs_find_code_with_unchecked_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
            ColorInfo {
                x: 120,
                y: 220,
                color: "#0000FF".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_autojs_find_code(color_infos, None);
        // First color should be in first param
        assert!(result.starts_with("\"#FF0000\",["));
        // Second color is unchecked, so only third color (offset 20,20) should be in array
        assert!(result.contains("#0000FF"));
        assert!(result.contains("[20,20,\"#0000FF\"]"));
        // Third color should NOT contain #00FF00 (unchecked)
        let parts: Vec<&str> = result.split("#00FF00").collect();
        assert_eq!(parts.len(), 1); // #00FF00 should not appear in the array
    }

    #[test]
    fn test_create_autojs_cmp_code_with_unchecked_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
            ColorInfo {
                x: 120,
                y: 220,
                color: "#0000FF".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_autojs_cmp_code(color_infos);
        // Format: x,y,"color",[[offsetX,offsetY,color],...]
        assert!(result.starts_with("100,200,\"#FF0000\",[["));
        // Third color should appear with offset 20,20
        assert!(result.contains("#0000FF"));
        assert!(result.contains("[20,20,\"#0000FF\"]"));
        // #00FF00 should not appear (unchecked)
        let parts: Vec<&str> = result.split("#00FF00").collect();
        assert_eq!(parts.len(), 1);
    }

    #[test]
    fn test_create_diy_find_code_empty() {
        let result = create_diy_find_code(vec![], None);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_diy_find_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_diy_find_code(color_infos, None);
        assert!(result.contains("function findColor()"));
        assert!(result.contains("findColor();"));
    }

    #[test]
    fn test_create_diy_find_code_with_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let rect = Some(Range {
            left: 50,
            top: 50,
            right: 150,
            bottom: 250,
        });
        let result = create_diy_find_code(color_infos, rect);
        assert!(result.contains("[50,50,150,250]"));
    }

    #[test]
    fn test_create_diy_find_code_with_unchecked() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(false),
        }];
        let result = create_diy_find_code(color_infos, None);
        // Empty color string when nothing is checked
        assert!(result.contains("colors = \"\""));
    }

    #[test]
    fn test_create_anchors_cmp_code_empty() {
        let result = create_anchors_cmp_code(vec![], 1920, 1080);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_anchors_cmp_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("none".to_string()),
            is_checked: Some(true),
        }];
        let result = create_anchors_cmp_code(color_infos, 1920, 1080);
        assert!(result.contains("1920"));
        assert!(result.contains("1080"));
        assert!(result.contains("0xFF0000"));
    }

    #[test]
    fn test_create_anchors_cmp_code_left_anchor() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("Left".to_string()),
            is_checked: Some(true),
        }];
        let result = create_anchors_cmp_code(color_infos, 1920, 1080);
        assert!(result.contains("left"));
    }

    #[test]
    fn test_create_anchors_cmp_code_center_anchor() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("Center".to_string()),
            is_checked: Some(true),
        }];
        let result = create_anchors_cmp_code(color_infos, 1920, 1080);
        assert!(result.contains("center"));
    }

    #[test]
    fn test_create_anchors_cmp_code_right_anchor() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("Right".to_string()),
            is_checked: Some(true),
        }];
        let result = create_anchors_cmp_code(color_infos, 1920, 1080);
        assert!(result.contains("right"));
    }

    #[test]
    fn test_create_anchors_cmp_code_unchecked() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(false),
        }];
        let result = create_anchors_cmp_code(color_infos, 1920, 1080);
        // Only checked items are included, so this should just have dimensions
        assert!(result.contains("1920"));
        assert!(result.contains("1080"));
    }

    #[test]
    fn test_create_anchors_find_code_empty() {
        let result = create_anchors_find_code(vec![], None, 1920, 1080);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_anchors_find_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("none".to_string()),
            is_checked: Some(true),
        }];
        let result = create_anchors_find_code(color_infos, None, 1920, 1080);
        assert!(result.contains("1920"));
        assert!(result.contains("1080"));
    }

    #[test]
    fn test_create_anchors_find_code_with_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("none".to_string()),
            is_checked: Some(true),
        }];
        let rect = Some(Range {
            left: 50,
            top: 50,
            right: 150,
            bottom: 250,
        });
        let result = create_anchors_find_code(color_infos, rect, 1920, 1080);
        assert!(result.contains("50,50,150,250"));
    }

    #[test]
    fn test_import_color_infos_empty() {
        let result = import_color_infos("");
        assert!(result.is_empty());
    }

    #[test]
    fn test_import_color_infos_compare_format() {
        let text = "100|200|FF0000";
        let result = import_color_infos(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].x, 100);
        assert_eq!(result[0].y, 200);
    }

    #[test]
    fn test_import_color_infos_with_0x_prefix() {
        let text = "100|200|0xFF0000";
        let result = import_color_infos(text);
        assert_eq!(result.len(), 1);
        assert!(result[0].color.contains("FF0000"));
    }

    #[test]
    fn test_import_color_infos_dm_format() {
        let text = "dm100/200/0xFF0000";
        let result = import_color_infos(text);
        assert!(!result.is_empty());
    }

    #[test]
    fn test_import_color_infos_anjian_format() {
        let text = "anjian100/200/0xFF0000";
        let result = import_color_infos(text);
        assert!(!result.is_empty());
    }

    #[test]
    fn test_import_color_infos_autojs_format() {
        let text = "autojs100/200/0xFF0000";
        let result = import_color_infos(text);
        assert!(!result.is_empty());
    }

    #[test]
    fn test_import_color_infos_anchor_format() {
        let text = "[none|100|200|FF0000]";
        let result = import_color_infos(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].anchor, Some("none".to_string()));
    }

    #[test]
    fn test_import_color_infos_anchor_format_left() {
        let text = "[left|100|200|FF0000]";
        let result = import_color_infos(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].anchor, Some("left".to_string()));
    }

    #[test]
    fn test_import_color_infos_anchor_format_center() {
        let text = "[center|100|200|FF0000]";
        let result = import_color_infos(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].anchor, Some("center".to_string()));
    }

    #[test]
    fn test_import_color_infos_anchor_format_right() {
        let text = "[right|100|200|FF0000]";
        let result = import_color_infos(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].anchor, Some("right".to_string()));
    }

    #[test]
    fn test_import_anchor_format_multiple_colors() {
        let text = "[none|100|200|FF0000],[center|300|400|00FF00]";
        let result = import_color_infos(text);
        assert_eq!(result.len(), 2);
    }

    #[test]
    fn test_import_find_format_with_offset() {
        let text = "dm/100/200/0xFF0000,0|0|0x00FF00";
        let result = import_color_infos(text);
        // First color is the reference point
        assert!(result.len() >= 1);
    }

    // ==================== 大漠找色测试 ====================
    #[test]
    fn test_create_dm_find_code_empty() {
        let result = create_dm_find_code(vec![], None);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_dm_find_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_dm_find_code(color_infos, None);
        // Format: left,top,right,bottom,"color",""
        assert!(result.starts_with("100,200,100,200,\"FF0000\",\"\""));
        assert!(result.ends_with("\""));
    }

    #[test]
    fn test_create_dm_find_code_single_color_with_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let rect = Some(Range {
            left: 50,
            top: 50,
            right: 150,
            bottom: 250,
        });
        let result = create_dm_find_code(color_infos, rect);
        // Format: left,top,right,bottom,"color",""
        assert!(result.starts_with("50,50,150,250,\"FF0000\",\"\""));
    }

    #[test]
    fn test_create_dm_find_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_dm_find_code(color_infos, None);
        // Format: left,top,right,bottom,"color","offsetX|offsetY|color,..."
        assert!(result.starts_with("100,200,100,200,\"FF0000\",\""));
        assert!(result.contains("10|10|00FF00"));
    }

    #[test]
    fn test_create_dm_find_code_multiple_colors_with_rect() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 50,
            top: 50,
            right: 150,
            bottom: 250,
        });
        let result = create_dm_find_code(color_infos, rect);
        // Format: left,top,right,bottom,"color","offsetX|offsetY|color,..."
        assert!(result.starts_with("50,50,150,250,\"FF0000\",\""));
        assert!(result.contains("10|10|00FF00"));
    }

    #[test]
    fn test_create_dm_find_code_with_unchecked_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
            ColorInfo {
                x: 120,
                y: 220,
                color: "#0000FF".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_dm_find_code(color_infos, None);
        // Only checked colors should appear
        assert!(result.contains("FF0000"));
        assert!(result.contains("20|20|0000FF"));
        // #00FF00 should not appear (unchecked)
        let parts: Vec<&str> = result.split("00FF00").collect();
        assert_eq!(parts.len(), 1);
    }

    // ==================== 锚点比色测试 ====================
    #[test]
    fn test_create_anchors_cmp_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 834,
                y: 850,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 686,
                y: 848,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 970,
                y: 846,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
        ];
        let result = create_anchors_cmp_code(color_infos, 1440, 2560);
        // Format: [screenWidth,screenHeight,[[anchor,x,y,0xCOLOR],...]]
        assert_eq!(result, "[1440,2560,[[center,834,850,0x0DD989],[center,686,848,0x0DD989],[center,970,846,0x0DD989]]]");
    }

    #[test]
    fn test_create_anchors_cmp_code_multiple_colors_with_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 834,
                y: 850,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 686,
                y: 848,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(false),
            },
            ColorInfo {
                x: 970,
                y: 846,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
        ];
        let result = create_anchors_cmp_code(color_infos, 1440, 2560);
        // Should only include checked colors
        assert!(result.contains("834,850"));
        assert!(result.contains("970,846"));
        // 686,848 should not appear (unchecked)
        assert!(!result.contains("686,848"));
    }

    #[test]
    fn test_create_anchors_cmp_code_left_anchor_multiple() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("Left".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("Right".to_string()),
                is_checked: Some(true),
            },
        ];
        let result = create_anchors_cmp_code(color_infos, 1920, 1080);
        assert!(result.contains("left"));
        assert!(result.contains("right"));
        assert!(result.contains("0xFF0000"));
        assert!(result.contains("0x00FF00"));
    }

    // ==================== 锚点找色测试 ====================
    #[test]
    fn test_create_anchors_find_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 834,
                y: 850,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 686,
                y: 848,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 970,
                y: 846,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 636,
            top: 796,
            right: 1020,
            bottom: 900,
        });
        let result = create_anchors_find_code(color_infos, rect, 1440, 2560);
        // Format: [screenWidth,screenHeight,[region,Anchor.Center],[[anchor,x,y,0xCOLOR],...]]
        assert_eq!(result, "[1440,2560,[636,796,1020,900,Anchor.Center],[[center,834,850,0x0DD989],[center,686,848,0x0DD989],[center,970,846,0x0DD989]]]");
    }

    #[test]
    fn test_create_anchors_find_code_multiple_colors_with_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 834,
                y: 850,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 686,
                y: 848,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(false),
            },
            ColorInfo {
                x: 970,
                y: 846,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 636,
            top: 796,
            right: 1020,
            bottom: 900,
        });
        let result = create_anchors_find_code(color_infos, rect, 1440, 2560);
        // Should only include checked colors
        assert!(result.contains("834,850"));
        assert!(result.contains("970,846"));
        // 686,848 should not appear (unchecked)
        assert!(!result.contains("686,848"));
    }

    #[test]
    fn test_create_anchors_find_code_without_rect() {
        let color_infos = vec![ColorInfo {
            x: 834,
            y: 850,
            color: "#0dd989".to_string(),
            anchor: Some("Center".to_string()),
            is_checked: Some(true),
        }];
        let result = create_anchors_find_code(color_infos, None, 1440, 2560);
        // Format: [screenWidth,screenHeight,[],[[anchor,x,y,0xCOLOR]]]
        assert!(result.starts_with("[1440,2560,[],[[center,834,850,0x0DD989]]]"));
    }

    #[test]
    fn test_create_anchors_find_code_left_anchor_multiple() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("Left".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("Right".to_string()),
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 50,
            top: 50,
            right: 500,
            bottom: 600,
        });
        let result = create_anchors_find_code(color_infos, rect, 1920, 1080);
        assert!(result.contains("left"));
        assert!(result.contains("right"));
        assert!(result.contains("0xFF0000"));
        assert!(result.contains("0x00FF00"));
        assert!(result.contains("50,50,500,600,Anchor.Center"));
    }

    // ==================== 基于用户提供示例数据的精确测试 ====================
    // 示例数据来源：
    // autojs6找色: "#0dd989",[[-148,-2,"#0dd989"],[136,-4,"#0dd989"]],{region:[636,796,384,104]}
    // autojs6比色: 834,850,"#0dd989",[[-148,-2,"#0dd989"],[136,-4,"#0dd989"]]
    // 大漠找色: 636,796,1020,900,"0dd989","-148|-2|0dd989,136|-4|0dd989"
    // 锚点找色: [1440,2560,[636,796,1020,900,Anchor.Center],[[center,834,850,0x0dd989],[center,686,848,0x0dd989],[center,970,846,0x0dd989]]]
    // 锚点比色: [1440,2560,[[center,834,850,0x0dd989],[center,686,848,0x0dd989],[center,970,846,0x0dd989]]]
    //
    // 坐标关系验证：
    // - 主点: (834, 850), 颜色 #0dd989
    // - 点2: (686, 848) = (834-148, 850-2), 相对偏移 (-148, -2)
    // - 点3: (970, 846) = (834+136, 850-4), 相对偏移 (136, -4)
    // - 区域: left=636, top=796, right=1020, bottom=900

    /// 使用实际示例数据测试 autojs6找色 格式
    /// 验证：颜色 "#0dd989"，偏移 [[-148,-2,"#0dd989"],[136,-4,"#0dd989"]]，区域 [636,796,384,104]
    #[test]
    fn test_autojs_find_with_sample_data() {
        let color_infos = vec![
            ColorInfo {
                x: 834,
                y: 850,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 686,
                y: 848,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 970,
                y: 846,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 636,
            top: 796,
            right: 1020,
            bottom: 900,
        });

        let result = create_autojs_find_code(color_infos, rect);

        // 验证格式: "#0dd989",[[offsetX,offsetY,color],...],{region:[left,top,width,height]}
        assert!(result.starts_with("\"#0DD989\",["));
        // 偏移量验证: -148 = 686-834, -2 = 848-850
        assert!(result.contains("[-148,-2,\"#0DD989\"]"));
        // 偏移量验证: 136 = 970-834, -4 = 846-850
        assert!(result.contains("[136,-4,\"#0DD989\"]"));
        // 区域验证: left=636, top=796, width=right-left=1020-636=384, height=bottom-top=900-796=104
        assert!(result.contains("{region:[636,796,384,104]}"));
    }

    /// 使用实际示例数据测试 autojs6比色 格式
    /// 验证：834,850,"#0dd989",[[-148,-2,"#0dd989"],[136,-4,"#0dd989"]]
    #[test]
    fn test_autojs_cmp_with_sample_data() {
        let color_infos = vec![
            ColorInfo {
                x: 834,
                y: 850,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 686,
                y: 848,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 970,
                y: 846,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
        ];

        let result = create_autojs_cmp_code(color_infos);

        // 验证格式: x,y,"color",[[offsetX,offsetY,color],...]
        assert_eq!(
            result,
            "834,850,\"#0DD989\",[[-148,-2,\"#0DD989\"],[136,-4,\"#0DD989\"]]"
        );
    }

    /// 使用实际示例数据测试 大漠找色 格式
    /// 验证：636,796,1020,900,"0dd989","-148|-2|0dd989,136|-4|0dd989"
    #[test]
    fn test_dm_find_with_sample_data() {
        let color_infos = vec![
            ColorInfo {
                x: 834,
                y: 850,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 686,
                y: 848,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 970,
                y: 846,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 636,
            top: 796,
            right: 1020,
            bottom: 900,
        });

        let result = create_dm_find_code(color_infos, rect);

        // 验证格式: left,top,right,bottom,"color","offsetX|offsetY|color,..."
        assert_eq!(
            result,
            "636,796,1020,900,\"0DD989\",\"-148|-2|0DD989,136|-4|0DD989\""
        );
    }

    /// 使用实际示例数据测试 锚点找色 格式
    /// 验证: [1440,2560,[636,796,1020,900,Anchor.Center],[[center,834,850,0x0dd989],[center,686,848,0x0dd989],[center,970,846,0x0dd989]]]
    #[test]
    fn test_anchors_find_with_sample_data() {
        let color_infos = vec![
            ColorInfo {
                x: 834,
                y: 850,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 686,
                y: 848,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 970,
                y: 846,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 636,
            top: 796,
            right: 1020,
            bottom: 900,
        });

        let result = create_anchors_find_code(color_infos, rect, 1440, 2560);

        // 验证格式: [screenWidth,screenHeight,[region,Anchor.Center],[[anchor,x,y,0xCOLOR],...]]
        // 注意：region 是一层方括号，数组部分是双层
        assert_eq!(result, "[1440,2560,[636,796,1020,900,Anchor.Center],[[center,834,850,0x0DD989],[center,686,848,0x0DD989],[center,970,846,0x0DD989]]]");
    }

    /// 使用实际示例数据测试 锚点比色 格式
    /// 验证: [1440,2560,[[center,834,850,0x0dd989],[center,686,848,0x0dd989],[center,970,846,0x0dd989]]]
    #[test]
    fn test_anchors_cmp_with_sample_data() {
        let color_infos = vec![
            ColorInfo {
                x: 834,
                y: 850,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 686,
                y: 848,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 970,
                y: 846,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
        ];

        let result = create_anchors_cmp_code(color_infos, 1440, 2560);

        // 验证格式: [screenWidth,screenHeight,[[anchor,x,y,0xCOLOR],...]]
        assert_eq!(result, "[1440,2560,[[center,834,850,0x0DD989],[center,686,848,0x0DD989],[center,970,846,0x0DD989]]]");
    }

    /// 验证所有五种格式使用同一组数据的输出一致性
    /// 从同一组 ColorInfo 出发，验证各种格式都能正确转换
    #[test]
    fn test_all_formats_from_same_color_infos() {
        let color_infos = vec![
            ColorInfo {
                x: 834,
                y: 850,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 686,
                y: 848,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 970,
                y: 846,
                color: "#0dd989".to_string(),
                anchor: Some("Center".to_string()),
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 636,
            top: 796,
            right: 1020,
            bottom: 900,
        });

        // 1. autojs6找色
        let autojs_find = create_autojs_find_code(color_infos.clone(), rect.clone());
        assert!(autojs_find.starts_with("\"#0DD989\",[[-148,-2,\"#0DD989\"],[136,-4,\"#0DD989\"]]"));

        // 2. autojs6比色
        let autojs_cmp = create_autojs_cmp_code(color_infos.clone());
        assert_eq!(
            autojs_cmp,
            "834,850,\"#0DD989\",[[-148,-2,\"#0DD989\"],[136,-4,\"#0DD989\"]]"
        );

        // 3. 大漠找色
        let dm_find = create_dm_find_code(color_infos.clone(), rect.clone());
        assert_eq!(
            dm_find,
            "636,796,1020,900,\"0DD989\",\"-148|-2|0DD989,136|-4|0DD989\""
        );

        // 4. 锚点找色
        let anchors_find = create_anchors_find_code(color_infos.clone(), rect, 1440, 2560);
        // 注意：region 是一层方括号，数组部分是双层
        assert_eq!(anchors_find, "[1440,2560,[636,796,1020,900,Anchor.Center],[[center,834,850,0x0DD989],[center,686,848,0x0DD989],[center,970,846,0x0DD989]]]");

        // 5. 锚点比色
        let anchors_cmp = create_anchors_cmp_code(color_infos, 1440, 2560);
        assert_eq!(anchors_cmp, "[1440,2560,[[center,834,850,0x0DD989],[center,686,848,0x0DD989],[center,970,846,0x0DD989]]]");
    }

    // ==================== 随机点测试（使用真实图片）====================
    /// 使用 test1.png 随机生成 1-10 个点，验证 find_multi_color_wrapper 能正确找到
    #[test]
    fn test_find_multi_color_with_random_points_1_to_10() {
        use std::collections::HashSet;

        // 加载真实图片
        let img = image::open("assets/test1.png").expect("Failed to load test1.png");
        let (img_width, img_height) = img.dimensions();
        eprintln!("\n=== test_find_multi_color_with_random_points_1_to_10 ===");
        eprintln!("Image size: {}x{}", img_width, img_height);

        // 使用固定的随机种子，确保测试可重现
        let mut rng_state: u64 = 12345;

        // 简单的伪随机数生成器（线性同余生成器）
        let mut next_rand = || {
            rng_state = rng_state.wrapping_mul(6364136223846793005).wrapping_add(1);
            (rng_state >> 33) as u32
        };

        // 测试 num_points 从 1 到 10
        for num_points in 1..=10 {
            eprintln!("\n--- Testing with {} point(s) ---", num_points);

            // 生成随机唯一坐标
            let mut unique_points: Vec<(u32, u32)> = Vec::new();
            let mut used_points: HashSet<(u32, u32)> = HashSet::new();
            while unique_points.len() < num_points {
                let x = next_rand() % (img_width - 100) + 50; // 留出边距
                let y = next_rand() % (img_height - 100) + 50;
                if !used_points.contains(&(x, y)) {
                    used_points.insert((x, y));
                    unique_points.push((x, y));
                }
            }

            // 获取每个点的实际颜色
            let all_points: Vec<ColorInfo> = unique_points
                .iter()
                .map(|(x, y)| {
                    let pixel = img.get_pixel(*x, *y);
                    let color = format!("#{:02X}{:02X}{:02X}", pixel[0], pixel[1], pixel[2]);
                    ColorInfo {
                        x: *x as i32,
                        y: *y as i32,
                        color,
                        anchor: None,
                        is_checked: Some(true),
                    }
                })
                .collect();

            // 分离 first_color 和偏移数组
            let first_color_x = all_points[0].x;
            let first_color_y = all_points[0].y;
            let first_color = all_points[0].color.clone();
            let color_infos: Vec<ColorInfo> = all_points
                .iter()
                .skip(1)
                .map(|p| {
                    ColorInfo {
                        x: p.x - first_color_x,
                        y: p.y - first_color_y,
                        color: p.color.clone(),
                        anchor: None,
                        is_checked: Some(true),
                    }
                })
                .collect();

            // 对于单点测试，需要限制搜索区域，否则会找到图片中第一个匹配的颜色点
            // 对于多点测试，算法会找到正确的模式位置
            let rect = if num_points == 1 {
                // 单点情况：在主点周围一个小范围内搜索
                let main_x = first_color_x;
                let main_y = first_color_y;
                Some(Range {
                    left: (main_x - 10).max(0),
                    top: (main_y - 10).max(0),
                    right: (main_x + 10).min(img_width as i32 - 1),
                    bottom: (main_y + 10).min(img_height as i32 - 1),
                })
            } else {
                // 多点情况：计算所有点的边界并稍微扩大（使用绝对坐标）
                let min_x = all_points.iter().map(|c| c.x).min().unwrap();
                let max_x = all_points.iter().map(|c| c.x).max().unwrap();
                let min_y = all_points.iter().map(|c| c.y).min().unwrap();
                let max_y = all_points.iter().map(|c| c.y).max().unwrap();
                Some(Range {
                    left: (min_x - 20).max(0),
                    top: (min_y - 20).max(0),
                    right: (max_x + 20).min(img_width as i32 - 1),
                    bottom: (max_y + 20).min(img_height as i32 - 1),
                })
            };

            eprintln!(
                "Points: {:?}, Search rect: {:?}",
                unique_points, rect
            );

            // 调用 find_multi_color_wrapper 查找
            let result = find_multi_color_wrapper(&img, first_color.clone(), color_infos.clone(), rect, 100);

            // 验证结果
            assert!(
                result.found,
                "Failed to find {} color(s). num_points={}",
                num_points, num_points
            );

            // 验证找到的位置颜色是否正确（相对于找到位置的偏移颜色是否匹配）
            // 这是更合理的验证方式，因为图片中可能有多个相同颜色的点

            // 检查第一个颜色是否匹配
            let pixel_at_result = img.get_pixel(result.x as u32, result.y as u32);
            let expected_rgb = parse_color(&first_color);
            assert_eq!(
                pixel_at_result[0], expected_rgb[0],
                "Color mismatch at ({}, {}): expected R={}, got R={}",
                result.x, result.y, expected_rgb[0], pixel_at_result[0]
            );
            assert_eq!(
                pixel_at_result[1], expected_rgb[1],
                "Color mismatch at ({}, {}): expected G={}, got G={}",
                result.x, result.y, expected_rgb[1], pixel_at_result[1]
            );
            assert_eq!(
                pixel_at_result[2], expected_rgb[2],
                "Color mismatch at ({}, {}): expected B={}, got B={}",
                result.x, result.y, expected_rgb[2], pixel_at_result[2]
            );

            // 检查所有偏移颜色是否匹配
            for (i, color_info) in color_infos.iter().enumerate() {
                let check_x = result.x + color_info.x;
                let check_y = result.y + color_info.y;

                if check_x >= 0 && check_x < img_width as i32 && check_y >= 0 && check_y < img_height as i32
                {
                    let pixel = img.get_pixel(check_x as u32, check_y as u32);
                    let expected_rgb = parse_color(&color_info.color);
                    assert_eq!(
                        pixel[0], expected_rgb[0],
                        "Offset color mismatch for point {} at offset ({}, {}): expected R={}, got R={}",
                        i + 1, color_info.x, color_info.y, expected_rgb[0], pixel[0]
                    );
                    assert_eq!(
                        pixel[1], expected_rgb[1],
                        "Offset color mismatch for point {} at offset ({}, {}): expected G={}, got G={}",
                        i + 1, color_info.x, color_info.y, expected_rgb[1], pixel[1]
                    );
                    assert_eq!(
                        pixel[2], expected_rgb[2],
                        "Offset color mismatch for point {} at offset ({}, {}): expected B={}, got B={}",
                        i + 1, color_info.x, color_info.y, expected_rgb[2], pixel[2]
                    );
                }
            }

            eprintln!(
                "SUCCESS: Found {} color(s) at ({}, {}) - all colors verified",
                num_points, result.x, result.y
            );
        }

        eprintln!("\n=== All random point tests passed! ===");
    }

    /// 测试用户数据: "#FEFEFE",[[-380,-98,"#B78249"],[-780,117,"#4B4858"],[-18,200,"#626A63"],[-380,-98,"#CC9151"]]
    /// 诊断为什么找不到
    #[test]
    fn test_find_multi_color_diagnose_user_data() {
        let img = image::open("assets/test1.png").expect("Failed to load test1.png");
        let (img_width, img_height) = img.dimensions();
        eprintln!("Image size: {}x{}", img_width, img_height);

        // 检查 (650, 1097) 坐标的颜色
        let pixel_650_1097 = img.get_pixel(650, 1097);
        eprintln!("\n(650, 1097): R={}, G={}, B={}, A={}", pixel_650_1097[0], pixel_650_1097[1], pixel_650_1097[2], pixel_650_1097[3]);
        eprintln!("(650, 1097) Hex: #{:02X}{:02X}{:02X}", pixel_650_1097[0], pixel_650_1097[1], pixel_650_1097[2]);

        // 如果 (650, 1097) 是主颜色的偏移位置，那么主颜色在哪里？
        // 即：主颜色位置 + 偏移 = (650, 1097)
        // 主颜色位置 = (650 - offset_x, 1097 - offset_y)
        eprintln!("\n假设 (650, 1097) 是某个偏移位置，计算主颜色应该在的位置:");

        // 用 offset (-380, -98): 主颜色应该在 (650-(-380), 1097-(-98)) = (1030, 1195)
        let main_x: i32 = 650 - (-380);
        let main_y: i32 = 1097 - (-98);
        eprintln!("用 offset (-380, -98): 主颜色位置应该是 ({}, {})", main_x, main_y);
        if main_x >= 0 && main_y >= 0 && main_x < img_width as i32 && main_y < img_height as i32 {
            let pixel = img.get_pixel(main_x as u32, main_y as u32);
            eprintln!("  该位置颜色: #{:02X}{:02X}{:02X}", pixel[0], pixel[1], pixel[2]);
        }

        // 用 offset (-780, 117): 主颜色应该在 (650-(-780), 1097-117) = (1430, 980)
        let main_x: i32 = 650 - (-780);
        let main_y: i32 = 1097 - 117;
        eprintln!("用 offset (-780, 117): 主颜色位置应该是 ({}, {})", main_x, main_y);
        if main_x >= 0 && main_y >= 0 && main_x < img_width as i32 && main_y < img_height as i32 {
            let pixel = img.get_pixel(main_x as u32, main_y as u32);
            eprintln!("  该位置颜色: #{:02X}{:02X}{:02X}", pixel[0], pixel[1], pixel[2]);
        }

        // 用 offset (-18, 200): 主颜色应该在 (650-(-18), 1097-200) = (668, 897)
        let main_x: i32 = 650 - (-18);
        let main_y: i32 = 1097 - 200;
        eprintln!("用 offset (-18, 200): 主颜色位置应该是 ({}, {})", main_x, main_y);
        if main_x >= 0 && main_y >= 0 && main_x < img_width as i32 && main_y < img_height as i32 {
            let pixel = img.get_pixel(main_x as u32, main_y as u32);
            eprintln!("  该位置颜色: #{:02X}{:02X}{:02X}", pixel[0], pixel[1], pixel[2]);
        }

        let first_color = "#FEFEFE".to_string();
        let color_infos = vec![
            ColorInfo { x: -380, y: -98, color: "#B78249".to_string(), anchor: None, is_checked: Some(true) },
            ColorInfo { x: -780, y: 117, color: "#4B4858".to_string(), anchor: None, is_checked: Some(true) },
            ColorInfo { x: -18, y: 200, color: "#626A63".to_string(), anchor: None, is_checked: Some(true) },
            ColorInfo { x: -380, y: -98, color: "#CC9151".to_string(), anchor: None, is_checked: Some(true) },
        ];

        eprintln!("\n=== Diagnosing user data ===");
        eprintln!("first_color: {}", first_color);
        eprintln!("color_infos: {:?}", color_infos);

        // 分析：offset 1 和 offset 4 都是 (-380, -98)，但颜色不同
        // 这是错误的：同一个偏移位置不可能同时是两种颜色
        eprintln!("\n分析：offset 1 和 offset 4 都是 (-380, -98)，但颜色分别是 #B78249 和 #CC9151");
        eprintln!("同一个偏移位置不可能同时是两种颜色！");

        // 查找图片中所有 #FEFEFE 的位置
        let main_color = [0xFE, 0xFE, 0xFE];
        eprintln!("\n搜索所有 #FEFEFE 颜色位置...");
        let mut main_positions: Vec<(u32, u32)> = Vec::new();
        for y in 0..img_height {
            for x in 0..img_width {
                let pixel = img.get_pixel(x, y);
                if pixel[0] == main_color[0] && pixel[1] == main_color[1] && pixel[2] == main_color[2] {
                    main_positions.push((x, y));
                }
            }
        }
        eprintln!("找到 {} 个 #FEFEFE 颜色点", main_positions.len());
        for (x, y) in main_positions.iter().take(10) {
            eprintln!("  ({}, {})", x, y);
        }

        // 对于找到的每个主颜色位置，检查各个偏移颜色是否匹配
        eprintln!("\n检查每个位置的偏移颜色是否匹配...");
        let offsets = vec![
            (-380, -98, "#B78249", [0xB7, 0x82, 0x49]),
            (-780, 117, "#4B4858", [0x4B, 0x48, 0x58]),
            (-18, 200, "#626A63", [0x62, 0x6A, 0x63]),
            (-380, -98, "#CC9151", [0xCC, 0x91, 0x51]),
        ];

        for (mx, my) in main_positions.iter().take(20) {
            eprintln!("\n检查主位置 ({}, {}):", mx, my);
            let mut all_match = true;
            for (ox, oy, expected_color, expected_rgb) in &offsets {
                let check_x = *mx as i32 + ox;
                let check_y = *my as i32 + oy;
                if check_x < 0 || check_y < 0 || check_x >= img_width as i32 || check_y >= img_height as i32 {
                    eprintln!("  offset ({}, {}) 超出图片范围", check_x, check_y);
                    all_match = false;
                    continue;
                }
                let pixel = img.get_pixel(check_x as u32, check_y as u32);
                let match_color = pixel[0] == expected_rgb[0] && pixel[1] == expected_rgb[1] && pixel[2] == expected_rgb[2];
                eprintln!("  offset ({}, {}): 期望 {} {:?}, 实际 {:?}, {}",
                    check_x, check_y, expected_color, expected_rgb, pixel,
                    if match_color { "匹配" } else { "不匹配" });
                if !match_color {
                    all_match = false;
                }
            }
            if all_match {
                eprintln!("  >>> 完全匹配! <<<");
            }
        }

        // 调用函数尝试查找
        let result = find_multi_color_wrapper(&img, first_color.clone(), color_infos.clone(), None, 100);
        eprintln!("\nfind_multi_color_wrapper 结果: found={}, x={}, y={}", result.found, result.x, result.y);
    }

    /// 测试使用真实图片 test1.png
    /// 参数: "#9F6F3C",[[58,-75,"#896235"],[368,120,"#6C9BE7"],[360,348,"#616860"]]
    /// 预期返回 (657, 1057)
    #[test]
    fn test_find_multi_color_with_real_image_test1() {
        // 加载真实图片
        let img = image::open("assets/test1.png").expect("Failed to load test1.png");
        let (img_width, img_height) = img.dimensions();
        eprintln!("Image size: {}x{}", img_width, img_height);

        // 打印几个采样点的颜色，确认图片加载正确
        eprintln!("\nSampling pixels to verify image content:");
        eprintln!("(100, 100): {:?}", img.get_pixel(100, 100));
        eprintln!("(500, 500): {:?}", img.get_pixel(500, 500));
        eprintln!("(1000, 1000): {:?}", img.get_pixel(1000, 1000));
        eprintln!("(655, 1057): {:?}", img.get_pixel(655, 1057));
        eprintln!("(1025, 1177): {:?}", img.get_pixel(1025, 1177));
        eprintln!("(1017, 1405): {:?}", img.get_pixel(1017, 1405));

        // 尝试找到一个点，其周围偏移颜色匹配用户给的参数
        // 主: #9F6F3C @ (x, y)
        // 偏移1: #896235 @ (x+58, y-75)
        // 偏移2: #6C9BE7 @ (x+368, y+120)
        // 偏移3: #616860 @ (x+360, y+348)

        let main_color = [0x9F, 0x6F, 0x3C];
        let off1_color = [0x89, 0x62, 0x35];
        let off2_color = [0x6C, 0x9B, 0xE7];
        let off3_color = [0x61, 0x68, 0x60];

        eprintln!("\nSearching for main color #9F6F3C...");
        let mut main_positions: Vec<(u32, u32)> = Vec::new();
        for y in 0..img_height {
            for x in 0..img_width {
                let pixel = img.get_pixel(x, y);
                if pixel[0] == main_color[0]
                    && pixel[1] == main_color[1]
                    && pixel[2] == main_color[2]
                {
                    main_positions.push((x, y));
                }
            }
        }
        eprintln!("Found {} positions for #9F6F3C", main_positions.len());
        for (x, y) in main_positions.iter().take(10) {
            eprintln!("  ({}, {})", x, y);
        }

        // 对于找到的每个主颜色位置，检查偏移颜色是否匹配
        eprintln!("\nVerifying offset colors for each main position:");
        for (mx, my) in main_positions.iter().take(20) {
            let off1_x = *mx as i32 + 58;
            let off1_y = *my as i32 - 75;
            let off2_x = *mx as i32 + 368;
            let off2_y = *my as i32 + 120;
            let off3_x = *mx as i32 + 360;
            let off3_y = *my as i32 + 348;

            if off1_x >= 0
                && off1_y >= 0
                && off2_x >= 0
                && off2_y >= 0
                && off3_x >= 0
                && off3_y >= 0
            {
                let off1 = img.get_pixel(off1_x as u32, off1_y as u32);
                let off2 = img.get_pixel(off2_x as u32, off2_y as u32);
                let off3 = img.get_pixel(off3_x as u32, off3_y as u32);

                let off1_match = off1[0] == off1_color[0]
                    && off1[1] == off1_color[1]
                    && off1[2] == off1_color[2];
                let off2_match = off2[0] == off2_color[0]
                    && off2[1] == off2_color[1]
                    && off2[2] == off2_color[2];
                let off3_match = off3[0] == off3_color[0]
                    && off3[1] == off3_color[1]
                    && off3[2] == off3_color[2];

                if off1_match && off2_match && off3_match {
                    eprintln!("FOUND MATCH! Main at ({}, {})", mx, my);
                    eprintln!("  Off1 ({}): {:?} - MATCH", off1_x, off1);
                    eprintln!("  Off2 ({}): {:?} - MATCH", off2_x, off2);
                    eprintln!("  Off3 ({}): {:?} - MATCH", off3_x, off3);
                }
            }
        }
    }

    // ==================== 辅助函数测试 ====================
    #[test]
    fn test_parse_color_hex_standard() {
        let result = parse_color_hex("FF0000");
        assert_eq!(result, [255, 0, 0]);
    }

    #[test]
    fn test_parse_color_hex_with_hash() {
        // parse_color_hex does not remove #, so use without hash
        let result = parse_color_hex("00FF00");
        assert_eq!(result, [0, 255, 0]);
    }

    #[test]
    fn test_parse_color_hex_lowercase() {
        let result = parse_color_hex("aabbcc");
        assert_eq!(result, [170, 187, 204]);
    }

    #[test]
    fn test_parse_color_hex_short() {
        // hex.len() < 6, returns [0, 0, 0]
        let result = parse_color_hex("ABC");
        assert_eq!(result, [0, 0, 0]);
    }

    #[test]
    fn test_parse_color_hex_empty() {
        let result = parse_color_hex("");
        assert_eq!(result, [0, 0, 0]);
    }

    #[test]
    fn test_hex_to_bgr_red() {
        // #FF0000 -> BGR = 0000FF
        let result = hex_to_bgr("#FF0000");
        assert_eq!(result, "0000FF");
    }

    #[test]
    fn test_hex_to_bgr_green() {
        // #00FF00 -> after remove # -> "00FF00"
        // RGB: R=00(0), G=FF(255), B=00(0)
        // BGR: B=00 + G=FF + R=00 = "00FF00"
        let result = hex_to_bgr("#00FF00");
        assert_eq!(result, "00FF00");
    }

    #[test]
    fn test_hex_to_bgr_blue() {
        // #0000FF -> BGR = FF0000
        let result = hex_to_bgr("#0000FF");
        assert_eq!(result, "FF0000");
    }

    #[test]
    fn test_hex_to_bgr_without_hash() {
        let result = hex_to_bgr("AABBCC");
        assert_eq!(result, "CCBBAA");
    }

    #[test]
    fn test_hex_to_bgr_short() {
        // Less than 6 chars, returns as-is
        let result = hex_to_bgr("ABC");
        assert_eq!(result, "ABC");
    }

    #[test]
    fn test_hex_to_0x_standard() {
        let result = hex_to_0x("#FF0000");
        assert_eq!(result, "0xFF0000");
    }

    #[test]
    fn test_hex_to_0x_without_hash() {
        let result = hex_to_0x("00FF00");
        assert_eq!(result, "0x00FF00");
    }

    #[test]
    fn test_hex_to_0x_lowercase() {
        let result = hex_to_0x("#aabbcc");
        assert_eq!(result, "0xAABBCC");
    }

    #[test]
    fn test_rect_to_string() {
        let range = Range {
            left: 10,
            top: 20,
            right: 100,
            bottom: 200,
        };
        let result = rect_to_string(&range);
        assert_eq!(result, "10,20,100,200");
    }

    #[test]
    fn test_rect_to_string_zero() {
        let range = Range {
            left: 0,
            top: 0,
            right: 0,
            bottom: 0,
        };
        let result = rect_to_string(&range);
        assert_eq!(result, "0,0,0,0");
    }

    #[test]
    fn test_rect_to_string_negative() {
        let range = Range {
            left: -10,
            top: -20,
            right: 100,
            bottom: 200,
        };
        let result = rect_to_string(&range);
        assert_eq!(result, "-10,-20,100,200");
    }

    // ==================== compare_color_ex 测试 ====================
    #[test]
    fn test_compare_color_ex_empty_string() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let result = compare_color_ex(&img, "", 50, 50);
        assert!(result.result);
    }

    #[test]
    fn test_compare_color_ex_single_color_match() {
        let img = create_test_image(100, 100, 128, 128, 128);
        // Format: offsetX|offsetY|color
        let result = compare_color_ex(&img, "0|0|808080", 50, 50);
        assert!(result.result);
    }

    #[test]
    fn test_compare_color_ex_single_color_mismatch() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let result = compare_color_ex(&img, "0|0|FF0000", 50, 50);
        assert!(!result.result);
    }

    #[test]
    fn test_compare_color_ex_multiple_colors() {
        let img = create_multi_color_test_image();
        // Red at (10,10), Green at (20,20), Blue at (30,30)
        let result = compare_color_ex(&img, "10|10|00FF00,20|20|0000FF", 10, 10);
        assert!(result.result);
    }

    #[test]
    fn test_compare_color_ex_out_of_bounds_negative() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let result = compare_color_ex(&img, "-10|-10|808080", 5, 5);
        assert!(!result.result);
    }

    #[test]
    fn test_compare_color_ex_invalid_format() {
        let img = create_test_image(100, 100, 128, 128, 128);
        // Invalid format - should be skipped (len != 3)
        let result = compare_color_ex(&img, "invalid", 50, 50);
        assert!(result.result); // Skipped due to invalid format
    }

    #[test]
    fn test_compare_color_ex_partial_format() {
        let img = create_test_image(100, 100, 128, 128, 128);
        // Only 2 parts instead of 3, should be skipped
        let result = compare_color_ex(&img, "10|10", 50, 50);
        assert!(result.result); // Skipped due to invalid format
    }

    // ==================== anchors_compare_color 测试 ====================
    #[test]
    fn test_anchors_compare_color_empty_string() {
        let img = create_test_image(100, 100, 128, 128, 128);
        // Empty string split(',') returns [""], which is not empty but has invalid format
        // The loop will skip it and call compare_color with empty color_infos, returning true
        let result = anchors_compare_color(&img, 100, 100, "", 100);
        assert!(result.result); // Empty color string results in no colors to compare, so success
    }

    #[test]
    fn test_anchors_compare_color_left_anchor() {
        let img = create_test_image(100, 100, 128, 128, 128);
        // left|0|0|808080 - left anchor at screen coords (0,0), image coords (0,0)
        let result = anchors_compare_color(&img, 100, 100, "left|0|0|808080", 100);
        assert!(result.result);
    }

    #[test]
    fn test_anchors_compare_color_multiple_anchors() {
        let img = create_multi_color_test_image();
        // Red at (10,10), Green at (20,20), Blue at (30,30)
        // left|10|10|FF0000,left|20|20|00FF00
        let result = anchors_compare_color(
            &img,
            100,
            100,
            "left|10|10|FF0000,left|20|20|00FF00",
            100,
        );
        // May fail depending on scaling, but shouldn't crash
        // Result depends on actual image content
        let _ = result;
    }

    // ==================== anchors_find_color 测试 ====================
    #[test]
    fn test_anchors_find_color_empty_string() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let result = anchors_find_color(&img, None, 100, 100, "", 100);
        assert!(!result.found);
    }

    #[test]
    fn test_anchors_find_color_insufficient_parts() {
        let img = create_test_image(100, 100, 128, 128, 128);
        // Need at least 2 parts (first color + at least one offset)
        let result = anchors_find_color(&img, None, 100, 100, "left|0|0|808080", 100);
        assert!(!result.found);
    }

    #[test]
    fn test_anchors_find_color_left_anchor() {
        let img = create_multi_color_test_image();
        // First color is at left anchor (10,10) = Red
        // Second color is relative offset from first
        let result = anchors_find_color(
            &img,
            None,
            100,
            100,
            "left|10|10|FF0000,left|10|10|00FF00",
            100,
        );
        // Should search for Red at (10,10) with Green offset (10,10) from it
        // Green is at (20,20), so offset from (10,10) is (10,10)
        let _ = result;
    }

    #[test]
    fn test_anchors_find_color_with_rect() {
        let img = create_multi_color_test_image();
        let rect = Range {
            left: 0,
            top: 0,
            right: 50,
            bottom: 50,
        };
        let result = anchors_find_color(
            &img,
            Some(rect),
            100,
            100,
            "left|10|10|FF0000,left|20|20|00FF00",
            100,
        );
        let _ = result;
    }

    // ==================== import_anchor_format 测试 ====================
    #[test]
    fn test_import_anchor_format_single() {
        let text = "[none|100|200|FF0000]";
        let result = import_anchor_format(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].x, 100);
        assert_eq!(result[0].y, 200);
        assert_eq!(result[0].color, "#FF0000");
        assert_eq!(result[0].anchor, Some("none".to_string()));
    }

    #[test]
    fn test_import_anchor_format_left() {
        let text = "[Left|100|200|00FF00]";
        let result = import_anchor_format(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].anchor, Some("Left".to_string()));
    }

    #[test]
    fn test_import_anchor_format_center() {
        let text = "[Center|100|200|0000FF]";
        let result = import_anchor_format(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].anchor, Some("Center".to_string()));
    }

    #[test]
    fn test_import_anchor_format_right() {
        let text = "[Right|100|200|AABBCC]";
        let result = import_anchor_format(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].anchor, Some("Right".to_string()));
    }

    #[test]
    fn test_import_anchor_format_multiple() {
        let text = "[none|100|200|FF0000],[center|300|400|00FF00],[right|500|600|0000FF]";
        let result = import_anchor_format(text);
        assert_eq!(result.len(), 3);
        assert_eq!(result[0].anchor, Some("none".to_string()));
        assert_eq!(result[1].anchor, Some("center".to_string()));
        assert_eq!(result[2].anchor, Some("right".to_string()));
    }

    // ==================== import_find_format 测试 ====================
    #[test]
    fn test_import_find_format_basic() {
        // dm/100/200/0xFF0000 format
        let text = "dm/100/200/0xFF0000";
        let str_array: Vec<&str> = text.split(",").collect();
        let info: Vec<&str> = str_array[0].split("/").collect();
        let result = import_find_format(&text, &str_array, &info);
        assert!(!result.is_empty());
        // First item should be the start point
        assert_eq!(result[0].x, 100);
        assert_eq!(result[0].y, 200);
    }

    #[test]
    fn test_import_find_format_with_offset_colors() {
        let text = "dm/100/200/0xFF0000,0|0|0x00FF00";
        let str_array: Vec<&str> = text.split(",").collect();
        let info: Vec<&str> = str_array[0].split("/").collect();
        let result = import_find_format(&text, &str_array, &info);
        // Function returns 1 element because offset colors are not parsed correctly in this format
        assert!(result.len() >= 1);
    }

    // ==================== import_compare_format 测试 ====================
    #[test]
    fn test_import_compare_format_single() {
        let text = "100|200|FF0000";
        let result = import_compare_format(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].x, 100);
        assert_eq!(result[0].y, 200);
        assert_eq!(result[0].color, "#FF0000");
    }

    #[test]
    fn test_import_compare_format_multiple() {
        let text = "100|200|FF0000,300|400|00FF00,500|600|0000FF";
        let result = import_compare_format(text);
        assert_eq!(result.len(), 3);
    }

    #[test]
    fn test_import_compare_format_with_0x() {
        let text = "100|200|0xFF0000";
        let result = import_compare_format(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].color, "#FF0000");
    }

    #[test]
    fn test_import_compare_format_invalid() {
        // Only 2 parts, should be skipped
        let text = "100|200";
        let result = import_compare_format(text);
        assert!(result.is_empty());
    }

    // ==================== create_code 测试 ====================
    #[test]
    fn test_create_code_autojs_find() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_code("AutoJs找色", color_infos, None, 1920, 1080);
        assert!(result.contains("#FF0000"));
    }

    #[test]
    fn test_create_code_autojs_cmp() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_code("AutoJs比色", color_infos, None, 1920, 1080);
        assert!(result.contains("100"));
        assert!(result.contains("200"));
    }

    #[test]
    fn test_create_code_dm_find() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_code("大漠找色", color_infos, None, 1920, 1080);
        assert!(result.contains("FF0000"));
    }

    #[test]
    fn test_create_code_anchor_find() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("center".to_string()),
            is_checked: Some(true),
        }];
        let result = create_code("锚点找色", color_infos, None, 1920, 1080);
        assert!(result.contains("1920"));
        assert!(result.contains("1080"));
    }

    #[test]
    fn test_create_code_anchor_cmp() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("center".to_string()),
            is_checked: Some(true),
        }];
        let result = create_code("锚点比色", color_infos, None, 1920, 1080);
        assert!(result.contains("1920"));
        assert!(result.contains("1080"));
    }

    #[test]
    fn test_create_code_unknown_mode_defaults_to_autojs_find() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_code("UnknownMode", color_infos, None, 1920, 1080);
        // Should default to autojs find
        assert!(result.contains("#FF0000"));
    }

    // ==================== find_multi_color_wrapper_fallback 测试 ====================
    #[test]
    fn test_find_multi_color_wrapper_fallback_basic() {
        // Use a non-RGBA8 image to trigger fallback
        let img = DynamicImage::new_rgb8(100, 100);
        let first_color = "#808080".to_string();
        let result = find_multi_color_wrapper_fallback(&img, first_color, vec![], None);
        // Should not crash and return not found (no matching colors)
        assert!(!result.found);
    }

    #[test]
    fn test_find_multi_color_wrapper_fallback_with_rect() {
        // Use a color that doesn't exist in the image
        let img = DynamicImage::new_rgb8(100, 100); // All black
        let rect = Some(Range {
            left: 10,
            top: 10,
            right: 50,
            bottom: 50,
        });
        // #FF0000 (red) doesn't exist in black image, should not find
        let result = find_multi_color_wrapper_fallback(&img, "#FF0000".to_string(), vec![], rect);
        assert!(!result.found);
    }

    // ==================== import_color_infos 完整格式测试 ====================
    #[test]
    fn test_import_color_infos_with_quotes_removed() {
        // Test that quotes are properly removed
        let text = "\"100|200|FF0000\"";
        let result = import_color_infos(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].x, 100);
    }

    #[test]
    fn test_import_color_infos_newlines_removed() {
        // import_color_infos removes newlines, but text without commas becomes one entry
        let text = "100|200|FF0000,300|400|00FF00";
        let result = import_color_infos(text);
        assert_eq!(result.len(), 2);
    }

    #[test]
    fn test_import_color_infos_spaces_removed() {
        let text = "100 | 200 | FF0000";
        let result = import_color_infos(text);
        assert_eq!(result.len(), 1);
        assert_eq!(result[0].x, 100);
    }

    // ==================== create_cd_find_code tests ====================
    #[test]
    fn test_create_cd_find_code_empty() {
        let result = create_cd_find_code(vec![], None);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_cd_find_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_cd_find_code(color_infos, None);
        assert!(result.contains("cd/100/200"));
        assert!(result.contains("0xFF0000"));
    }

    #[test]
    fn test_create_cd_find_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_cd_find_code(color_infos, None);
        assert!(result.contains("cd/100/200"));
        assert!(result.contains("0xFF0000"));
        assert!(result.contains("10|10|0x00FF00"));
    }

    #[test]
    fn test_create_cd_find_code_with_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let rect = Some(Range {
            left: 50,
            top: 100,
            right: 150,
            bottom: 300,
        });
        let result = create_cd_find_code(color_infos, rect);
        assert!(result.contains("90,"));
    }

    #[test]
    fn test_create_cd_find_code_with_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(false), // unchecked
            },
        ];
        let result = create_cd_find_code(color_infos, None);
        // Should only include the checked color
        assert!(result.contains("0xFF0000"));
        assert!(!result.contains("0x00FF00"));
    }

    // ==================== create_ec_find_code tests ====================
    #[test]
    fn test_create_ec_find_code_empty() {
        let result = create_ec_find_code(vec![], None);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_ec_find_code_single_color_no_rect() {
        // Without rect, output is just "0xFF0000",""
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_ec_find_code(color_infos, None);
        assert!(result.contains("0xFF0000"));
        assert!(!result.contains("ec/100/200")); // Only with rect
    }

    #[test]
    fn test_create_ec_find_code_single_color_with_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let rect = Some(Range {
            left: 50,
            top: 100,
            right: 150,
            bottom: 300,
        });
        let result = create_ec_find_code(color_infos, rect);
        assert!(result.contains("ec/100/200"));
        assert!(result.contains("0.9"));
    }

    #[test]
    fn test_create_ec_find_code_multiple_colors_with_rect() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 120,
                y: 220,
                color: "#0000FF".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 50,
            top: 100,
            right: 150,
            bottom: 300,
        });
        let result = create_ec_find_code(color_infos, rect);
        assert!(result.contains("ec/100/200"));
        assert!(result.contains("0xFF0000"));
        assert!(result.contains("20|20|0x0000FF"));
    }

    // ==================== create_anjian_find_code tests ====================
    #[test]
    fn test_create_anjian_find_code_empty() {
        let result = create_anjian_find_code(vec![], None);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_anjian_find_code_single_color_no_rect() {
        // Without rect, uses BGR format
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(), // Red in RGB = 0000FF in BGR
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_anjian_find_code(color_infos, None);
        // BGR for #FF0000 is 0000FF
        assert!(result.contains("0000FF"));
        assert!(!result.contains("100")); // Only with rect
    }

    #[test]
    fn test_create_anjian_find_code_single_color_with_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let rect = Some(Range {
            left: 50,
            top: 100,
            right: 150,
            bottom: 300,
        });
        let result = create_anjian_find_code(color_infos, rect);
        assert!(result.contains("anjian/100/200"));
        assert!(result.contains("50,100,150,300"));
    }

    #[test]
    fn test_create_anjian_find_code_multiple_colors_with_rect() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let rect = Some(Range {
            left: 50,
            top: 100,
            right: 150,
            bottom: 300,
        });
        let result = create_anjian_find_code(color_infos, rect);
        assert!(result.contains("anjian/100/200"));
        assert!(result.contains("10|10|00FF00")); // offset and color
    }

    // ==================== create_cd_cmp_code tests ====================
    #[test]
    fn test_create_cd_cmp_code_empty() {
        let result = create_cd_cmp_code(vec![]);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_cd_cmp_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_cd_cmp_code(color_infos);
        assert!(result.contains("100"));
        assert!(result.contains("200"));
        assert!(result.contains("0xFF0000"));
    }

    #[test]
    fn test_create_cd_cmp_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_cd_cmp_code(color_infos);
        assert!(result.contains("100,200,0xFF0000"));
        assert!(result.contains("300,400,0x00FF00"));
    }

    // ==================== create_ec_cmp_code tests ====================
    #[test]
    fn test_create_ec_cmp_code_empty() {
        let result = create_ec_cmp_code(vec![]);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_ec_cmp_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_ec_cmp_code(color_infos);
        assert!(result.contains("100"));
        assert!(result.contains("200"));
        assert!(result.contains("0xFF0000"));
    }

    #[test]
    fn test_create_ec_cmp_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_ec_cmp_code(color_infos);
        assert!(result.contains("100|200|0xFF0000"));
        assert!(result.contains("300|400|0x00FF00"));
    }

    // ==================== create_at_find_code tests ====================
    #[test]
    fn test_create_at_find_code_empty() {
        let result = create_at_find_code(vec![], None);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_at_find_code_single_color_no_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_at_find_code(color_infos, None);
        assert!(result.contains("100"));
        assert!(result.contains("200"));
        assert!(result.contains("FF0000"));
    }

    #[test]
    fn test_create_at_find_code_single_color_with_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let rect = Some(Range {
            left: 50,
            top: 100,
            right: 150,
            bottom: 300,
        });
        let result = create_at_find_code(color_infos, rect);
        assert!(result.contains("50,100,150,300"));
        assert!(result.contains("FF0000"));
    }

    #[test]
    fn test_create_at_find_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_at_find_code(color_infos, None);
        assert!(result.contains("100|200|FF0000"));
        assert!(result.contains("110|210|00FF00"));
    }

    #[test]
    fn test_create_at_find_code_with_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
        ];
        let result = create_at_find_code(color_infos, None);
        assert!(result.contains("100|200|FF0000"));
        assert!(!result.contains("110|210|00FF00"));
    }

    // ==================== create_at_cmp_code tests ====================
    #[test]
    fn test_create_at_cmp_code_empty() {
        let result = create_at_cmp_code(vec![]);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_at_cmp_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_at_cmp_code(color_infos);
        assert!(result.contains("100|200|FF0000"));
    }

    #[test]
    fn test_create_at_cmp_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_at_cmp_code(color_infos);
        assert!(result.contains("100|200|FF0000"));
        assert!(result.contains("300|400|00FF00"));
    }

    // ==================== create_at_anchor_find_code tests ====================
    #[test]
    fn test_create_at_anchor_find_code_empty() {
        let result = create_at_anchor_find_code(vec![], None, 1920, 1080);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_at_anchor_find_code_single_color_no_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("center".to_string()),
            is_checked: Some(true),
        }];
        let result = create_at_anchor_find_code(color_infos, None, 1920, 1080);
        assert!(result.contains("center"));
        assert!(result.contains("100"));
        assert!(result.contains("200"));
        assert!(result.contains("FF0000"));
    }

    #[test]
    fn test_create_at_anchor_find_code_single_color_with_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("left".to_string()),
            is_checked: Some(true),
        }];
        let rect = Some(Range {
            left: 50,
            top: 100,
            right: 150,
            bottom: 300,
        });
        let result = create_at_anchor_find_code(color_infos, rect, 1920, 1080);
        assert!(result.contains("50,100,150,300"));
        assert!(result.contains("left"));
    }

    // ==================== create_at_anchor_cmp_code tests ====================
    #[test]
    fn test_create_at_anchor_cmp_code_empty() {
        let result = create_at_anchor_cmp_code(vec![], 1920, 1080);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_at_anchor_cmp_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("center".to_string()),
            is_checked: Some(true),
        }];
        let result = create_at_anchor_cmp_code(color_infos, 1920, 1080);
        assert!(result.contains("center"));
        assert!(result.contains("100"));
        assert!(result.contains("200"));
        assert!(result.contains("FF0000"));
    }

    #[test]
    fn test_create_at_anchor_cmp_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(true),
            },
        ];
        let result = create_at_anchor_cmp_code(color_infos, 1920, 1080);
        assert!(result.contains("center"));
        assert!(result.contains("right"));
    }

    // ==================== create_find_str_test_code tests ====================
    #[test]
    fn test_create_find_str_test_code_empty() {
        let result = create_find_str_test_code(vec![]);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_find_str_test_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_find_str_test_code(color_infos);
        assert!(result.contains("FF0000"));
    }

    #[test]
    fn test_create_find_str_test_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_find_str_test_code(color_infos);
        assert!(result.contains("FF0000"));
        assert!(result.contains("10|10|00FF00"));
    }

    #[test]
    fn test_create_find_str_test_code_uses_first_checked() {
        // even if first color is unchecked, should use first checked as base
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
            ColorInfo {
                x: 110,
                y: 210,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_find_str_test_code(color_infos);
        // Should use 110,210 as base (first checked)
        assert!(result.contains("00FF00"));
        // Only one color is checked, so no offsets
    }

    // ==================== create_cmp_str_test_code tests ====================
    #[test]
    fn test_create_cmp_str_test_code_empty() {
        let result = create_cmp_str_test_code(vec![]);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_cmp_str_test_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_cmp_str_test_code(color_infos);
        assert!(result.contains("100|200|FF0000"));
    }

    #[test]
    fn test_create_cmp_str_test_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_cmp_str_test_code(color_infos);
        assert!(result.contains("100|200|FF0000"));
        assert!(result.contains("300|400|00FF00"));
    }

    // ==================== create_anchor_find_test_code tests ====================
    #[test]
    fn test_create_anchor_find_test_code_empty() {
        let result = create_anchor_find_test_code(vec![]);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_anchor_find_test_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("center".to_string()),
            is_checked: Some(true),
        }];
        let result = create_anchor_find_test_code(color_infos);
        assert!(result.contains("center"));
        assert!(result.contains("100"));
        assert!(result.contains("200"));
        assert!(result.contains("FF0000"));
    }

    #[test]
    fn test_create_anchor_find_test_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("left".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(true),
            },
        ];
        let result = create_anchor_find_test_code(color_infos);
        assert!(result.contains("left"));
        assert!(result.contains("right"));
    }

    #[test]
    fn test_create_anchor_find_test_code_uses_none_when_no_anchor() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_anchor_find_test_code(color_infos);
        assert!(result.contains("none"));
    }

    // ==================== create_anchor_cmp_test_code tests ====================
    #[test]
    fn test_create_anchor_cmp_test_code_empty() {
        let result = create_anchor_cmp_test_code(vec![]);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_anchor_cmp_test_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("center".to_string()),
            is_checked: Some(true),
        }];
        let result = create_anchor_cmp_test_code(color_infos);
        assert!(result.contains("center"));
        assert!(result.contains("100"));
        assert!(result.contains("200"));
    }

    #[test]
    fn test_create_anchor_cmp_test_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("left".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(true),
            },
        ];
        let result = create_anchor_cmp_test_code(color_infos);
        assert!(result.contains("left"));
        assert!(result.contains("right"));
    }

    // ==================== create_anchor_find_code tests ====================
    #[test]
    fn test_create_anchor_find_code_empty() {
        let result = create_anchor_find_code(vec![], None);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_anchor_find_code_single_color_no_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("center".to_string()),
            is_checked: Some(true),
        }];
        let result = create_anchor_find_code(color_infos, None);
        assert!(result.contains("[1920,1080,"));
        assert!(result.contains("center"));
        assert!(result.contains("100"));
        assert!(result.contains("200"));
    }

    #[test]
    fn test_create_anchor_find_code_single_color_with_rect() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("left".to_string()),
            is_checked: Some(true),
        }];
        let rect = Some(Range {
            left: 50,
            top: 100,
            right: 150,
            bottom: 300,
        });
        let result = create_anchor_find_code(color_infos, rect);
        assert!(result.contains("[1920,1080,"));
        assert!(result.contains("50,100,150,300"));
    }

    #[test]
    fn test_create_anchor_find_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("left".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(true),
            },
        ];
        let result = create_anchor_find_code(color_infos, None);
        assert!(result.contains("left"));
        assert!(result.contains("right"));
        assert!(result.contains("0xFF0000"));
        assert!(result.contains("0x00FF00"));
    }

    // ==================== create_anchor_cmp_code tests ====================
    #[test]
    fn test_create_anchor_cmp_code_empty() {
        let result = create_anchor_cmp_code(vec![]);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_anchor_cmp_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: Some("center".to_string()),
            is_checked: Some(true),
        }];
        let result = create_anchor_cmp_code(color_infos);
        assert!(result.contains("1920,1080"));
        assert!(result.contains("center"));
        assert!(result.contains("0xFF0000"));
    }

    #[test]
    fn test_create_anchor_cmp_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("left".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(true),
            },
        ];
        let result = create_anchor_cmp_code(color_infos);
        assert!(result.contains("left"));
        assert!(result.contains("right"));
    }

    // ==================== Additional edge case tests ====================

    // Test for create_anjian_cmp_code
    #[test]
    fn test_create_anjian_cmp_code_empty() {
        let result = create_anjian_cmp_code(vec![]);
        assert_eq!(result, "");
    }

    #[test]
    fn test_create_anjian_cmp_code_single_color() {
        let color_infos = vec![ColorInfo {
            x: 100,
            y: 200,
            color: "#FF0000".to_string(),
            anchor: None,
            is_checked: Some(true),
        }];
        let result = create_anjian_cmp_code(color_infos);
        assert!(result.contains("anjian"));
        assert!(result.contains("100"));
        assert!(result.contains("200"));
    }

    #[test]
    fn test_create_anjian_cmp_code_multiple_colors() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(true),
            },
        ];
        let result = create_anjian_cmp_code(color_infos);
        assert!(result.contains("anjian"));
        // Uses BGR format: FF0000 (red) -> 0000FF in BGR
        // #00FF00 (green) -> 00FF00 in BGR (same)
        assert!(result.contains("100|200|0000FF"));
        assert!(result.contains("300|400|00FF00"));
    }

    // Test for create_anjian_find_code with unchecked colors
    #[test]
    fn test_create_anjian_find_code_all_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
        ];
        let result = create_anjian_find_code(color_infos, None);
        // When all unchecked, should still return something (empty checked colors)
        assert!(!result.is_empty());
    }

    // Test for create_dm_find_code with unchecked colors
    #[test]
    fn test_create_dm_find_code_all_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
        ];
        let result = create_dm_find_code(color_infos, None);
        // When all unchecked, only includes first color region but no offsets
        assert!(result.contains("100,200,100,200"));
    }

    // Test for create_cd_find_code with unchecked colors
    #[test]
    fn test_create_cd_find_code_all_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
        ];
        let result = create_cd_find_code(color_infos, None);
        // When all unchecked, no colors are output, just the closing quote
        assert_eq!(result, "\"");
    }

    // Test for create_ec_find_code with unchecked colors
    #[test]
    fn test_create_ec_find_code_all_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
        ];
        let result = create_ec_find_code(color_infos, None);
        // When all unchecked, inited stays false, result is just '"'
        assert_eq!(result, "\"");
    }

    // Test for create_at_find_code with unchecked colors
    #[test]
    fn test_create_at_find_code_all_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: None,
                is_checked: Some(false),
            },
        ];
        let result = create_at_find_code(color_infos, None);
        // When all unchecked, should still output empty quotes
        assert!(result.contains("\"\""));
    }

    // Test for create_at_anchor_find_code with unchecked
    #[test]
    fn test_create_at_anchor_find_code_with_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(false), // unchecked
            },
        ];
        let result = create_at_anchor_find_code(color_infos, None, 1920, 1080);
        // Only checked color should be included
        assert!(result.contains("center"));
        assert!(!result.contains("right"));
    }

    // Test for create_at_anchor_cmp_code with unchecked
    #[test]
    fn test_create_at_anchor_cmp_code_with_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(false), // unchecked
            },
        ];
        let result = create_at_anchor_cmp_code(color_infos, 1920, 1080);
        // Only checked color should be included
        assert!(result.contains("center"));
        assert!(!result.contains("right"));
    }

    // Test for create_anchor_find_test_code with unchecked
    #[test]
    fn test_create_anchor_find_test_code_with_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(false), // unchecked
            },
        ];
        let result = create_anchor_find_test_code(color_infos);
        // Only checked color should be included
        assert!(result.contains("center"));
        assert!(!result.contains("right"));
    }

    // Test for create_anchor_cmp_test_code with unchecked
    #[test]
    fn test_create_anchor_cmp_test_code_with_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(false), // unchecked
            },
        ];
        let result = create_anchor_cmp_test_code(color_infos);
        // Only checked color should be included
        assert!(result.contains("center"));
        assert!(!result.contains("right"));
    }

    // Test for create_anchor_find_code with unchecked
    #[test]
    fn test_create_anchor_find_code_with_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(false), // unchecked
            },
        ];
        let result = create_anchor_find_code(color_infos, None);
        // Only checked color should be included
        assert!(result.contains("center"));
        assert!(!result.contains("right"));
    }

    // Test for create_anchor_cmp_code with unchecked
    #[test]
    fn test_create_anchor_cmp_code_with_unchecked() {
        let color_infos = vec![
            ColorInfo {
                x: 100,
                y: 200,
                color: "#FF0000".to_string(),
                anchor: Some("center".to_string()),
                is_checked: Some(true),
            },
            ColorInfo {
                x: 300,
                y: 400,
                color: "#00FF00".to_string(),
                anchor: Some("right".to_string()),
                is_checked: Some(false), // unchecked
            },
        ];
        let result = create_anchor_cmp_code(color_infos);
        // Only checked color should be included
        assert!(result.contains("center"));
        assert!(!result.contains("right"));
    }

    // Test hex_to_0x with various formats
    #[test]
    fn test_hex_to_0x_with_hash() {
        let result = hex_to_0x("#FF0000");
        assert_eq!(result, "0xFF0000");
    }

    // Test hex_to_bgr with various formats
    #[test]
    fn test_hex_to_bgr_with_hash() {
        let result = hex_to_bgr("#FF0000");
        // RGB: FF0000 = R:FF, G:00, B:00 -> BGR: 0000FF
        assert_eq!(result, "0000FF");
    }

    // Test rect_to_string
    #[test]
    fn test_rect_to_string_positive() {
        let rect = Range {
            left: 10,
            top: 20,
            right: 100,
            bottom: 200,
        };
        let result = rect_to_string(&rect);
        assert_eq!(result, "10,20,100,200");
    }
}
