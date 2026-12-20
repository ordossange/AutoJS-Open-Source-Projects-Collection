"""
Mouse macro recorder/replayer for clicks and wheel scrolling.

Install:
  pip install pynput pywinauto

Run:
  python mouse_macro_recorder.py

How to use:
  1. Click "Start recording".
  2. Move the mouse to the target app during the 3-second countdown.
  3. Do the mouse clicks and wheel scrolling once.
  3. Press F8 to stop recording.
  4. Set repeat count.
  5. Click "Replay".

During replay:
  - The app gives you a countdown before replay starts.
  - Press F9 at any time to abort replay.

Auto page mode:
  - On the WeCom evaluation list page, it finds the first visible "评价" link.
  - It opens that form, replays the recorded macro once, clicks refresh, then repeats.
  - After one page is done, it can click the next page number and continue.

Only mouse clicks and mouse-wheel scrolling are recorded. Mouse movement is not
recorded except for the cursor position attached to each click/scroll event.
"""

from __future__ import annotations

import ctypes
import json
import threading
import time
import tkinter as tk
from ctypes import wintypes
from dataclasses import asdict, dataclass
from pathlib import Path
from tkinter import messagebox, ttk

from pynput import keyboard, mouse

try:
    from pywinauto import Desktop
except Exception:
    Desktop = None


DEFAULT_MACRO_PATH = Path(__file__).with_name("mouse_macro.json")
EVALUATE_TEXT = "\u8bc4\u4ef7"
WECOM_TITLE_RE = ".*\u4f01\u4e1a\u5fae\u4fe1.*"

try:
    # Keep pynput, Tk, and Win32 APIs in the same coordinate system on scaled displays.
    ctypes.windll.shcore.SetProcessDpiAwareness(2)
except Exception:
    try:
        ctypes.windll.user32.SetProcessDPIAware()
    except Exception:
        pass


GA_ROOT = 2
SWP_NOZORDER = 0x0004
SWP_SHOWWINDOW = 0x0040


class POINT(ctypes.Structure):
    _fields_ = [("x", wintypes.LONG), ("y", wintypes.LONG)]


class RECT(ctypes.Structure):
    _fields_ = [
        ("left", wintypes.LONG),
        ("top", wintypes.LONG),
        ("right", wintypes.LONG),
        ("bottom", wintypes.LONG),
    ]


@dataclass
class MouseEvent:
    kind: str
    t: float
    x: int
    y: int
    rel_x: int | None = None
    rel_y: int | None = None
    button: str | None = None
    pressed: bool | None = None
    dx: int | None = None
    dy: int | None = None


@dataclass
class TargetWindow:
    hwnd: int
    title: str
    class_name: str
    left: int
    top: int
    right: int
    bottom: int


def _window_text(hwnd: int) -> str:
    length = ctypes.windll.user32.GetWindowTextLengthW(hwnd)
    buffer = ctypes.create_unicode_buffer(length + 1)
    ctypes.windll.user32.GetWindowTextW(hwnd, buffer, length + 1)
    return buffer.value


def _class_name(hwnd: int) -> str:
    buffer = ctypes.create_unicode_buffer(256)
    ctypes.windll.user32.GetClassNameW(hwnd, buffer, 256)
    return buffer.value


def _window_rect(hwnd: int) -> tuple[int, int, int, int] | None:
    rect = RECT()
    if not ctypes.windll.user32.GetWindowRect(hwnd, ctypes.byref(rect)):
        return None
    return rect.left, rect.top, rect.right, rect.bottom


def _window_from_point(x: int, y: int) -> TargetWindow | None:
    point = POINT(x, y)
    hwnd = ctypes.windll.user32.WindowFromPoint(point)
    if not hwnd:
        return None
    hwnd = ctypes.windll.user32.GetAncestor(hwnd, GA_ROOT)
    rect = _window_rect(hwnd)
    if not rect:
        return None
    return TargetWindow(
        hwnd=int(hwnd),
        title=_window_text(hwnd),
        class_name=_class_name(hwnd),
        left=rect[0],
        top=rect[1],
        right=rect[2],
        bottom=rect[3],
    )


def _is_window(hwnd: int) -> bool:
    return bool(ctypes.windll.user32.IsWindow(hwnd))


def _find_window_by_title(title: str) -> int | None:
    if not title:
        return None
    found: list[int] = []

    @ctypes.WINFUNCTYPE(wintypes.BOOL, wintypes.HWND, wintypes.LPARAM)
    def enum_proc(hwnd, _lparam):
        if ctypes.windll.user32.IsWindowVisible(hwnd):
            text = _window_text(hwnd)
            if text == title or (title in text and title.strip()):
                found.append(int(hwnd))
                return False
        return True

    ctypes.windll.user32.EnumWindows(enum_proc, 0)
    return found[0] if found else None


def _activate_and_restore_window(target: TargetWindow) -> TargetWindow | None:
    hwnd = target.hwnd if _is_window(target.hwnd) else None
    if hwnd is None:
        hwnd = _find_window_by_title(target.title)
    if hwnd is None:
        return None

    width = max(1, target.right - target.left)
    height = max(1, target.bottom - target.top)
    ctypes.windll.user32.ShowWindow(hwnd, 9)  # SW_RESTORE
    ctypes.windll.user32.SetWindowPos(
        hwnd,
        None,
        target.left,
        target.top,
        width,
        height,
        SWP_NOZORDER | SWP_SHOWWINDOW,
    )
    ctypes.windll.user32.SetForegroundWindow(hwnd)
    rect = _window_rect(hwnd)
    if not rect:
        return None
    return TargetWindow(
        hwnd=int(hwnd),
        title=_window_text(hwnd),
        class_name=_class_name(hwnd),
        left=rect[0],
        top=rect[1],
        right=rect[2],
        bottom=rect[3],
    )


class MacroApp:
    def __init__(self, root: tk.Tk) -> None:
        self.root = root
        self.root.title("Mouse Macro Recorder")
        self.root.geometry("720x360")
        self.root.minsize(560, 320)
        self.root.resizable(True, True)

        self.events: list[MouseEvent] = []
        self.recording = False
        self.replaying = False
        self.auto_running = False
        self.abort_replay = False
        self.start_time = 0.0
        self.target_window: TargetWindow | None = None
        self.mouse_listener: mouse.Listener | None = None
        self.keyboard_listener: keyboard.Listener | None = None

        self.status_var = tk.StringVar(value="Ready")
        self.repeat_var = tk.StringVar(value="1")
        self.pages_var = tk.StringVar(value="1")
        self.speed_var = tk.StringVar(value="1.0")
        self.refresh_x_var = tk.StringVar(value="322")
        self.refresh_y_var = tk.StringVar(value="63")
        self.file_var = tk.StringVar(value=str(DEFAULT_MACRO_PATH))

        self._build_ui()
        self._start_keyboard_listener()

    def _build_ui(self) -> None:
        frame = ttk.Frame(self.root, padding=16)
        frame.pack(fill="both", expand=True)
        frame.columnconfigure(0, weight=1)

        ttk.Label(
            frame,
            text="Record clicks and wheel scrolling, then replay them.",
        ).grid(row=0, column=0, sticky="w")

        file_row = ttk.Frame(frame)
        file_row.grid(row=1, column=0, sticky="ew", pady=(14, 8))
        file_row.columnconfigure(0, weight=1)
        ttk.Label(file_row, text="Macro file").grid(row=0, column=0, sticky="w")
        ttk.Entry(file_row, textvariable=self.file_var).grid(
            row=1, column=0, sticky="ew", pady=(4, 0)
        )

        controls = ttk.Frame(frame)
        controls.grid(row=2, column=0, sticky="ew", pady=8)
        controls.columnconfigure(3, weight=1)
        ttk.Button(controls, text="Start recording", command=self.start_recording).grid(
            row=0, column=0, sticky="w"
        )
        ttk.Button(controls, text="Stop (F8)", command=self.stop_recording).grid(
            row=0, column=1, sticky="w", padx=8
        )
        ttk.Button(controls, text="Load", command=self.load_macro).grid(
            row=0, column=2, sticky="w"
        )

        replay = ttk.Frame(frame)
        replay.grid(row=3, column=0, sticky="ew", pady=8)
        replay.columnconfigure(8, weight=1)
        ttk.Label(replay, text="Repeat").grid(row=0, column=0, sticky="w")
        ttk.Entry(replay, textvariable=self.repeat_var, width=8).grid(
            row=0, column=1, sticky="w", padx=6
        )
        ttk.Label(replay, text="Pages").grid(row=0, column=2, sticky="w", padx=(10, 0))
        ttk.Entry(replay, textvariable=self.pages_var, width=8).grid(
            row=0, column=3, sticky="w", padx=6
        )
        ttk.Label(replay, text="Speed").grid(row=0, column=4, sticky="w", padx=(10, 0))
        ttk.Entry(replay, textvariable=self.speed_var, width=8).grid(
            row=0, column=5, sticky="w", padx=6
        )
        ttk.Button(replay, text="Replay", command=self.replay_macro).grid(
            row=0, column=6, sticky="w", padx=(10, 0)
        )

        auto = ttk.Frame(frame)
        auto.grid(row=4, column=0, sticky="ew", pady=8)
        auto.columnconfigure(5, weight=1)
        ttk.Label(auto, text="Refresh x/y").grid(row=0, column=0, sticky="w")
        ttk.Entry(auto, textvariable=self.refresh_x_var, width=7).grid(
            row=0, column=1, sticky="w", padx=4
        )
        ttk.Entry(auto, textvariable=self.refresh_y_var, width=7).grid(
            row=0, column=2, sticky="w", padx=4
        )
        ttk.Button(auto, text="Auto page", command=self.auto_page).grid(
            row=0, column=3, sticky="w", padx=(10, 0)
        )

        ttk.Label(frame, text="Hotkeys: F8 stop recording, F9 abort replay").grid(
            row=5, column=0, sticky="w", pady=(8, 0)
        )
        ttk.Label(frame, textvariable=self.status_var, wraplength=660).grid(
            row=6, column=0, sticky="ew", pady=(10, 0)
        )

    def _start_keyboard_listener(self) -> None:
        def on_press(key):
            if key == keyboard.Key.f8:
                self.root.after(0, self.stop_recording)
            elif key == keyboard.Key.f9:
                self.abort_replay = True
                self.root.after(0, lambda: self.status_var.set("Abort requested"))

        self.keyboard_listener = keyboard.Listener(on_press=on_press)
        self.keyboard_listener.daemon = True
        self.keyboard_listener.start()

    def start_recording(self) -> None:
        if self.recording:
            return
        if self.replaying or self.auto_running:
            messagebox.showwarning("Busy", "Replay/auto mode is running.")
            return

        self.events = []
        self.target_window = None
        self.status_var.set("Recording starts in 3 seconds. Focus the target window.")
        self.root.after(100, lambda: threading.Thread(target=self._delayed_record_start, daemon=True).start())

    def _delayed_record_start(self) -> None:
        for seconds in (3, 2, 1):
            self._set_status_threadsafe(f"Recording starts in {seconds}...")
            time.sleep(1)

        self.recording = True
        self.start_time = time.perf_counter()

        def now() -> float:
            return time.perf_counter() - self.start_time

        def event_coords(x, y) -> tuple[int, int, int | None, int | None]:
            x_int = int(x)
            y_int = int(y)
            if self.target_window is None:
                self.target_window = _window_from_point(x_int, y_int)
                if self.target_window:
                    self._set_status_threadsafe(
                        f"Recording relative to: {self.target_window.title or self.target_window.class_name}"
                    )
            if self.target_window:
                return (
                    x_int,
                    y_int,
                    x_int - self.target_window.left,
                    y_int - self.target_window.top,
                )
            return x_int, y_int, None, None

        def on_click(x, y, button, pressed):
            if not self.recording:
                return False
            x_int, y_int, rel_x, rel_y = event_coords(x, y)
            self.events.append(
                MouseEvent(
                    kind="click",
                    t=now(),
                    x=x_int,
                    y=y_int,
                    rel_x=rel_x,
                    rel_y=rel_y,
                    button=str(button).replace("Button.", ""),
                    pressed=bool(pressed),
                )
            )
            self._set_status_threadsafe(f"Recording: {len(self.events)} event(s)")

        def on_scroll(x, y, dx, dy):
            if not self.recording:
                return False
            x_int, y_int, rel_x, rel_y = event_coords(x, y)
            self.events.append(
                MouseEvent(
                    kind="scroll",
                    t=now(),
                    x=x_int,
                    y=y_int,
                    rel_x=rel_x,
                    rel_y=rel_y,
                    dx=int(dx),
                    dy=int(dy),
                )
            )
            self._set_status_threadsafe(f"Recording: {len(self.events)} event(s)")

        self.mouse_listener = mouse.Listener(on_click=on_click, on_scroll=on_scroll)
        self.mouse_listener.start()
        self._set_status_threadsafe("Recording... Press F8 to stop.")

    def stop_recording(self) -> None:
        if not self.recording:
            return
        self.recording = False
        if self.mouse_listener:
            self.mouse_listener.stop()
            self.mouse_listener = None

        # Drop the click that stops recording if the user used the Stop button.
        self._trim_trailing_app_click()
        self.save_macro()
        self.status_var.set(f"Saved {len(self.events)} event(s).")

    def _trim_trailing_app_click(self) -> None:
        if len(self.events) < 2:
            return
        root_x = self.root.winfo_rootx()
        root_y = self.root.winfo_rooty()
        width = self.root.winfo_width()
        height = self.root.winfo_height()
        last = self.events[-1]
        if (
            last.kind == "click"
            and root_x <= last.x <= root_x + width
            and root_y <= last.y <= root_y + height
        ):
            self.events.pop()

    def save_macro(self) -> None:
        path = Path(self.file_var.get())
        payload = {
            "version": 2,
            "created_at": time.strftime("%Y-%m-%d %H:%M:%S"),
            "target_window": asdict(self.target_window) if self.target_window else None,
            "events": [asdict(event) for event in self.events],
        }
        path.write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8")

    def load_macro(self) -> None:
        path = Path(self.file_var.get())
        if not path.exists():
            messagebox.showerror("Missing file", f"Cannot find:\n{path}")
            return
        payload = json.loads(path.read_text(encoding="utf-8"))
        self.events = [MouseEvent(**event) for event in payload.get("events", [])]
        target = payload.get("target_window")
        self.target_window = TargetWindow(**target) if target else None
        self.status_var.set(f"Loaded {len(self.events)} event(s).")

    def replay_macro(self) -> None:
        if self.recording:
            messagebox.showwarning("Busy", "Stop recording first.")
            return
        if self.replaying or self.auto_running:
            return
        if not self.events:
            self.load_macro()
        if not self.events:
            messagebox.showwarning("Empty macro", "No recorded events.")
            return

        try:
            repeat = max(1, int(self.repeat_var.get()))
            speed = float(self.speed_var.get())
            if speed <= 0:
                raise ValueError
        except ValueError:
            messagebox.showerror("Invalid input", "Repeat must be an integer; speed > 0.")
            return

        thread = threading.Thread(
            target=self._replay_worker, args=(repeat, speed), daemon=True
        )
        thread.start()

    def auto_page(self) -> None:
        if self.recording:
            messagebox.showwarning("Busy", "Stop recording first.")
            return
        if self.replaying or self.auto_running:
            return
        if Desktop is None:
            messagebox.showerror(
                "Missing dependency",
                "Auto page mode needs pywinauto:\n\npip install pywinauto",
            )
            return
        if not self.events:
            self.load_macro()
        if not self.events:
            messagebox.showwarning("Empty macro", "No recorded events.")
            return

        try:
            max_items_per_page = max(1, int(self.repeat_var.get()))
            max_pages = max(1, int(self.pages_var.get()))
            speed = float(self.speed_var.get())
            refresh_x = int(self.refresh_x_var.get())
            refresh_y = int(self.refresh_y_var.get())
            if speed <= 0:
                raise ValueError
        except ValueError:
            messagebox.showerror(
                "Invalid input",
                "Repeat/Pages must be integers; speed > 0; refresh x/y must be integers.",
            )
            return

        thread = threading.Thread(
            target=self._auto_page_worker,
            args=(max_items_per_page, max_pages, speed, refresh_x, refresh_y),
            daemon=True,
        )
        thread.start()

    def _replay_worker(self, repeat: int, speed: float) -> None:
        self.replaying = True
        self.abort_replay = False

        for seconds in (3, 2, 1):
            self._set_status_threadsafe(f"Replay starts in {seconds}... Move to target app.")
            time.sleep(1)

        controller = mouse.Controller()
        current_target = None
        if self.target_window:
            current_target = _activate_and_restore_window(self.target_window)
            if current_target:
                time.sleep(0.5)

        try:
            for round_index in range(1, repeat + 1):
                if self.abort_replay:
                    break
                self._set_status_threadsafe(f"Replaying {round_index}/{repeat}...")
                self._play_events_once(controller, current_target, speed)
        finally:
            self.replaying = False
            message = "Replay aborted." if self.abort_replay else "Replay finished."
            self._set_status_threadsafe(message)

    def _auto_page_worker(
        self,
        max_items_per_page: int,
        max_pages: int,
        speed: float,
        refresh_x: int,
        refresh_y: int,
    ) -> None:
        self.auto_running = True
        self.abort_replay = False
        controller = mouse.Controller()

        try:
            for seconds in (3, 2, 1):
                self._set_status_threadsafe(
                    f"Auto page starts in {seconds}... Open the list page."
                )
                time.sleep(1)

            for page_index in range(1, max_pages + 1):
                if self.abort_replay:
                    break

                processed_on_page = 0
                for item_index in range(1, max_items_per_page + 1):
                    if self.abort_replay:
                        break

                    self._set_status_threadsafe(
                        f"Page {page_index}/{max_pages}, item {item_index}/{max_items_per_page}: finding {EVALUATE_TEXT}..."
                    )
                    if not self._click_first_visible_evaluation_link():
                        self._set_status_threadsafe(
                            f"No visible {EVALUATE_TEXT} link on page {page_index}."
                        )
                        break

                    processed_on_page += 1
                    time.sleep(1.5)
                    current_target = self.target_window
                    if current_target:
                        current_target = _activate_and_restore_window(current_target)

                    self._set_status_threadsafe(
                        f"Page {page_index}/{max_pages}, item {item_index}: replaying macro..."
                    )
                    self._play_events_once(controller, current_target, speed)

                    if self.abort_replay:
                        break

                    time.sleep(1.5)
                    self._set_status_threadsafe(
                        f"Page {page_index}/{max_pages}, item {item_index}: refreshing list..."
                    )
                    self._click_refresh(refresh_x, refresh_y)
                    time.sleep(2.0)

                if self.abort_replay or page_index >= max_pages:
                    break

                self._set_status_threadsafe(
                    f"Page {page_index} done ({processed_on_page} item(s)); opening page {page_index + 1}..."
                )
                if not self._click_page_number(page_index + 1):
                    self._set_status_threadsafe(
                        f"Could not click page {page_index + 1}. Auto stopped."
                    )
                    break
                time.sleep(2.0)
        finally:
            self.auto_running = False
            message = "Auto page aborted." if self.abort_replay else "Auto page finished."
            self._set_status_threadsafe(message)

    def _play_events_once(
        self,
        controller: mouse.Controller,
        current_target: TargetWindow | None,
        speed: float,
    ) -> None:
        previous_t = 0.0
        for event in self.events:
            if self.abort_replay:
                break
            wait_seconds = max(0.0, (event.t - previous_t) / speed)
            time.sleep(wait_seconds)
            previous_t = event.t
            if current_target and event.rel_x is not None and event.rel_y is not None:
                x = current_target.left + event.rel_x
                y = current_target.top + event.rel_y
            else:
                x = event.x
                y = event.y
            controller.position = (x, y)
            if event.kind == "click":
                button = getattr(mouse.Button, event.button or "left")
                if event.pressed:
                    controller.press(button)
                else:
                    controller.release(button)
            elif event.kind == "scroll":
                controller.scroll(event.dx or 0, event.dy or 0)

    def _click_first_visible_evaluation_link(self) -> bool:
        desktop = Desktop(backend="uia")
        window = desktop.window(title_re=WECOM_TITLE_RE)
        window.set_focus()
        time.sleep(0.2)

        links = [
            control
            for control in window.descendants(control_type="Hyperlink", title=EVALUATE_TEXT)
            if control.is_visible()
        ]
        if not links:
            return False

        links[0].click_input()
        return True

    def _click_page_number(self, page_number: int) -> bool:
        desktop = Desktop(backend="uia")
        window = desktop.window(title_re=WECOM_TITLE_RE)
        window.set_focus()
        time.sleep(0.2)

        title = str(page_number)
        candidates = [
            control
            for control in window.descendants(title=title)
            if control.is_visible()
        ]
        if not candidates:
            return False

        window_rect = window.rectangle()
        bottom_candidates = [
            control
            for control in candidates
            if control.rectangle().top > window_rect.top + window_rect.height() * 0.65
        ]
        target = (bottom_candidates or candidates)[0]
        target.click_input()
        return True

    def _click_refresh(self, refresh_x: int, refresh_y: int) -> None:
        target = self.target_window
        if target:
            target = _activate_and_restore_window(target)
        if target:
            x = target.left + refresh_x
            y = target.top + refresh_y
        else:
            x = refresh_x
            y = refresh_y

        controller = mouse.Controller()
        controller.position = (x, y)
        time.sleep(0.05)
        controller.click(mouse.Button.left)

    def _set_status_threadsafe(self, text: str) -> None:
        self.root.after(0, lambda: self.status_var.set(text))


def main() -> None:
    root = tk.Tk()
    MacroApp(root)
    root.mainloop()


if __name__ == "__main__":
    main()
