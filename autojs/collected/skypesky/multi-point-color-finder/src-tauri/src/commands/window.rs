/// Set the window background color (macOS only)
#[tauri::command]
#[cfg(target_os = "macos")]
#[allow(deprecated)]
pub fn set_window_bg_color(app: tauri::AppHandle, r: f64, g: f64, b: f64, a: f64) {
    use cocoa::appkit::{NSColor, NSWindow};
    use cocoa::base::{id, nil};
    use tauri::Manager;

    if let Some(window) = app.get_webview_window("main") {
        unsafe {
            let ns_win: id = window.ns_window().expect("failed to get NSWindow") as id;
            let color = NSColor::colorWithRed_green_blue_alpha_(nil, r, g, b, a);
            ns_win.setBackgroundColor_(color);
        }
        tracing::debug!("[set_window_bg_color] Set to ({}, {}, {}, {})", r, g, b, a);
    }
}

#[tauri::command]
#[cfg(not(target_os = "macos"))]
#[allow(deprecated)]
pub fn set_window_bg_color(_app: tauri::AppHandle, _r: f64, _g: f64, _b: f64, _a: f64) {
    // No-op on non-macOS platforms
}

