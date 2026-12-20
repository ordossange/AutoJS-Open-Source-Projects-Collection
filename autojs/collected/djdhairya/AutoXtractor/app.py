# =========================================================
# app.py
# =========================================================

import sys
import os
import cv2
import numpy as np
import pandas as pd

import pillow_avif

from pillow_heif import register_heif_opener
register_heif_opener()

from PIL import Image

from PyQt6.QtWidgets import (
    QApplication,
    QWidget,
    QLabel,
    QPushButton,
    QFileDialog,
    QMessageBox,
    QVBoxLayout,
    QHBoxLayout,
    QProgressBar,
    QListWidget,
    QListWidgetItem,
    QSplitter,
    QTableWidget,
    QTableWidgetItem,
    QHeaderView
)

from PyQt6.QtGui import (
    QPixmap,
    QImage,
    QIcon
)

from PyQt6.QtCore import (
    Qt,
    QThread,
    pyqtSignal
)

from backend import (
    pdf_to_images,
    ModelLoader,
    TableDetector,
    OCRExtractor,
    remove_duplicate_detections,
    clean_bom_dataframe,
    is_likely_table,
    is_bom_table,
    resource_path
)

# =========================================================
# PIL → QIMAGE
# =========================================================

def pil_to_qimage(pil_img):

    img = pil_img.convert("RGB")

    data = img.tobytes("raw", "RGB")

    qimg = QImage(
        data,
        img.width,
        img.height,
        img.width * 3,
        QImage.Format.Format_RGB888
    )

    return qimg

# =========================================================
# DETECTION THREAD
# =========================================================

class DetectionWorker(QThread):

    finished = pyqtSignal(dict)

    progress = pyqtSignal(str)

    error = pyqtSignal(str)

    def __init__(self, pages):

        super().__init__()

        self.pages = pages

    def run(self):

        try:

            processor, detr_model = (
                ModelLoader.load_detr_model()
            )

            yolo_model = (
                ModelLoader.load_yolo_model()
            )

            all_detections = {}

            total_pages = len(self.pages)

            for page_idx, page in enumerate(self.pages):

                self.progress.emit(
                    f"Detecting Page "
                    f"{page_idx+1}/{total_pages}"
                )

                detections = []

                # DETR
                detr = (
                    TableDetector.detect_tables_detr(
                        page,
                        processor,
                        detr_model,
                        0.15
                    )
                )

                detections.extend(detr)

                # YOLO
                yolo = (
                    TableDetector.detect_tables_yolo(
                        page,
                        yolo_model,
                        0.20
                    )
                )

                detections.extend(yolo)

                detections = (
                    remove_duplicate_detections(
                        detections
                    )
                )

                valid = []

                for det in detections:

                    x1, y1, x2, y2 = det["box"]

                    crop = page.crop(
                        (x1, y1, x2, y2)
                    )

                    if is_likely_table(crop):

                        valid.append(det)

                all_detections[
                    page_idx
                ] = valid

            self.finished.emit(
                all_detections
            )

        except Exception as e:

            self.error.emit(str(e))

# =========================================================
# MAIN WINDOW
# =========================================================

class MainWindow(QWidget):

    def __init__(self):

        super().__init__()

        self.setWindowTitle(
            "AutoXtractor AI"
        )

        self.resize(1900, 1000)

        self.setWindowIcon(
            QIcon(resource_path("assets/app.ico"))
        )

        # =================================================
        # DATA
        # =================================================

        self.pdf_pages = []

        self.current_page = 0

        self.page_detections = {}

        self.current_pil = None

        self.selected_detection = None

        self.selected_page = 0

        self.extracted_tables = []

        # =================================================
        # MAIN LAYOUT
        # =================================================

        main_layout = QHBoxLayout(self)

        # =================================================
        # SIDEBAR
        # =================================================

        sidebar_layout = QVBoxLayout()

        self.upload_btn = QPushButton(
            "📂 Upload Drawing/PDF"
        )

        self.extract_btn = QPushButton(
            "🧠 Extract Table"
        )

        self.download_btn = QPushButton(
            "⬇ Download Excel"
        )

        self.prev_btn = QPushButton(
            "⬅ Prev Page"
        )

        self.next_btn = QPushButton(
            "Next Page ➡"
        )

        self.status_label = QLabel(
            "Ready"
        )

        self.progress = QProgressBar()

        self.progress.setVisible(False)

        self.page_list = QListWidget()

        sidebar_layout.addWidget(
            self.upload_btn
        )

        sidebar_layout.addWidget(
            self.extract_btn
        )

        sidebar_layout.addWidget(
            self.download_btn
        )

        sidebar_layout.addWidget(
            self.prev_btn
        )

        sidebar_layout.addWidget(
            self.next_btn
        )

        sidebar_layout.addWidget(
            self.status_label
        )

        sidebar_layout.addWidget(
            self.progress
        )

        sidebar_layout.addWidget(
            self.page_list
        )

        sidebar_layout.addStretch()

        # =================================================
        # IMAGE AREA
        # =================================================

        splitter = QSplitter()

        self.original_label = QLabel()

        self.original_label.setAlignment(
            Qt.AlignmentFlag.AlignCenter
        )

        self.original_label.setStyleSheet(
            "border:1px solid gray;"
        )

        self.detected_label = QLabel()

        self.detected_label.setAlignment(
            Qt.AlignmentFlag.AlignCenter
        )

        self.detected_label.setStyleSheet(
            "border:1px solid gray;"
        )

        splitter.addWidget(
            self.original_label
        )

        splitter.addWidget(
            self.detected_label
        )

        # =================================================
        # TABLE
        # =================================================

        self.result_table = QTableWidget()

        # =================================================
        # RIGHT SIDE
        # =================================================

        right_layout = QVBoxLayout()

        right_layout.addWidget(
            splitter,
            4
        )

        right_layout.addWidget(
            self.result_table,
            2
        )

        # =================================================
        # MAIN
        # =================================================

        main_layout.addLayout(
            sidebar_layout,
            1
        )

        main_layout.addLayout(
            right_layout,
            4
        )

        # =================================================
        # EVENTS
        # =================================================

        self.upload_btn.clicked.connect(
            self.upload_file
        )

        self.extract_btn.clicked.connect(
            self.extract_tables
        )

        self.download_btn.clicked.connect(
            self.download_excel
        )

        self.prev_btn.clicked.connect(
            self.prev_page
        )

        self.next_btn.clicked.connect(
            self.next_page
        )

        self.page_list.itemClicked.connect(
            self.page_clicked
        )

        self.detected_label.mousePressEvent = (
            self.select_detection
        )

    # =====================================================
    # UPLOAD FILE
    # =====================================================

    def upload_file(self):

        file_path, _ = QFileDialog.getOpenFileName(

            self,

            "Select Drawing/PDF",

            "",

            "Images/PDF (*.png *.jpg *.jpeg *.bmp *.tiff *.tif *.avif *.webp *.pdf)"
        )

        if not file_path:
            return

        try:

            self.status_label.setText(
            "Loading..."
            )

            QApplication.processEvents()

            ext = os.path.splitext(
                file_path
            )[1].lower()

        # =====================================
        # PDF
        # =====================================

            if ext == ".pdf":

                self.pdf_pages = pdf_to_images(
                    file_path,
                    zoom=2.5
                )

        # =====================================
        # IMAGE / TIFF / WEBP / AVIF
        # =====================================

            else:

                Image.MAX_IMAGE_PIXELS = None

                img = Image.open(file_path)

                # Multi-page TIFF
                if getattr(img, "n_frames", 1) > 1:

                    self.pdf_pages = []

                    for frame in range(img.n_frames):

                        img.seek(frame)

                        page = img.copy().convert("RGB")

                        page.thumbnail(
                            (3500, 3500),
                            Image.LANCZOS
                        )

                    self.pdf_pages.append(page)

                else:

                # WEBP / GIF safety
                    if getattr(img, "is_animated", False):
                        img.seek(0)

                    img = img.convert("RGB")

                    img.thumbnail(
                        (3500, 3500),
                        Image.LANCZOS
                    )

                    self.pdf_pages = [img]

        # =====================================
        # RESET UI
        # =====================================

            self.current_page = 0

            self.page_detections = {}

            self.selected_detection = None

            self.page_list.clear()

            for i in range(len(self.pdf_pages)):

                self.page_list.addItem(
                    QListWidgetItem(
                    f"Page {i+1}"
                )
            )

            self.show_page(0)

            self.run_detection()

        except Exception as e:

            QMessageBox.critical(
            self,
            "Upload Failed",
            str(e)
        )

    # =====================================================
    # SHOW PAGE
    # =====================================================

    def show_page(self, page_idx):

        self.current_page = page_idx

        self.current_pil = self.pdf_pages[
            page_idx
        ]

        detections = self.page_detections.get(
            page_idx,
            []
        )

        draw = np.array(
            self.current_pil.copy()
        )

        for idx, det in enumerate(detections):

            x1, y1, x2, y2 = det["box"]

            color = (0,255,0)

            thickness = 4

            if idx == self.selected_detection:

                color = (255,0,0)

                thickness = 6

            cv2.rectangle(
                draw,
                (x1,y1),
                (x2,y2),
                color,
                thickness
            )

        detected_img = Image.fromarray(draw)

        self.show_image(
            self.current_pil,
            self.original_label
        )

        self.show_image(
            detected_img,
            self.detected_label
        )

    # =====================================================
    # SHOW IMAGE
    # =====================================================

    def show_image(self, pil_img, label):

        qimg = pil_to_qimage(pil_img)

        pixmap = QPixmap.fromImage(qimg)

        scaled = pixmap.scaled(

            label.size(),

            Qt.AspectRatioMode.KeepAspectRatio,

            Qt.TransformationMode.SmoothTransformation
        )

        label.setPixmap(scaled)

    # =====================================================
    # PAGE CLICK
    # =====================================================

    def page_clicked(self, item):

        idx = self.page_list.row(item)

        self.show_page(idx)

    # =====================================================
    # PAGE NAVIGATION
    # =====================================================

    def prev_page(self):

        if self.current_page > 0:

            self.show_page(
                self.current_page - 1
            )

    def next_page(self):

        if self.current_page < len(self.pdf_pages)-1:

            self.show_page(
                self.current_page + 1
            )

    # =====================================================
    # RUN DETECTION
    # =====================================================

    def run_detection(self):

        self.progress.setVisible(True)

        self.progress.setRange(0,0)

        self.worker = DetectionWorker(
            self.pdf_pages
        )

        self.worker.progress.connect(
            self.status_label.setText
        )

        self.worker.finished.connect(
            self.detection_finished
        )

        self.worker.error.connect(
            self.detection_error
        )

        self.worker.start()

    # =====================================================
    # DETECTION FINISHED
    # =====================================================

    def detection_finished(self, detections):

        self.page_detections = detections

        self.progress.setVisible(False)

        self.show_page(0)

        self.status_label.setText(
            "✅ Detection Completed"
        )

    # =====================================================
    # DETECTION ERROR
    # =====================================================

    def detection_error(self, msg):

        self.progress.setVisible(False)

        QMessageBox.critical(
            self,
            "Detection Error",
            msg
        )

    # =====================================================
    # SELECT DETECTION
    # =====================================================

    def select_detection(self, event):

        detections = self.page_detections.get(
            self.current_page,
            []
        )

        if not detections:
            return

        label_w = self.detected_label.width()

        label_h = self.detected_label.height()

        img_w = self.current_pil.width

        img_h = self.current_pil.height

        scale = min(
            label_w / img_w,
            label_h / img_h
        )

        display_w = img_w * scale

        display_h = img_h * scale

        offset_x = (label_w - display_w) / 2

        offset_y = (label_h - display_h) / 2

        x = (event.pos().x() - offset_x) / scale

        y = (event.pos().y() - offset_y) / scale

        for idx, det in enumerate(detections):

            x1, y1, x2, y2 = det["box"]

            if x1 <= x <= x2 and y1 <= y <= y2:

                self.selected_detection = idx

                self.selected_page = self.current_page

                self.show_page(
                    self.current_page
                )

                return

    # =====================================================
    # EXTRACT TABLE
    # =====================================================

    def extract_tables(self):

        if self.selected_detection is None:
            return

        detections = self.page_detections[
            self.selected_page
        ]

        det = detections[
            self.selected_detection
        ]

        x1, y1, x2, y2 = det["box"]

        page = self.pdf_pages[
            self.selected_page
        ]

        crop = page.crop(
            (x1,y1,x2,y2)
        )

        # REMOVE BORDER NOISE
        crop = crop.crop((
            5,
            5,
            crop.width - 5,
            crop.height - 5
        ))

        self.status_label.setText(
            "Running OCR..."
        )

        QApplication.processEvents()

        result, raw_text = (
            OCRExtractor.extract_table(
                crop
            )
        )

        if not isinstance(
            result,
            pd.DataFrame
        ):
            return

        result = clean_bom_dataframe(
            result
        )

        self.extracted_tables.append(
            result
        )

        self.show_dataframe(result)

        self.status_label.setText(
            "✅ OCR Completed"
        )

    # =====================================================
    # SHOW DATAFRAME
    # =====================================================

    def show_dataframe(self, df):

        self.result_table.clear()

        rows = len(df)

        cols = len(df.columns)

        self.result_table.setRowCount(rows)

        self.result_table.setColumnCount(cols)

        self.result_table.setHorizontalHeaderLabels(
            [str(c) for c in df.columns]
        )

        for row in range(rows):

            for col in range(cols):

                value = str(
                    df.iat[row, col]
                )

                item = QTableWidgetItem(
                    value
                )

                item.setTextAlignment(
                    Qt.AlignmentFlag.AlignCenter
                )

                self.result_table.setItem(
                    row,
                    col,
                    item
                )

        self.result_table.horizontalHeader().setSectionResizeMode(
            QHeaderView.ResizeMode.Stretch
        )

        self.result_table.resizeRowsToContents()

        self.result_table.setAlternatingRowColors(True)

        self.result_table.setStyleSheet("""

            QTableWidget {
                font-size: 13px;
                gridline-color: #444;
            }

            QHeaderView::section {
                background-color: #333;
                color: white;
                padding: 5px;
                border: 1px solid #555;
            }

        """)

    # =====================================================
    # DOWNLOAD EXCEL
    # =====================================================

    def download_excel(self):

        if not self.extracted_tables:
            return

        output_path, _ = QFileDialog.getSaveFileName(

            self,

            "Save Excel",

            "",

            "Excel Files (*.xlsx)"
        )

        if not output_path:
            return

        with pd.ExcelWriter(
            output_path,
            engine="openpyxl"
        ) as writer:

            for i, df in enumerate(
                self.extracted_tables
            ):

                df.to_excel(
                    writer,
                    sheet_name=f"Table_{i+1}",
                    index=False
                )

        self.status_label.setText(
            "✅ Excel Saved"
        )

# =========================================================
# RUN APP
# =========================================================

if __name__ == "__main__":

    app = QApplication(sys.argv)

    window = MainWindow()

    window.show()

    sys.exit(app.exec())