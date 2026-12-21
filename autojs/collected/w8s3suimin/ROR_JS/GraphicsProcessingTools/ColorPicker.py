import sys
import os
import math
import numpy as np
import cv2
from PyQt6.QtWidgets import (
    QApplication, QMainWindow, QWidget, QVBoxLayout, QHBoxLayout,
    QPushButton, QLabel, QSlider, QFrame, QPlainTextEdit, QTextEdit, QGraphicsView,
    QGraphicsScene, QGraphicsPixmapItem, QGraphicsRectItem, QGraphicsItem,
    QFileDialog, QMessageBox, QListWidget, QGroupBox, QSpinBox, QTabWidget, QCheckBox,
    QInputDialog
)
from PyQt6.QtCore import Qt, pyqtSignal, QPointF, QRectF
from PyQt6.QtGui import QPixmap, QColor, QPainter, QPen, QImage, QDragEnterEvent, QDropEvent, QIcon, QCursor

class DatabaseListWidget(QListWidget):
    files_dropped = pyqtSignal(list)
    def __init__(self, parent=None):
        super().__init__(parent)
        self.setMouseTracking(True)
        self.setAcceptDrops(True)
        self.setStyleSheet("background-color: #121212; color: #fff; border: 1px solid #333;")
        self.setFixedHeight(120)
        
    def dragEnterEvent(self, event):
        if event.mimeData().hasUrls(): event.acceptProposedAction()
        
    def dragMoveEvent(self, event):
        if event.mimeData().hasUrls(): event.acceptProposedAction()
        
    def dropEvent(self, event):
        urls = event.mimeData().urls()
        files = [u.toLocalFile() for u in urls if u.toLocalFile().lower().endswith(('.png', '.jpg', '.jpeg', '.bmp'))]
        if files:
            self.files_dropped.emit(files)


class SelectionRectItem(QGraphicsRectItem):
    """自訂的綠框，支援邊緣縮放與內部拖曳移動"""
    def __init__(self, view, parent=None):
        super().__init__(parent)
        self.view = view
        self.setAcceptHoverEvents(True)
        
        pen = QPen(QColor(0, 255, 0))
        pen.setStyle(Qt.PenStyle.DashLine)
        pen.setWidth(0)
        self.setPen(pen)
        self.setBrush(QColor(0, 255, 0, 50))
        
        self.edge_margin = 8  # 邊緣判定範圍(px)
        self.drag_mode = None
        self.drag_start_rect = QRectF()
        self.drag_start_pos = QPointF()

    def _get_drag_mode(self, pos):
        rect = self.rect()
        x, y, w, h = rect.x(), rect.y(), rect.width(), rect.height()
        # 根據縮放比例動態調整 margin，確保放大縮小後都好抓
        m = self.edge_margin / max(0.1, self.view.zoom_factor)
        
        left = abs(pos.x() - x) < m
        right = abs(pos.x() - (x + w)) < m
        top = abs(pos.y() - y) < m
        bottom = abs(pos.y() - (y + h)) < m
        
        if left and top: return 'topleft', Qt.CursorShape.SizeFDiagCursor
        if right and bottom: return 'bottomright', Qt.CursorShape.SizeFDiagCursor
        if right and top: return 'topright', Qt.CursorShape.SizeBDiagCursor
        if left and bottom: return 'bottomleft', Qt.CursorShape.SizeBDiagCursor
        if left: return 'left', Qt.CursorShape.SizeHorCursor
        if right: return 'right', Qt.CursorShape.SizeHorCursor
        if top: return 'top', Qt.CursorShape.SizeVerCursor
        if bottom: return 'bottom', Qt.CursorShape.SizeVerCursor
        
        if rect.contains(pos):
            return 'move', Qt.CursorShape.SizeAllCursor
            
        return None, Qt.CursorShape.ArrowCursor

    def hoverMoveEvent(self, event):
        if not self.view.is_binarized_mode and self.view.current_mode == 'region':
            mode, cursor = self._get_drag_mode(event.pos())
            self.setCursor(cursor)
        else:
            self.setCursor(Qt.CursorShape.ArrowCursor)
        super().hoverMoveEvent(event)

    def mousePressEvent(self, event):
        if event.button() == Qt.MouseButton.LeftButton and not self.view.is_binarized_mode and self.view.current_mode == 'region':
            mode, _ = self._get_drag_mode(event.pos())
            if mode:
                self.drag_mode = mode
                self.drag_start_rect = self.rect()
                self.drag_start_pos = event.scenePos()
                event.accept()
                return
        super().mousePressEvent(event)

    def mouseMoveEvent(self, event):
        if self.drag_mode:
            delta = event.scenePos() - self.drag_start_pos
            rect = QRectF(self.drag_start_rect)
            
            if self.drag_mode == 'move':
                rect.translate(delta.x(), delta.y())
            else:
                if 'left' in self.drag_mode: rect.setLeft(rect.left() + delta.x())
                if 'right' in self.drag_mode: rect.setRight(rect.right() + delta.x())
                if 'top' in self.drag_mode: rect.setTop(rect.top() + delta.y())
                if 'bottom' in self.drag_mode: rect.setBottom(rect.bottom() + delta.y())
                
            rect = rect.normalized()
            
            # 強制轉換為整數以貼齊像素
            x, y, w, h = int(rect.x()), int(rect.y()), int(rect.width()), int(rect.height())
            
            # 限制在圖片範圍內
            img_rect = self.view.pixmap_item.boundingRect()
            x = max(0, min(x, int(img_rect.width())))
            y = max(0, min(y, int(img_rect.height())))
            if x + w > int(img_rect.width()): w = int(img_rect.width()) - x
            if y + h > int(img_rect.height()): h = int(img_rect.height()) - y
            
            self.setRect(QRectF(x, y, w, h))
            self.view._on_selection_rect_interactively_changed(int(x), int(y), int(w), int(h))
            event.accept()
            return
        super().mouseMoveEvent(event)

    def mouseReleaseEvent(self, event):
        if self.drag_mode:
            self.drag_mode = None
            event.accept()
            return
        super().mouseReleaseEvent(event)


class ColorPickerGraphicsView(QGraphicsView):
    hover_color_changed = pyqtSignal(int, int, str, tuple)
    color_picked = pyqtSignal(int, int, str, tuple)
    region_selected = pyqtSignal(int, int, int, int)
    zoom_changed = pyqtSignal(float)
    array_params_changed = pyqtSignal(int, int)
    
    def __init__(self, parent=None):
        super().__init__(parent)
        self.setMouseTracking(True)
        self.setScene(QGraphicsScene(self))
        self.setRenderHint(QPainter.RenderHint.Antialiasing, False)
        self.setRenderHint(QPainter.RenderHint.SmoothPixmapTransform, False)
        self.setDragMode(QGraphicsView.DragMode.NoDrag)
        self.setHorizontalScrollBarPolicy(Qt.ScrollBarPolicy.ScrollBarAsNeeded)
        self.setVerticalScrollBarPolicy(Qt.ScrollBarPolicy.ScrollBarAsNeeded)
        
        self.current_mode = 'point'
        self.is_points_locked = False
        self.is_binarized_mode = False 
        
        self.pixmap_item = None
        self.image = None  
        self.zoom_factor = 1.0
        
        self.is_drawing_region = False
        self.region_start_pos = QPointF()
        self.selection_rect = None
        
        self.preview_rects = []
        self.nx = 1
        self.ny = 1
        self.dx = 0
        self.dy = 0
        self.is_dragging_handle = False
        
        self._is_panning = False
        self._pan_start_x = 0
        self._pan_start_y = 0
        
        self.setStyleSheet("background-color: #000000; border: 1px solid #333; border-radius: 8px;")
        self.setAcceptDrops(False)

    def load_cv_mat(self, cv_mat, is_binarized=False, maintain_state=False):
        if not maintain_state:
            self.scene().clear()
        
        self.is_binarized_mode = is_binarized
        if cv_mat is None:
            self.pixmap_item = None
            self.image = None
            return
            
        if len(cv_mat.shape) == 2:
            h, w = cv_mat.shape
            self.cv_img_data = cv_mat.copy()
            qimg = QImage(self.cv_img_data.data, w, h, w, QImage.Format.Format_Grayscale8)
        else:
            h, w, c = cv_mat.shape
            bytes_per_line = c * w
            cv_rgb = cv2.cvtColor(cv_mat, cv2.COLOR_BGR2RGB)
            self.cv_img_data = cv_rgb.copy()
            qimg = QImage(self.cv_img_data.data, w, h, bytes_per_line, QImage.Format.Format_RGB888)
            
        pixmap = QPixmap.fromImage(qimg)
        
        if maintain_state and self.pixmap_item:
            self.pixmap_item.setPixmap(pixmap)
            self.image = qimg
        else:
            self.pixmap_item = QGraphicsPixmapItem(pixmap)
            self.scene().addItem(self.pixmap_item)
            self.scene().setSceneRect(self.pixmap_item.boundingRect())
            self.image = qimg
            self.selection_rect = None
            self.preview_rects = []
            self.fit_to_view()

    def fit_to_view(self):
        if self.pixmap_item:
            rect = self.sceneRect()
            view_rect = self.viewport().rect()
            scale_x = view_rect.width() / rect.width()
            scale_y = view_rect.height() / rect.height()
            self.set_zoom(min(scale_x, scale_y, 1.0))

    def set_zoom(self, factor):
        self.zoom_factor = max(0.1, min(200.0, factor))
        self.resetTransform()
        self.scale(self.zoom_factor, self.zoom_factor)
        self.zoom_changed.emit(self.zoom_factor)
        
        # 更新所有的 PointMarker 幾何形狀
        for item in self.scene().items():
            if isinstance(item, PointMarker):
                item.update_zoom()

    def wheelEvent(self, event):
        if not self.pixmap_item: return
        zoom_in_factor = 1.15
        zoom_out_factor = 1 / zoom_in_factor
        old_pos = self.mapToScene(event.position().toPoint())
        new_zoom = self.zoom_factor * zoom_in_factor if event.angleDelta().y() > 0 else self.zoom_factor * zoom_out_factor
        self.set_zoom(new_zoom)
        new_pos = self.mapFromScene(old_pos)
        delta = new_pos - event.position().toPoint()
        self.horizontalScrollBar().setValue(self.horizontalScrollBar().value() + delta.x())
        self.verticalScrollBar().setValue(self.verticalScrollBar().value() + delta.y())

    def update_array_preview(self, nx, ny, dx, dy):
        self.nx = nx
        self.ny = ny
        self.dx = dx
        self.dy = dy
        self._redraw_preview_rects()

    def _redraw_preview_rects(self):
        for rect in self.preview_rects:
            self.scene().removeItem(rect)
        self.preview_rects.clear()
        
        if not self.selection_rect or self.nx * self.ny <= 1:
            return
            
        base_rect = self.selection_rect.rect()
        x0, y0 = base_rect.x(), base_rect.y()
        w, h = base_rect.width(), base_rect.height()
        
        pen = QPen(QColor(255, 0, 0))
        pen.setStyle(Qt.PenStyle.DashLine)
        pen.setWidth(0)
        
        for j in range(self.ny):
            for i in range(self.nx):
                if i == 0 and j == 0: continue
                rect_item = QGraphicsRectItem(QRectF(x0 + i*self.dx, y0 + j*self.dy, w, h))
                if i == self.nx - 1 and j == self.ny - 1:
                    pen_handle = QPen(QColor(255, 165, 0))
                    pen_handle.setWidth(0)
                    rect_item.setPen(pen_handle)
                    rect_item.setBrush(QColor(255, 165, 0, 80))
                    rect_item.setCursor(Qt.CursorShape.SizeAllCursor) # 拖曳游標提示
                else:
                    rect_item.setPen(pen)
                    rect_item.setBrush(QColor(255, 0, 0, 30))
                self.scene().addItem(rect_item)
                self.preview_rects.append(rect_item)

    def _on_selection_rect_interactively_changed(self, x, y, w, h):
        self.region_selected.emit(x, y, w, h)
        self._redraw_preview_rects()

    def mousePressEvent(self, event):
        if not self.pixmap_item: return
        
        # 1. 優先處理平移
        if event.button() in (Qt.MouseButton.MiddleButton, Qt.MouseButton.RightButton) or \
           (event.button() == Qt.MouseButton.LeftButton and self.is_binarized_mode) or \
           (event.button() == Qt.MouseButton.LeftButton and self.current_mode == 'point' and self.is_points_locked):
            self._is_panning = True
            self._pan_start_x = event.pos().x()
            self._pan_start_y = event.pos().y()
            self.setCursor(Qt.CursorShape.ClosedHandCursor)
            return
            
        # 2. 讓子 Item 優先處理左鍵 (包含綠框縮放/移動)
        super().mousePressEvent(event)
        if self.selection_rect and self.selection_rect.drag_mode:
            return
            
        # 3. 處理背景左鍵點擊 (橘框拖曳、重新拉綠框、取色)
        scene_pos = self.mapToScene(event.pos())
        if event.button() == Qt.MouseButton.LeftButton:
            if self.preview_rects and self.current_mode == 'region' and self.preview_rects[-1].contains(scene_pos):
                self.is_dragging_handle = True
                return
            elif self.current_mode == 'point' and not self.is_points_locked:
                pass 
            elif self.current_mode == 'region':
                self.is_drawing_region = True
                self.region_start_pos = QPointF(int(scene_pos.x()), int(scene_pos.y()))
                if not self.selection_rect:
                    self.selection_rect = SelectionRectItem(self)
                    self.scene().addItem(self.selection_rect)
                self.selection_rect.setRect(QRectF(self.region_start_pos.x(), self.region_start_pos.y(), 0, 0))
                self.selection_rect.show()
                for r in self.preview_rects: self.scene().removeItem(r)
                self.preview_rects.clear()

    def mouseMoveEvent(self, event):
        if self._is_panning:
            dx = event.pos().x() - self._pan_start_x
            dy = event.pos().y() - self._pan_start_y
            self.horizontalScrollBar().setValue(self.horizontalScrollBar().value() - dx)
            self.verticalScrollBar().setValue(self.verticalScrollBar().value() - dy)
            self._pan_start_x = event.pos().x()
            self._pan_start_y = event.pos().y()
            return
            
        super().mouseMoveEvent(event)
        if self.selection_rect and self.selection_rect.drag_mode:
            return
            
        scene_pos = self.mapToScene(event.pos())
            
        if self.is_dragging_handle and self.selection_rect:
            base_rect = self.selection_rect.rect()
            new_x = scene_pos.x() - base_rect.width() / 2
            new_y = scene_pos.y() - base_rect.height() / 2
            if self.nx > 1: self.dx = int((new_x - base_rect.x()) / (self.nx - 1))
            if self.ny > 1: self.dy = int((new_y - base_rect.y()) / (self.ny - 1))
            self.array_params_changed.emit(self.dx, self.dy)
            self._redraw_preview_rects()
            return

        if self.is_drawing_region and self.current_mode == 'region' and not self.is_binarized_mode:
            current_x = int(scene_pos.x())
            current_y = int(scene_pos.y())
            start_x = int(self.region_start_pos.x())
            start_y = int(self.region_start_pos.y())
            
            x = min(current_x, start_x)
            y = min(current_y, start_y)
            w = abs(current_x - start_x)
            h = abs(current_y - start_y)
            
            rect = self.pixmap_item.boundingRect()
            x = max(0, min(x, int(rect.width())))
            y = max(0, min(y, int(rect.height())))
            if x + w > int(rect.width()): w = int(rect.width()) - x
            if y + h > int(rect.height()): h = int(rect.height()) - y
            
            self.selection_rect.setRect(QRectF(x, y, w, h))
            self._on_selection_rect_interactively_changed(int(x), int(y), int(w), int(h))

    def mouseReleaseEvent(self, event):
        if self._is_panning:
            self._is_panning = False
            self.setCursor(Qt.CursorShape.ArrowCursor if self.current_mode == 'point' else Qt.CursorShape.CrossCursor)
            return
            
        super().mouseReleaseEvent(event)
            
        if self.is_dragging_handle:
            self.is_dragging_handle = False
            return
            
        if not self.pixmap_item or self.is_binarized_mode: return
        if event.button() == Qt.MouseButton.LeftButton:
            if self.current_mode == 'point' and not self.is_points_locked:
                scene_pos = self.mapToScene(event.pos())
                x, y = int(math.floor(scene_pos.x())), int(math.floor(scene_pos.y()))
                if 0 <= x < self.pixmap_item.boundingRect().width() and 0 <= y < self.pixmap_item.boundingRect().height():
                    color = self.image.pixelColor(x, y)
                    self.color_picked.emit(x, y, color.name().upper(), (color.red(), color.green(), color.blue()))
            elif self.current_mode == 'region' and self.is_drawing_region:
                self.is_drawing_region = False
                rect = self.selection_rect.rect()
                self._on_selection_rect_interactively_changed(int(rect.x()), int(rect.y()), int(rect.width()), int(rect.height()))


class PointMarker(QGraphicsItem):
    """改良版瞄準圖標：完美框住單一像素，並以該像素為中心繪製向外延伸的十字準星"""
    def __init__(self, is_first, view, parent=None):
        super().__init__(parent)
        self.is_first = is_first
        self.view = view
        self.setFlag(QGraphicsItem.GraphicsItemFlag.ItemIgnoresTransformations)
        self.setZValue(10)
        self._current_z = view.zoom_factor

    def update_zoom(self):
        self.prepareGeometryChange()
        self._current_z = self.view.zoom_factor
        self.update()

    def boundingRect(self): 
        z = self._current_z
        return QRectF(-30, -30, z + 60, z + 60)

    def paint(self, painter, option, widget):
        main_color = QColor(255, 51, 51) if self.is_first else QColor(255, 204, 0)
        outline_color = QColor(0, 0, 0, 215)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing, False)
        
        z = self._current_z
        cx = z / 2.0
        cy = z / 2.0
        
        offset = max(1, int(z * 0.1))
        length = max(6, int(z * 0.3))
        
        pen_out = QPen(outline_color, 2)
        pen_in = QPen(main_color, 1)
        
        painter.setPen(pen_out)
        painter.drawRect(0, 0, int(z), int(z))
        painter.drawLine(int(-offset - length), int(cy), int(-offset), int(cy))
        painter.drawLine(int(z + offset), int(cy), int(z + offset + length), int(cy))
        painter.drawLine(int(cx), int(-offset - length), int(cx), int(-offset))
        painter.drawLine(int(cx), int(z + offset), int(cx), int(z + offset + length))

        painter.setPen(pen_in)
        painter.drawRect(0, 0, int(z), int(z))
        painter.drawLine(int(-offset - length), int(cy), int(-offset), int(cy))
        painter.drawLine(int(z + offset), int(cy), int(z + offset + length), int(cy))
        painter.drawLine(int(cx), int(-offset - length), int(cx), int(-offset))
        painter.drawLine(int(cx), int(z + offset), int(cx), int(z + offset + length))


class DBListWidget(QListWidget):
    def keyPressEvent(self, event):
        from PyQt6.QtCore import Qt
        if event.key() == Qt.Key.Key_Delete:
            if hasattr(self.window(), 'remove_selected_db_items'):
                self.window().remove_selected_db_items()
        super().keyPressEvent(event)

class ColorPickerApp(QMainWindow):
    def __init__(self):
        super().__init__()
        self.setWindowTitle("Auto.js 6 影像特徵工具箱 (雙分頁完全體 + 批量擴充)")
        self.setMinimumSize(1300, 850)
        
        self.raw_file_path = None
        self.cv_raw_img = None
        self.cv_bin_img = None
        self.current_img_name = "Unknown"
        
        # icon_database 格式改為: { "name": {"raw": raw_img, "bin": bin_img} }
        self.icon_database = {}
        
        self.first_point = None
        self.points = []
        self.markers = []
        self.current_region = None
        
        # Undo Histories
        self.slider_history = [] 
        
        self.init_ui()
        self.apply_dark_theme()

    def get_btn_style(self, bg_color, hover_color, text_color="white"):
        return f"""
            QPushButton {{
                background-color: {bg_color}; 
                color: {text_color};
                border: 1px solid #444;
                border-radius: 4px;
                padding: 6px;
            }}
            QPushButton:hover {{
                background-color: {hover_color};
            }}
            QPushButton:pressed {{
                background-color: #222222;
            }}
        """

    def eventFilter(self, source, event):
        from PyQt6.QtCore import QEvent, Qt
        if source is self.list_icons and event.type() == QEvent.Type.KeyPress:
            if event.key() == Qt.Key.Key_Delete:
                self.delete_selected_db()
                return True
        return super().eventFilter(source, event)
        
    def init_ui(self):
        main_widget = QWidget()
        main_layout = QHBoxLayout(main_widget)
        
        # --- [左側面板] 模式切換與縮放 ---
        left_panel = QFrame()
        left_panel.setStyleSheet("background-color: #1e1e1e; border-radius: 8px;")
        left_layout = QVBoxLayout(left_panel)
        left_panel.setFixedWidth(70)
        
        self.btn_point = QPushButton("🖱️\n取色")
        self.btn_point.setCheckable(True)
        self.btn_point.setChecked(True)
        self.btn_region = QPushButton("🔲\n範圍")
        self.btn_region.setCheckable(True)
        
        self.btn_point.clicked.connect(lambda: self.set_mode('point'))
        self.btn_region.clicked.connect(lambda: self.set_mode('region'))
        
        left_layout.addWidget(self.btn_point)
        left_layout.addWidget(self.btn_region)
        
        lbl_zoom_icon = QLabel("🔍")
        lbl_zoom_icon.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.lbl_zoom = QLabel("1.0x")
        self.lbl_zoom.setAlignment(Qt.AlignmentFlag.AlignCenter)
        
        self.slider_zoom = QSlider(Qt.Orientation.Vertical)
        self.slider_zoom.setRange(1, 200)
        self.slider_zoom.setValue(10)
        self.slider_zoom.valueChanged.connect(self.on_slider_zoom)
        
        left_layout.addWidget(lbl_zoom_icon)
        left_layout.addWidget(self.lbl_zoom)
        left_layout.addWidget(self.slider_zoom, alignment=Qt.AlignmentFlag.AlignHCenter)
        left_layout.addStretch()
        
        # --- [中間面板] 主繪圖區 ---
        self.view = ColorPickerGraphicsView()
        self.view.color_picked.connect(self.on_color_picked)
        self.view.hover_color_changed.connect(self.on_hover_color)
        self.view.region_selected.connect(self.on_region_selected)
        self.view.zoom_changed.connect(self.on_view_zoom)
        self.view.array_params_changed.connect(self.on_array_params_changed)
        
        # --- [右側面板] 雙分頁系統 ---
        right_panel = QFrame()
        right_panel.setStyleSheet("background-color: #1e1e1e; border-radius: 8px;")
        right_panel.setFixedWidth(440)
        right_layout = QVBoxLayout(right_panel)
        
        self.tabs = QTabWidget()
        self.tabs.currentChanged.connect(self.on_tab_changed)
        
        self.tab1 = QWidget()
        self.setup_tab1(self.tab1)
        self.tabs.addTab(self.tab1, "🎨 常規找色與裁切")
        
        self.tab2 = QWidget()
        self.setup_tab2(self.tab2)
        self.tabs.addTab(self.tab2, "⚡ 特徵分析")
        
        right_layout.addWidget(self.tabs)
        
        main_layout.addWidget(left_panel)
        main_layout.addWidget(self.view, 1)
        main_layout.addWidget(right_panel)
        self.setCentralWidget(main_widget)
        self.setAcceptDrops(True)

    def setup_tab1(self, parent_widget):
        layout = QVBoxLayout(parent_widget)
        
        crop_group = QGroupBox("功能：陣列批量裁切")
        crop_layout = QVBoxLayout(crop_group)
        
        size_layout = QHBoxLayout()
        size_layout.addWidget(QLabel("尺寸 W:"))
        self.spin_w = QSpinBox(); self.spin_w.setRange(1, 10000); self.spin_w.setValue(1)
        self.spin_w.valueChanged.connect(self.on_size_input_changed)
        size_layout.addWidget(self.spin_w)
        size_layout.addWidget(QLabel("尺寸 H:"))
        self.spin_h = QSpinBox(); self.spin_h.setRange(1, 10000); self.spin_h.setValue(1)
        self.spin_h.valueChanged.connect(self.on_size_input_changed)
        size_layout.addWidget(self.spin_h)
        crop_layout.addLayout(size_layout)
        
        row_nx_dx = QHBoxLayout()
        row_nx_dx.addWidget(QLabel("nx:"))
        self.spin_nx = QSpinBox(); self.spin_nx.setRange(1, 100); self.spin_nx.setValue(1)
        self.spin_nx.valueChanged.connect(self.on_array_input_changed)
        row_nx_dx.addWidget(self.spin_nx)
        row_nx_dx.addWidget(QLabel("dx:"))
        self.spin_dx = QSpinBox(); self.spin_dx.setRange(-5000, 5000); self.spin_dx.setValue(0)
        self.spin_dx.valueChanged.connect(self.on_array_input_changed)
        row_nx_dx.addWidget(self.spin_dx)
        crop_layout.addLayout(row_nx_dx)
        
        row_ny_dy = QHBoxLayout()
        row_ny_dy.addWidget(QLabel("ny:"))
        self.spin_ny = QSpinBox(); self.spin_ny.setRange(1, 100); self.spin_ny.setValue(1)
        self.spin_ny.valueChanged.connect(self.on_array_input_changed)
        row_ny_dy.addWidget(self.spin_ny)
        row_ny_dy.addWidget(QLabel("dy:"))
        self.spin_dy = QSpinBox(); self.spin_dy.setRange(-5000, 5000); self.spin_dy.setValue(0)
        self.spin_dy.valueChanged.connect(self.on_array_input_changed)
        row_ny_dy.addWidget(self.spin_dy)
        crop_layout.addLayout(row_ny_dy)
        
        self.btn_exec_crop = QPushButton("✂️ 執行裁切並儲存原圖")
        self.btn_exec_crop.setStyleSheet("background-color: #2196F3; color: white;")
        self.btn_exec_crop.clicked.connect(self.execute_batch_crop)
        crop_layout.addWidget(self.btn_exec_crop)
        layout.addWidget(crop_group)
        
        self.frame_info_point = QFrame()
        self.frame_info_point.setStyleSheet("background-color: #2a2a2a; padding: 5px; border-radius: 4px;")
        info_layout = QHBoxLayout(self.frame_info_point)
        self.lbl_coord = QLabel("座標 X: - Y: -"); self.lbl_coord.setStyleSheet("color: #ffcc00; font-weight: bold;")
        self.lbl_color_text = QLabel("-")
        self.lbl_color_text.setTextFormat(Qt.TextFormat.RichText); self.lbl_color_text.setStyleSheet("color: #ffcc00; font-weight: bold;")
        info_layout.addWidget(self.lbl_coord); info_layout.addStretch(); info_layout.addWidget(QLabel("顏色")); info_layout.addWidget(self.lbl_color_text)
        
        self.frame_info_region = QFrame()
        self.frame_info_region.setStyleSheet("background-color: #2a2a2a; border-radius: 4px; padding: 5px;")
        info_reg_layout = QHBoxLayout(self.frame_info_region)
        self.lbl_reg_coord = QLabel("起點 X: - Y: -"); self.lbl_reg_coord.setStyleSheet("color: #ffcc00; font-weight: bold;")
        self.lbl_reg_size = QLabel("寬 W: - 高 H: -"); self.lbl_reg_size.setStyleSheet("color: #ffcc00; font-weight: bold;")
        info_reg_layout.addWidget(self.lbl_reg_coord); info_reg_layout.addStretch(); info_reg_layout.addWidget(self.lbl_reg_size)
        self.frame_info_region.hide()
        
        layout.addWidget(self.frame_info_point)
        layout.addWidget(self.frame_info_region)
        
        code_header_layout = QHBoxLayout()
        code_header_layout.addWidget(QLabel("輸出結果"))
        code_header_layout.addStretch()
        self.btn_lock = QPushButton("🔓 點位未鎖定")
        self.btn_lock.setStyleSheet("background-color: transparent; border: 1px solid #666; color: white;")
        self.btn_lock.clicked.connect(self.toggle_lock)
        code_header_layout.addWidget(self.btn_lock)
        layout.addLayout(code_header_layout)
        
        self.output_tabs = QTabWidget()
        self.output_tabs.setStyleSheet("QTabWidget::pane { border: 1px solid #444; border-radius: 4px; }")
        
        self.tab_output_code = QWidget()
        code_lyt = QVBoxLayout(self.tab_output_code)
        code_lyt.setContentsMargins(0, 0, 0, 0)
        self.text_code = QPlainTextEdit("// 尚未選取特徵點")
        self.text_code.setReadOnly(True)
        code_lyt.addWidget(self.text_code)
        self.output_tabs.addTab(self.tab_output_code, "💻 程式碼")
        
        self.tab_output_desc = QWidget()
        desc_lyt = QVBoxLayout(self.tab_output_desc)
        desc_lyt.setContentsMargins(0, 0, 0, 0)
        self.text_desc = QTextEdit()
        self.text_desc.setHtml("尚無描述資訊。")
        self.text_desc.setReadOnly(True)
        desc_lyt.addWidget(self.text_desc)
        self.output_tabs.addTab(self.tab_output_desc, "📝 描述")
        
        layout.addWidget(self.output_tabs)
        
        btn_action_layout = QHBoxLayout()
        self.btn_undo_point = QPushButton("↩️ 復原")
        self.btn_undo_point.setStyleSheet(self.get_btn_style("#ff9800", "#ffb74d"))
        self.btn_undo_point.clicked.connect(self.undo_point)
        self.btn_clear = QPushButton("🗑️ 清空")
        self.btn_clear.setStyleSheet(self.get_btn_style("#cc2200", "#ef5350"))
        self.btn_clear.clicked.connect(self.clear_points)
        self.btn_copy = QPushButton("📋 複製當前內容")
        self.btn_copy.setStyleSheet(self.get_btn_style("#4CAF50", "#66bb6a"))
        self.btn_copy.clicked.connect(self.copy_current_output)
        
        btn_action_layout.addWidget(self.btn_undo_point)
        btn_action_layout.addWidget(self.btn_clear)
        btn_action_layout.addWidget(self.btn_copy)
        layout.addLayout(btn_action_layout)

    def setup_tab2(self, parent_widget):
        layout = QVBoxLayout(parent_widget)
        
        bin_group = QGroupBox("功能：半透明去除與二值化調校")
        bin_layout = QVBoxLayout(bin_group)
        self.lbl_thresh = QLabel("二值化閥值 (灰階): 180")
        self.slider_thresh = QSlider(Qt.Orientation.Horizontal)
        self.slider_thresh.setRange(0, 255); self.slider_thresh.setValue(180)
        self.slider_thresh.valueChanged.connect(self.update_binarization)
        self.slider_thresh.sliderReleased.connect(self.push_slider_history)
        
        self.lbl_morph = QLabel("邊緣結構優化 (膨脹/腐蝕): 0")
        self.slider_morph = QSlider(Qt.Orientation.Horizontal)
        self.slider_morph.setRange(-3, 3); self.slider_morph.setValue(0)
        self.slider_morph.valueChanged.connect(self.update_binarization)
        self.slider_morph.sliderReleased.connect(self.push_slider_history)
        
        bin_btn_layout = QHBoxLayout()
        self.chk_invert = QCheckBox("二值化反轉")
        self.chk_invert.setStyleSheet("color: white; font-weight: bold;")
        self.chk_invert.clicked.connect(lambda: self.update_binarization())
        bin_btn_layout.addWidget(self.chk_invert)
        
        self.btn_undo_slider = QPushButton("↩️ 復原")
        self.btn_undo_slider.setStyleSheet(self.get_btn_style("#ff9800", "#ffb74d"))
        self.btn_undo_slider.clicked.connect(self.undo_slider)
        bin_btn_layout.addWidget(self.btn_undo_slider)
        
        self.chk_export_original = QCheckBox("保留原圖色彩")
        self.chk_export_original.setStyleSheet("color: white;")
        bin_btn_layout.addWidget(self.chk_export_original)
        
        self.btn_export_mask = QPushButton("💾 匯出透明去背 (PNG)")
        self.btn_export_mask.setStyleSheet("background-color: #9C27B0; color: white; font-weight: bold;")
        self.btn_export_mask.clicked.connect(self.export_transparent_mask)
        bin_btn_layout.addWidget(self.btn_export_mask)
        
        bin_layout.addWidget(self.lbl_thresh); bin_layout.addWidget(self.slider_thresh)
        bin_layout.addWidget(self.lbl_morph); bin_layout.addWidget(self.slider_morph)
        bin_layout.addLayout(bin_btn_layout)
        layout.addWidget(bin_group)
        
        db_group = QGroupBox("功能：陣列資料庫 (可直接拖曳多圖匯入)")
        db_layout = QVBoxLayout(db_group)
        self.list_icons = DatabaseListWidget()
        self.list_icons.files_dropped.connect(self.on_db_files_dropped)
        self.list_icons.itemDoubleClicked.connect(self._handle_double_click_swap)
        self.list_icons.installEventFilter(self)
        
        db_btn_layout1 = QHBoxLayout()
        self.btn_swap_db = QPushButton("🔄 互換")
        self.btn_swap_db.setStyleSheet(self.get_btn_style("#666666", "#888888"))
        self.btn_swap_db.clicked.connect(self.swap_with_main_canvas)
        
        self.btn_undo_db = QPushButton("🗑️ 清空")
        self.btn_undo_db.setStyleSheet(self.get_btn_style("#cc2200", "#ef5350"))
        self.btn_undo_db.clicked.connect(self.clear_all_db)
        
        db_btn_layout1.addWidget(self.btn_swap_db)
        db_btn_layout1.addWidget(self.btn_undo_db)
        
        db_btn_layout2 = QHBoxLayout()
        db_btn_layout2.addWidget(QLabel("取樣點數:"))
        self.spin_k = QSpinBox(); self.spin_k.setRange(1, 50); self.spin_k.setValue(5)
        db_btn_layout2.addWidget(self.spin_k)
        
        self.btn_run_xor = QPushButton("⚡ 自動特徵分析 (加權貪婪法)")
        self.btn_run_xor.setStyleSheet("background-color: #4CAF50; color: white;")
        self.btn_run_xor.clicked.connect(self.auto_diff_matrix)
        db_btn_layout2.addWidget(self.btn_run_xor)
        
        db_layout.addWidget(self.list_icons)
        db_layout.addLayout(db_btn_layout1)
        db_layout.addLayout(db_btn_layout2)
        layout.addWidget(db_group)
        
        layout.addWidget(QLabel("加權特徵演算輸出 (使用原始色彩)"))
        self.text_code_tab2 = QPlainTextEdit("// 尚未產生")
        self.text_code_tab2.setReadOnly(True)
        layout.addWidget(self.text_code_tab2)
        
        self.btn_copy_tab2 = QPushButton("📋 複製代碼")
        self.btn_copy_tab2.setStyleSheet("background-color: #4CAF50; color: white;")
        self.btn_copy_tab2.clicked.connect(lambda: QApplication.clipboard().setText(self.text_code_tab2.toPlainText()))
        layout.addWidget(self.btn_copy_tab2)

    def apply_dark_theme(self):
        dark_style = """
        QMainWindow { background-color: #121212; color: #ffffff; font-size: 14px; font-family: "Segoe UI"; }
        QLabel { color: #ffffff; font-weight: bold; }
        QPushButton { background-color: #333; color: white; border: none; padding: 6px; border-radius: 4px; font-weight: bold; }
        QPushButton:hover { background-color: #555; }
        QPushButton:checked { background-color: #4CAF50; border: 2px solid #388E3C; }
        QPlainTextEdit { background-color: #121212; color: #9cdcfe; font-family: monospace; border: 1px solid #444; border-radius: 4px; font-size: 13px;}
        QGroupBox { color: #ffcc00; font-weight: bold; border: 1px solid #444; border-radius: 4px; padding-top: 20px; margin-top: 5px; }
        QTabWidget::pane { border: 1px solid #444; background: #1e1e1e; border-radius: 4px; }
        QTabBar::tab { background: #333; color: #aaa; padding: 8px 16px; margin-right: 2px; border-top-left-radius: 4px; border-top-right-radius: 4px; }
        QTabBar::tab:selected { background: #4CAF50; color: white; font-weight: bold; }
        
        /* 專門修復 QSpinBox 的樣式與箭頭按鈕 */
        QSpinBox { 
            background-color: #1e1e1e; 
            color: #fff; 
            border: 1px solid #444; 
            border-radius: 3px; 
            padding: 4px; 
        }
        QSpinBox::up-button { 
            subcontrol-origin: border; 
            subcontrol-position: top right; 
            width: 20px; 
            border-left: 1px solid #444; 
            background-color: #333; 
        }
        QSpinBox::down-button { 
            subcontrol-origin: border; 
            subcontrol-position: bottom right; 
            width: 20px; 
            border-left: 1px solid #444; 
            background-color: #333; 
        }
        QSpinBox::up-button:hover, QSpinBox::down-button:hover { 
            background-color: #555; 
        }
        QSpinBox::up-arrow, QSpinBox::down-arrow {
            width: 10px;
            height: 10px;
        }
        """
        self.setStyleSheet(dark_style)

    def on_tab_changed(self, index):
        if index == 0:
            self.view.load_cv_mat(self.cv_raw_img, is_binarized=False, maintain_state=True)
            self._redraw_points()
        else:
            self.view.load_cv_mat(self.cv_bin_img, is_binarized=True, maintain_state=True)
            for m in self.markers: self.view.scene().removeItem(m)
            if self.view.selection_rect: self.view.selection_rect.hide()
            for r in self.view.preview_rects: self.view.scene().removeItem(r)

    def _redraw_points(self):
        for m in self.markers: self.view.scene().addItem(m)
        if self.view.selection_rect: self.view.selection_rect.show()
        self.view._redraw_preview_rects()

    def set_mode(self, mode):
        self.view.current_mode = mode
        if mode == 'point':
            self.btn_point.setChecked(True); self.btn_region.setChecked(False)
            self.frame_info_point.show(); self.frame_info_region.hide()
            self.view.setCursor(Qt.CursorShape.ArrowCursor)
        else:
            self.btn_point.setChecked(False); self.btn_region.setChecked(True)
            self.frame_info_point.hide(); self.frame_info_region.show()
            self.view.setCursor(Qt.CursorShape.CrossCursor)

    def toggle_lock(self):
        self.view.is_points_locked = not self.view.is_points_locked
        if self.view.is_points_locked:
            self.btn_lock.setText("🔒 點位已鎖定")
            self.btn_lock.setStyleSheet("background-color: rgba(76, 175, 80, 0.2); border: 1px solid #4CAF50; color: #4CAF50;")
        else:
            self.btn_lock.setText("🔓 點位未鎖定")
            self.btn_lock.setStyleSheet("background-color: transparent; border: 1px solid #666; color: white;")

    def undo_point(self):
        if not self.first_point: return
        if len(self.points) > 0:
            self.points.pop()
            marker = self.markers.pop()
            self.view.scene().removeItem(marker)
        else:
            self.first_point = None
            marker = self.markers.pop()
            self.view.scene().removeItem(marker)
            self.lbl_coord.setText("座標 X: - Y: -")
            self.lbl_color_text.setText("-")
        self.generate_manual_code()

    def push_slider_history(self):
        t = self.slider_thresh.value(); m = self.slider_morph.value()
        if not self.slider_history or self.slider_history[-1] != (t, m):
            self.slider_history.append((t, m))
            if len(self.slider_history) > 20: self.slider_history.pop(0)

    def undo_slider(self):
        if len(self.slider_history) > 1:
            self.slider_history.pop()
            prev = self.slider_history[-1]
            self.slider_thresh.blockSignals(True); self.slider_morph.blockSignals(True)
            self.slider_thresh.setValue(prev[0]); self.slider_morph.setValue(prev[1])
            self.slider_thresh.blockSignals(False); self.slider_morph.blockSignals(False)
            self.update_binarization()

    def clear_all_db(self):
        self.list_icons.clear()
        self.icon_database.clear()
        
    def _handle_double_click_swap(self, item):
        self.list_icons.setCurrentItem(item)
        self.swap_with_main_canvas()
        
    def delete_selected_db(self):
        row = self.list_icons.currentRow()
        if row >= 0:
            item = self.list_icons.takeItem(row)
            name = item.text().replace("📊 ", "")
            if name in self.icon_database:
                del self.icon_database[name]

    def swap_with_main_canvas(self):
        row = self.list_icons.currentRow()
        if row < 0:
            QMessageBox.warning(self, "錯誤", "請先點選清單中的一張圖片來互換！")
            return
            
        if self.cv_raw_img is None:
            QMessageBox.warning(self, "錯誤", "主畫面目前沒有圖片！")
            return
            
        item = self.list_icons.item(row)
        name = item.text().replace("📊 ", "")
        
        db_raw = self.icon_database[name]["raw"]
        
        self.icon_database[name]["raw"] = self.cv_raw_img.copy()
        
        self.cv_raw_img = db_raw.copy()
        self.current_img_name = name
        self.update_binarization(load_to_view=True)
        # 移除互換成功的彈窗

    def on_size_input_changed(self):
        if not self.view.selection_rect or not self.current_region: return
        old_rect = self.view.selection_rect.rect()
        center_x = old_rect.x() + old_rect.width() / 2.0
        center_y = old_rect.y() + old_rect.height() / 2.0
        new_w = self.spin_w.value()
        new_h = self.spin_h.value()
        new_x = int(center_x - new_w / 2.0)
        new_y = int(center_y - new_h / 2.0)
        
        img_rect = self.view.pixmap_item.boundingRect()
        new_x = max(0, min(new_x, int(img_rect.width()) - new_w))
        new_y = max(0, min(new_y, int(img_rect.height()) - new_h))
        
        self.view.selection_rect.setRect(QRectF(new_x, new_y, new_w, new_h))
        self.view._on_selection_rect_interactively_changed(int(new_x), int(new_y), int(new_w), int(new_h))

    def on_array_input_changed(self):
        self.view.update_array_preview(self.spin_nx.value(), self.spin_ny.value(), self.spin_dx.value(), self.spin_dy.value())

    def on_array_params_changed(self, dx, dy):
        self.spin_dx.blockSignals(True); self.spin_dy.blockSignals(True)
        self.spin_dx.setValue(dx); self.spin_dy.setValue(dy)
        self.spin_dx.blockSignals(False); self.spin_dy.blockSignals(False)

    def execute_batch_crop(self):
        if self.cv_raw_img is None or not self.current_region:
            QMessageBox.warning(self, "錯誤", "請先載入圖片，並在「範圍」模式下框選一個基準區域！")
            return
        base_x, base_y = self.current_region['x'], self.current_region['y']
        w, h = self.current_region['w'], self.current_region['h']
        
        prefix, ok = QInputDialog.getText(self, "命名", "請輸入裁切檔案的前綴名稱 (留空預設為 'crop'):", text="crop")
        if not ok: return
        if not prefix.strip(): prefix = "crop"
        
        save_dir = QFileDialog.getExistingDirectory(self, "選擇儲存資料夾", "")
        if not save_dir: return
        
        is_single = (self.spin_nx.value() == 1 and self.spin_ny.value() == 1)
        
        # 尋找不衝突的批次序號
        batch_idx = 1
        while True:
            conflict = False
            for j in range(self.spin_ny.value()):
                for i in range(self.spin_nx.value()):
                    if is_single:
                        file_name = f"{prefix}_{batch_idx}.png" if batch_idx > 1 else f"{prefix}.png"
                    else:
                        file_name = f"{prefix}_{batch_idx}_{j}_{i}.png" if batch_idx > 1 else f"{prefix}_{j}_{i}.png"
                        
                    if os.path.exists(os.path.join(save_dir, file_name)):
                        conflict = True
                        break
                if conflict: break
            if not conflict:
                break
            batch_idx += 1
            
        count = 0
        img_h, img_w = self.cv_raw_img.shape[:2]
        for j in range(self.spin_ny.value()):
            for i in range(self.spin_nx.value()):
                x = base_x + i * self.spin_dx.value()
                y = base_y + j * self.spin_dy.value()
                if x < 0 or y < 0 or x + w > img_w or y + h > img_h: continue
                crop_img = self.cv_raw_img[y:y+h, x:x+w]
                
                if is_single:
                    file_name = f"{prefix}_{batch_idx}.png" if batch_idx > 1 else f"{prefix}.png"
                else:
                    file_name = f"{prefix}_{batch_idx}_{j}_{i}.png" if batch_idx > 1 else f"{prefix}_{j}_{i}.png"
                    
                cv2.imencode('.png', crop_img)[1].tofile(os.path.join(save_dir, file_name))
                count += 1
                
        QMessageBox.information(self, "裁切完成", f"成功裁切並儲存了 {count} 張圖片到：\n{save_dir}")

    def dragEnterEvent(self, event: QDragEnterEvent):
        if event.mimeData().hasUrls(): event.acceptProposedAction()

    def dropEvent(self, event: QDropEvent):
        urls = event.mimeData().urls()
        if urls:
            file_path = urls[0].toLocalFile()
            if file_path.lower().endswith(('.png', '.jpg', '.jpeg', '.bmp')):
                self.raw_file_path = file_path
                self.current_img_name = os.path.basename(file_path)
                self.cv_raw_img = cv2.imdecode(np.fromfile(file_path, dtype=np.uint8), cv2.IMREAD_COLOR)
                self.clear_points()
                self.tabs.setCurrentIndex(0) 
                self.view.load_cv_mat(self.cv_raw_img, is_binarized=False)
                self.slider_history.clear()
                self.push_slider_history()
                self.update_binarization(load_to_view=False)

    def on_db_files_dropped(self, files):
        t = self.slider_thresh.value()
        m = self.slider_morph.value()
        is_inv = self.chk_invert.isChecked()
        for f in files:
            cv_raw = cv2.imdecode(np.fromfile(f, dtype=np.uint8), cv2.IMREAD_COLOR)
            if cv_raw is None: continue
            gray = cv2.cvtColor(cv_raw, cv2.COLOR_BGR2GRAY)
            _, bin_img = cv2.threshold(gray, t, 255, cv2.THRESH_BINARY)
            if is_inv: bin_img = cv2.bitwise_not(bin_img)
            if m > 0: bin_img = cv2.dilate(bin_img, cv2.getStructuringElement(cv2.MORPH_RECT, (m+1, m+1)))
            elif m < 0: bin_img = cv2.erode(bin_img, cv2.getStructuringElement(cv2.MORPH_RECT, (abs(m)+1, abs(m)+1)))
            
            name = os.path.basename(f)
            base_name = name
            counter = 1
            while name in self.icon_database:
                name = f"{base_name}_{counter}"
                counter += 1
                
            self.icon_database[name] = {"raw": cv_raw.copy(), "bin": bin_img.copy()}
            self.list_icons.addItem(f"📊 {name}")
        # 移除彈窗

    def update_binarization(self, load_to_view=True):
        if self.cv_raw_img is None: return
        gray = cv2.cvtColor(self.cv_raw_img, cv2.COLOR_BGR2GRAY)
        t, m = self.slider_thresh.value(), self.slider_morph.value()
        is_inv = self.chk_invert.isChecked()
        
        self.lbl_thresh.setText(f"二值化閥值 (灰階): {t}")
        _, binarized = cv2.threshold(gray, t, 255, cv2.THRESH_BINARY)
        if is_inv: binarized = cv2.bitwise_not(binarized)
        
        self.lbl_morph.setText(f"邊緣結構優化 (膨脹/腐蝕): {m}")
        if m > 0:
            binarized = cv2.dilate(binarized, cv2.getStructuringElement(cv2.MORPH_RECT, (m + 1, m + 1)))
        elif m < 0:
            binarized = cv2.erode(binarized, cv2.getStructuringElement(cv2.MORPH_RECT, (abs(m) + 1, abs(m) + 1)))
        self.cv_bin_img = binarized
        
        if self.current_img_name in self.icon_database:
            self.icon_database[self.current_img_name]["bin"] = self.cv_bin_img.copy()
            
        for name, data in self.icon_database.items():
            gray_db = cv2.cvtColor(data["raw"], cv2.COLOR_BGR2GRAY)
            _, bin_db = cv2.threshold(gray_db, t, 255, cv2.THRESH_BINARY)
            if is_inv: bin_db = cv2.bitwise_not(bin_db)
            if m > 0: bin_db = cv2.dilate(bin_db, cv2.getStructuringElement(cv2.MORPH_RECT, (m + 1, m + 1)))
            elif m < 0: bin_db = cv2.erode(bin_db, cv2.getStructuringElement(cv2.MORPH_RECT, (abs(m) + 1, abs(m) + 1)))
            self.icon_database[name]["bin"] = bin_db.copy()
            
        if load_to_view and self.tabs.currentIndex() == 1:
            self.view.load_cv_mat(self.cv_bin_img, is_binarized=True, maintain_state=True)

    def export_transparent_mask(self):
        if self.cv_bin_img is None:
            QMessageBox.warning(self, "錯誤", "請先載入圖片並進行二值化處理！")
            return
            
        default_name = "mask.png"
        if hasattr(self, 'current_img_name') and self.current_img_name and self.current_img_name != "Unknown":
            default_name = os.path.splitext(self.current_img_name)[0] + "_mask.png"
            
        file_path, _ = QFileDialog.getSaveFileName(
            self, "匯出透明去背遮罩", 
            default_name, 
            "PNG Images (*.png)"
        )
        if not file_path:
            return
            
        h, w = self.cv_bin_img.shape
        if hasattr(self, 'chk_export_original') and self.chk_export_original.isChecked() and hasattr(self, 'cv_raw_img') and self.cv_raw_img is not None:
            bgr = self.cv_raw_img
        else:
            bgr = np.full((h, w, 3), 255, dtype=np.uint8)
            
        bgra = cv2.merge((bgr[:,:,0], bgr[:,:,1], bgr[:,:,2], self.cv_bin_img))
        
        try:
            # 使用 imencode 來支援 Windows 的中文/萬國碼路徑存檔
            is_success, buffer = cv2.imencode('.png', bgra)
            if is_success:
                buffer.tofile(file_path)
                QMessageBox.information(self, "成功", f"透明去背遮罩已儲存至：\n{file_path}")
            else:
                QMessageBox.critical(self, "錯誤", "影像編碼失敗！")
        except Exception as e:
            QMessageBox.critical(self, "錯誤", f"儲存失敗：\n{str(e)}")

    def add_current_to_db(self):
        if self.cv_bin_img is None or self.cv_raw_img is None:
            QMessageBox.warning(self, "錯誤", "請先拖入一張圖片到主畫面！")
            return
        name = self.current_img_name if self.current_img_name else "Unknown"
        base_name = name
        counter = 1
        while name in self.icon_database:
            name = f"{base_name}_{counter}"
            counter += 1
        self.icon_database[name] = {"raw": self.cv_raw_img.copy(), "bin": self.cv_bin_img.copy()}
        self.list_icons.addItem(f"📊 {name}")

    def auto_diff_matrix(self):
        if self.cv_bin_img is None or self.cv_raw_img is None:
            return
            
        target_name = self.current_img_name
        target_mat = self.cv_bin_img
        reference_names = list(self.icon_database.keys())
        N = len(reference_names)
        
        # 1. 找出所有為白色的目標點 (候選點)
        h, w = target_mat.shape
        target_pts = []
        for y in range(2, h - 2):
            for x in range(2, w - 2):
                if target_mat[y, x] == 255:
                    target_pts.append((x, y))
                    
        # 2. 計算每個候選點能區分哪些參考圖
        point_diffs = {}
        for pt in target_pts:
            x, y = pt
            diff_refs = set()
            for i, ref_name in enumerate(reference_names):
                ref_mat = self.icon_database[ref_name]["bin"]
                if ref_mat.shape != target_mat.shape: continue
                if ref_mat[y, x] == 0:  # 對方是黑色，代表有差異
                    diff_refs.add(i)
            if diff_refs:
                point_diffs[pt] = diff_refs
                
        # 3. 隨機化貪婪搜尋 (GRASP) - 搜尋 200 種高潛力組合找出全域最佳解
        K = self.spin_k.value()
        all_results = []
        
        import random
        # 跑 200 次迴圈，第 0 次是純粹的貪婪，後續加入亂數避免陷入局部最佳解
        for iteration in range(200):
            selected_points = []
            ref_diff_counts = {i: 0 for i in range(N)}
            temp_point_diffs = {k: v for k, v in point_diffs.items()}
            
            for _ in range(K):
                if not temp_point_diffs: break
                
                candidates = []
                for pt, diffs in temp_point_diffs.items():
                    score = 0.0
                    for r in diffs:
                        # 使用指數懲罰 (10^-count)，極度強迫演算法優先拯救「差異點數最少」的參考圖
                        score += 10.0 ** (-ref_diff_counts[r])
                    
                    # 計算與已選點的最小距離，作為同分時的打破僵局條件 (讓點盡量分散)
                    dist_bonus = 0.0
                    if selected_points:
                        dist_bonus = min(math.hypot(pt[0]-sp[0], pt[1]-sp[1]) for sp in selected_points)
                    else:
                        dist_bonus = random.random() # 第一個點隨機打破同分
                        
                    candidates.append((score, dist_bonus, pt))
                    
                # 依分數排序 (主鍵: 分數, 次鍵: 分散距離)
                candidates.sort(key=lambda x: (x[0], x[1]), reverse=True)
                
                # 第 0 次純貪婪；其餘次數從前 5 名中隨機抽，產生不同組合的蝴蝶效應
                if iteration == 0:
                    chosen_pt = candidates[0][2]
                else:
                    top_k = max(1, min(len(candidates), 5))
                    chosen_pt = random.choice(candidates[:top_k])[2]
                    
                selected_points.append(chosen_pt)
                for r in temp_point_diffs[chosen_pt]:
                    ref_diff_counts[r] += 1
                del temp_point_diffs[chosen_pt]
                
            if not selected_points: break
            
            min_diffs = min(ref_diff_counts.values()) if N > 0 else K
            total_diffs = sum(ref_diff_counts.values())
            all_results.append( (min_diffs, total_diffs, selected_points, ref_diff_counts) )
            
        # 整理出不重複的前 3 名最佳組合
        all_results.sort(key=lambda x: (x[0], x[1]), reverse=True)
        distinct_results = []
        seen_sets = set()
        for res in all_results:
            pt_set = frozenset(res[2])
            if pt_set not in seen_sets:
                seen_sets.add(pt_set)
                distinct_results.append(res)
                if len(distinct_results) >= 3:
                    break
                
        code_output = f"// === 自動特徵分析 (GRASP 多點隨機貪婪演算法, {K}點) ===\n"
        code_output += f"// 目標 (主畫面)：{target_name}\n"
        code_output += f"// 參考 (資料庫)：共 {N} 張圖\n\n"
        
        if distinct_results:
            best_min = distinct_results[0][0]
            code_output += f"// 最佳化分析完成！為您提供前 {len(distinct_results)} 組最高分的獨立組合。\n"
            code_output += f"// 保證每張參考圖都至少有 {best_min} 個點與目標圖完全不同。\n"
            if N > 0 and best_min < 3:
                code_output += f"// ⚠️ 警告：最小差異點數小於 3，圖標辨識可能不夠穩固，建議調整二值化閥值或增加取樣點數！\n"
            code_output += "\n"
            
            for rank, res in enumerate(distinct_results):
                min_diffs, total_diffs, pts, ref_diffs_map = res
                code_output += f"// 【推薦組合 {rank + 1}】 (保證最小差異數: {min_diffs}, 總差異分: {total_diffs})\n"
                
                # 自動轉換為 Auto.js 支援的相對座標格式
                first_px, first_py = pts[0]
                fb, fg, fr = self.cv_raw_img[first_py, first_px]
                first_hex = f"#{fr:02X}{fg:02X}{fb:02X}"
                
                code_output += f"        firstColor: \"{first_hex}\",\n"
                code_output += f"        points: [\n"
                
                for i in range(1, len(pts)):
                    px, py = pts[i]
                    b, g, r = self.cv_raw_img[py, px]
                    hex_color = f"#{r:02X}{g:02X}{b:02X}"
                    
                    dx, dy = px - first_px, py - first_py
                    
                    comma = "," if i < len(pts) - 1 else ""
                    pt_diffs = len([ref for ref in self._get_diffs(px, py, reference_names)])
                    code_output += f"            [{dx}, {dy}, \"{hex_color}\"]{comma} // 該點獨立排除 {pt_diffs} 張圖\n"
                code_output += "        ]\n\n"
        else:
            code_output += f"// 找不到任何能區分參考圖的有效特徵點。\n"
            code_output += f"// 說明：目標圖白色區域在其他參考圖中也是白色。\n"
            
        self.text_code_tab2.setPlainText(code_output)

    def _get_diffs(self, px, py, reference_names):
        diff_refs = set()
        for i, ref_name in enumerate(reference_names):
            ref_mat = self.icon_database[ref_name]["bin"]
            if ref_mat.shape != self.cv_bin_img.shape: continue
            if ref_mat[py, px] == 0: diff_refs.add(i)
        return diff_refs

    def on_hover_color(self, x, y, hex_color, rgb):
        if self.tabs.currentIndex() != 0: return
        self.lbl_coord.setText(f"座標 X: {x} Y: {y}")
        self.lbl_color_text.setText(f"<span style='background-color: {hex_color}; border: 1px solid #aaa;'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span> {hex_color}")

    def on_color_picked(self, x, y, hex_color, rgb):
        self.lbl_coord.setText(f"座標 X: {x} Y: {y}")
        self.lbl_color_text.setText(hex_color)
        is_first = self.first_point is None
        if is_first:
            self.first_point = {'x': x, 'y': y, 'color': hex_color}
        else:
            dx = x - self.first_point['x']
            dy = y - self.first_point['y']
            self.points.append({'dx': dx, 'dy': dy, 'color': hex_color})
        marker = PointMarker(is_first, self.view)
        marker.setPos(x, y)
        self.view.scene().addItem(marker)
        self.markers.append(marker)
        self.generate_manual_code()

    def on_region_selected(self, x, y, w, h):
        self.current_region = {'x': x, 'y': y, 'w': w, 'h': h}
        self.lbl_reg_coord.setText(f"起點 X: {x} Y: {y}")
        self.lbl_reg_size.setText(f"寬 W: {w} 高 H: {h}")
        
        self.spin_w.blockSignals(True); self.spin_h.blockSignals(True)
        self.spin_w.setValue(w); self.spin_h.setValue(h)
        self.spin_w.blockSignals(False); self.spin_h.blockSignals(False)
        
        if self.spin_dx.value() == 0 and self.spin_dy.value() == 0:
            self.spin_dx.blockSignals(True); self.spin_dy.blockSignals(True)
            self.spin_dx.setValue(w); self.spin_dy.setValue(h)
            self.spin_dx.blockSignals(False); self.spin_dy.blockSignals(False)
        self.generate_manual_code()
        self.on_array_input_changed()

    def copy_current_output(self):
        from PyQt6.QtWidgets import QToolTip
        from PyQt6.QtGui import QCursor
        if self.output_tabs.currentIndex() == 0:
            QApplication.clipboard().setText(self.text_code.toPlainText())
        else:
            QApplication.clipboard().setText(self.text_desc.toPlainText())
        QToolTip.showText(QCursor.pos(), "✅ 已複製！")

    def generate_manual_code(self):
        code = ""
        desc_html = "<html><body style='font-family: monospace; font-size: 13px;'>"
        if self.current_region and self.current_region['w'] > 0 and self.current_region['h'] > 0:
            cr = self.current_region
            code += f"var region = [{cr['x']}, {cr['y']}, {cr['w']}, {cr['h']}];\n\n"
            desc_html += f"<b>【選取範圍】</b><br>起點: ({cr['x']}, {cr['y']})<br>尺寸: {cr['w']} x {cr['h']}<br><br>"
            
        if self.first_point:
            fp = self.first_point
            code += f'// 手動抓取多點色差代碼\nvar firstColor = "{fp["color"]}";\nvar points = [\n'
            
            color_box = lambda c: f"<span style='background-color: {c}; border: 1px solid #777;'>&nbsp;&nbsp;&nbsp;&nbsp;</span>"
            
            desc_html += f"<b>【基準點 (首點)】</b><br>座標: ({fp['x']}, {fp['y']})<br>顏色: {color_box(fp['color'])} {fp['color']}<br><br>"
            desc_html += f"<b>【偏移點特徵】</b><br>"
            
            compact_points = []
            for i, p in enumerate(self.points):
                comma = "" if i == len(self.points) - 1 else ","
                code += f'    [{p["dx"]}, {p["dy"]}, "{p["color"]}"]{comma}\n'
                desc_html += f"{i+1}. 偏移: (dx: {p['dx']}, dy: {p['dy']}), 顏色: {color_box(p['color'])} {p['color']}<br>"
                compact_points.append(f"{p['dx']},{p['dy']},\"{p['color']}\"")
                
            code += "];\n"
            
            desc_html += f"<br><b>【Auto.js 緊湊字串格式】</b><br>"
            if compact_points:
                desc_html += f'"{fp["color"]}", "{", ".join(compact_points)}"<br>'
            else:
                desc_html += f'"{fp["color"]}", ""<br>'
                
        if code == "": 
            code = "// 尚未選取特徵點或區域"
            desc_html += "尚無描述資訊。"
            
        desc_html += "</body></html>"
            
        self.text_code.setPlainText(code)
        self.text_desc.setHtml(desc_html)

    def on_slider_zoom(self, value):
        self.view.set_zoom(value / 10.0)
        
    def on_view_zoom(self, factor): 
        self.slider_zoom.blockSignals(True)
        self.slider_zoom.setValue(int(factor * 10))
        self.slider_zoom.blockSignals(False)
        self.lbl_zoom.setText(f"{factor:.1f}x")

    def clear_points(self):
        self.first_point = None
        self.points = []
        self.current_region = None
        for m in self.markers: self.view.scene().removeItem(m)
        self.markers.clear()
        if self.view.selection_rect:
            self.view.scene().removeItem(self.view.selection_rect)
            self.view.selection_rect = None
        for r in self.view.preview_rects: self.view.scene().removeItem(r)
        self.view.preview_rects.clear()
        self.lbl_coord.setText("座標 X: - Y: -"); self.lbl_color_text.setText("-")
        self.lbl_reg_coord.setText("起點 X: - Y: -"); self.lbl_reg_size.setText("寬 W: - 高 H: -")
        self.generate_manual_code()

if __name__ == '__main__':
    app = QApplication(sys.argv)
    window = ColorPickerApp()
    window.show()
    sys.exit(app.exec())
