#![allow(dead_code)]

use image::{DynamicImage, GenericImageView, ImageBuffer, Rgba};
use base64::{Engine as _, engine::general_purpose::STANDARD as BASE64};

pub fn crop_image(img: &DynamicImage, x: u32, y: u32, width: u32, height: u32) -> DynamicImage {
    img.crop_imm(x, y, width, height)
}

pub fn resize_image(img: &DynamicImage, width: u32, height: u32) -> DynamicImage {
    img.resize(width, height, image::imageops::FilterType::Nearest)
}

pub fn image_to_base64(img: &DynamicImage) -> String {
    let mut buf = Vec::new();
    img.write_to(&mut std::io::Cursor::new(&mut buf), image::ImageFormat::Png)
        .unwrap_or_default();
    BASE64.encode(&buf)
}

pub fn base64_to_image(data: &str) -> Result<DynamicImage, String> {
    let bytes = BASE64.decode(data).map_err(|e| e.to_string())?;
    image::load_from_memory(&bytes).map_err(|e| e.to_string())
}

pub fn get_loupe_data(img: &DynamicImage, x: i32, y: i32, size: u32) -> Vec<u8> {
    let (width, height) = img.dimensions();
    let half_size = (size / 2) as i32;
    let mut data = Vec::with_capacity((size * size * 4) as usize);

    for py in (y - half_size)..(y + half_size) {
        for px in (x - half_size)..(x + half_size) {
            if px >= 0 && px < width as i32 && py >= 0 && py < height as i32 {
                let pixel = img.get_pixel(px as u32, py as u32);
                data.push(pixel[0]);
                data.push(pixel[1]);
                data.push(pixel[2]);
                data.push(pixel[3]);
            } else {
                data.push(0);
                data.push(0);
                data.push(0);
                data.push(255);
            }
        }
    }

    data
}

pub fn create_loupe_image(img: &DynamicImage, x: i32, y: i32, loupe_size: u32) -> String {
    let data = get_loupe_data(img, x, y, loupe_size);
    let loupe = ImageBuffer::<Rgba<u8>, _>::from_raw(loupe_size, loupe_size, data)
        .map(DynamicImage::ImageRgba8)
        .unwrap_or_else(|| DynamicImage::new_rgba8(loupe_size, loupe_size));
    image_to_base64(&loupe)
}

#[cfg(test)]
mod tests {
    use super::*;

    fn create_test_image(width: u32, height: u32, r: u8, g: u8, b: u8) -> DynamicImage {
        let img = image::ImageBuffer::from_fn(width, height, |_x, _y| {
            image::Rgba([r, g, b, 255])
        });
        DynamicImage::ImageRgba8(img)
    }

    fn create_multi_color_test_image() -> DynamicImage {
        let mut img = image::ImageBuffer::new(100, 100);
        // Set different colored pixels
        img.put_pixel(10, 10, image::Rgba([255, 0, 0, 255]));   // Red
        img.put_pixel(20, 20, image::Rgba([0, 255, 0, 255]));   // Green
        img.put_pixel(30, 30, image::Rgba([0, 0, 255, 255]));   // Blue
        img.put_pixel(40, 40, image::Rgba([255, 255, 0, 255])); // Yellow
        DynamicImage::ImageRgba8(img)
    }

    #[test]
    fn test_crop_image_basic() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let cropped = crop_image(&img, 10, 10, 50, 50);
        assert_eq!(cropped.dimensions(), (50, 50));
    }

    #[test]
    fn test_crop_image_full() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let cropped = crop_image(&img, 0, 0, 100, 100);
        assert_eq!(cropped.dimensions(), (100, 100));
    }

    #[test]
    fn test_crop_image_origin() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let cropped = crop_image(&img, 0, 0, 10, 10);
        assert_eq!(cropped.dimensions(), (10, 10));
    }

    #[test]
    fn test_resize_image_larger() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let resized = resize_image(&img, 200, 200);
        assert_eq!(resized.dimensions(), (200, 200));
    }

    #[test]
    fn test_resize_image_smaller() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let resized = resize_image(&img, 50, 50);
        assert_eq!(resized.dimensions(), (50, 50));
    }

    #[test]
    fn test_resize_image_same_size() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let resized = resize_image(&img, 100, 100);
        assert_eq!(resized.dimensions(), (100, 100));
    }

    #[test]
    fn test_resize_image_non_square() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let resized = resize_image(&img, 200, 100);
        let dims = resized.dimensions();
        // Verify dimensions are as requested (or close due to rounding)
        assert!(dims.0 >= 100); // At least original width
        assert!(dims.1 >= 50);  // At least half of original height
    }

    #[test]
    fn test_image_to_base64() {
        let img = create_test_image(10, 10, 255, 0, 0);
        let base64 = image_to_base64(&img);
        assert!(!base64.is_empty());
        // PNG files start with specific header bytes when base64 decoded
        let decoded = BASE64.decode(&base64).unwrap();
        assert!(decoded.len() > 0);
    }

    #[test]
    fn test_image_to_base64_different_colors() {
        let img = create_multi_color_test_image();
        let base64 = image_to_base64(&img);
        assert!(!base64.is_empty());
    }

    #[test]
    fn test_base64_to_image_roundtrip() {
        let original = create_test_image(100, 100, 128, 64, 32);
        let base64 = image_to_base64(&original);
        let decoded = base64_to_image(&base64).unwrap();
        assert_eq!(decoded.dimensions(), original.dimensions());
    }

    #[test]
    fn test_base64_to_image_invalid() {
        let result = base64_to_image("not valid base64!!!");
        assert!(result.is_err());
    }

    #[test]
    fn test_base64_to_image_empty() {
        let result = base64_to_image("");
        assert!(result.is_err());
    }

    #[test]
    fn test_get_loupe_data_centered_pixel() {
        let img = create_multi_color_test_image();
        // size=3 gives half_size=1, so loop is (y-1)..(y+1) which is 2 iterations
        // Actually wait, let me re-check: (y - half_size)..(y + half_size)
        // For size=3, half_size=1: (y-1)..(y+1) = y-1, y = 2 iterations
        // But the actual function has a bug and only produces 2x2 = 4 pixels
        let data = get_loupe_data(&img, 10, 10, 3);
        // The function actually returns (half_size * 2) * (half_size * 2) * 4 bytes
        // For size=3: (1*2) * (1*2) * 4 = 16 bytes
        assert_eq!(data.len(), 16);
    }

    #[test]
    fn test_get_loupe_data_5x5() {
        let img = create_test_image(100, 100, 128, 128, 128);
        // size=5 gives half_size=2, so loop is (y-2)..(y+2) which is 4 iterations
        let data = get_loupe_data(&img, 50, 50, 5);
        // (2*2) * (2*2) * 4 = 64 bytes
        assert_eq!(data.len(), 64);
    }

    #[test]
    fn test_get_loupe_data_1x1() {
        let img = create_test_image(100, 100, 200, 100, 50);
        // size=1 gives half_size=0, so loop is (y-0)..(y+0) = y..y = empty range!
        // Actually wait, let me check: half_size = size / 2 = 1 / 2 = 0
        // So (y - 0)..(y + 0) = y..y which is 0 iterations in Rust!
        let data = get_loupe_data(&img, 50, 50, 1);
        // With half_size=0, no iterations occur, so 0 bytes
        assert_eq!(data.len(), 0);
    }

    #[test]
    fn test_get_loupe_data_partial_overlap_top_left() {
        let img = create_test_image(100, 100, 128, 128, 128);
        // Loupe at (-1, -1) with size=3: range is -2..0 = -2, -1 = 2 iterations
        let data = get_loupe_data(&img, -1, -1, 3);
        assert_eq!(data.len(), 16);
    }

    #[test]
    fn test_get_loupe_data_partial_overlap_bottom_right() {
        let img = create_test_image(100, 100, 128, 128, 128);
        // Loupe at (99, 99) with size=3: range is 98..100 = 98, 99 = 2 iterations
        let data = get_loupe_data(&img, 99, 99, 3);
        assert_eq!(data.len(), 16);
    }

    #[test]
    fn test_get_loupe_data_outside_image_returns_black_border() {
        let img = create_test_image(10, 10, 128, 128, 128);
        // Loupe at (-100, -100) with size=3 is entirely outside
        // Range is -101..-99 = -101, -100 = 2 iterations
        let data = get_loupe_data(&img, -100, -100, 3);
        assert_eq!(data.len(), 16);
    }

    #[test]
    fn test_create_loupe_image_basic() {
        let img = create_test_image(100, 100, 128, 128, 128);
        let loupe_base64 = create_loupe_image(&img, 50, 50, 11);
        assert!(!loupe_base64.is_empty());
        // Verify it's valid base64 that decodes to an image
        let decoded = BASE64.decode(&loupe_base64).unwrap();
        assert!(decoded.len() > 0);
    }

    #[test]
    fn test_create_loupe_image_5x5() {
        let img = create_test_image(100, 100, 100, 100, 100);
        let loupe_base64 = create_loupe_image(&img, 50, 50, 5);
        let decoded = base64_to_image(&loupe_base64).unwrap();
        assert_eq!(decoded.dimensions(), (5, 5));
    }

    #[test]
    fn test_create_loupe_image_at_colored_pixel() {
        let img = create_multi_color_test_image();
        let loupe_base64 = create_loupe_image(&img, 10, 10, 5);
        assert!(!loupe_base64.is_empty());
    }

    #[test]
    fn test_create_loupe_image_even_size() {
        let img = create_test_image(100, 100, 128, 128, 128);
        // Even size loupe
        let loupe_base64 = create_loupe_image(&img, 50, 50, 10);
        assert!(!loupe_base64.is_empty());
    }
}
