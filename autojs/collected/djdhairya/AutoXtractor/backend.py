import cv2
import numpy as np
from PIL import Image
import warnings
import requests
from io import BytesIO
import pandas as pd
import base64
import os
import sys
import fitz
import re

os.environ["TF_CPP_MIN_LOG_LEVEL"] = "3"
os.environ["CUDA_MODULE_LOADING"] = "LAZY"

import torch
from transformers import (
    DetrImageProcessor,
    DetrForObjectDetection
)

from ultralytics import YOLO
import logging

logging.getLogger().setLevel(logging.ERROR)

warnings.filterwarnings(
    "ignore",
    category=FutureWarning
)

# =========================================================
# DEVICE
# =========================================================

DEVICE = "cuda" if torch.cuda.is_available() else "cpu"

print("===================================")
print("USING DEVICE:", DEVICE)

if DEVICE == "cuda":
    print("GPU:", torch.cuda.get_device_name(0))

print("===================================")


# =========================================================
# RESOURCE PATH
# =========================================================

def resource_path(relative_path):

    try:
        base_path = sys._MEIPASS

    except:
        base_path = os.path.abspath(".")

    return os.path.join(
        base_path,
        relative_path
    )


# =========================================================
# SAFE LOAD
# =========================================================

original_load = torch.load

def safe_load(*args, **kwargs):

    kwargs["weights_only"] = False

    return original_load(*args, **kwargs)

torch.load = safe_load


# =========================================================
# OCR RESIZE
# =========================================================

def resize_for_ocr(
    image: Image.Image,
    max_size: int = 850
) -> Image.Image:

    w, h = image.size

    if max(w, h) > max_size:

        scale = max_size / max(w, h)

        image = image.resize(
            (
                int(w * scale),
                int(h * scale)
            ),
            Image.LANCZOS
        )

    return image


# =========================================================
# PDF TO IMAGES
# =========================================================

def pdf_to_images(
    pdf_path,
    zoom=2.5
):

    images = []

    pdf = fitz.open(pdf_path)

    for page_num in range(len(pdf)):

        page = pdf.load_page(page_num)

        mat = fitz.Matrix(zoom, zoom)

        pix = page.get_pixmap(
            matrix=mat,
            alpha=False
        )

        img = Image.frombytes(
            "RGB",
            [pix.width, pix.height],
            pix.samples
        )

        img.thumbnail((1800, 1800))

        images.append(img)

    pdf.close()

    return images


# =========================================================
# IOU
# =========================================================

def calculate_iou(box1, box2):

    x1 = max(box1[0], box2[0])
    y1 = max(box1[1], box2[1])
    x2 = min(box1[2], box2[2])
    y2 = min(box1[3], box2[3])

    inter = max(0, x2 - x1) * max(0, y2 - y1)

    area1 = (
        (box1[2] - box1[0]) *
        (box1[3] - box1[1])
    )

    area2 = (
        (box2[2] - box2[0]) *
        (box2[3] - box2[1])
    )

    union = area1 + area2 - inter

    if union == 0:
        return 0

    return inter / union


# =========================================================
# REMOVE DUPLICATES
# =========================================================

def remove_duplicate_detections(
    detections,
    iou_threshold=0.5
):

    filtered = []

    for det in detections:

        keep = True

        for f in filtered:

            iou = calculate_iou(
                det["box"],
                f["box"]
            )

            if iou > iou_threshold:

                keep = False
                break

        if keep:
            filtered.append(det)

    return filtered

# =========================================================
# TABLE FILTER
# =========================================================

def is_likely_table(pil_image):

    try:

        img = np.array(
            pil_image.convert("L")
        )

        # =============================================
        # THRESHOLD
        # =============================================

        thresh = cv2.threshold(

            img,

            180,

            255,

            cv2.THRESH_BINARY_INV

        )[1]

        # =============================================
        # HORIZONTAL LINES
        # =============================================

        horizontal = cv2.morphologyEx(

            thresh,

            cv2.MORPH_OPEN,

            cv2.getStructuringElement(

                cv2.MORPH_RECT,

                (40, 1)
            )
        )

        # =============================================
        # VERTICAL LINES
        # =============================================

        vertical = cv2.morphologyEx(

            thresh,

            cv2.MORPH_OPEN,

            cv2.getStructuringElement(

                cv2.MORPH_RECT,

                (1, 40)
            )
        )

        # =============================================
        # SCORE
        # =============================================

        score = (

            cv2.countNonZero(horizontal) +

            cv2.countNonZero(vertical)

        ) / (img.shape[0] * img.shape[1])

        return score > 0.005

    except:

        return False

# =========================================================
# BOM FILTER
# =========================================================

def is_bom_table(text):

    try:

        text = str(text).lower()

        keywords = [

            "item",

            "qty",

            "quantity",

            "part",

            "description",

            "material",

            "part number",

            "parts list",

            "bill of material",

            "bom"
        ]

        score = 0

        for k in keywords:

            if k in text:

                score += 1

        return score >= 2

    except:

        return False

# =========================================================
# MODEL LOADER
# =========================================================

class ModelLoader:

    _detr_processor = None
    _detr_model = None
    _yolo_model = None

    @classmethod
    def load_detr_model(
        cls,
        local_path="models/detr-doc-table-detection"
    ):

        if cls._detr_processor is None:

            model_path = resource_path(local_path)

            print(
                f"Loading DETR model from: {model_path}"
            )

            cls._detr_processor = (
                DetrImageProcessor.from_pretrained(
                    model_path,
                    local_files_only=True
                )
            )

            cls._detr_model = (
                DetrForObjectDetection.from_pretrained(
                    model_path,
                    local_files_only=True
                )
            )

            cls._detr_model.to(DEVICE)
            cls._detr_model.eval()

        return (
            cls._detr_processor,
            cls._detr_model
        )

    @classmethod
    def load_yolo_model(
        cls,
        path="models/best_bom.pt"
    ):

        if cls._yolo_model is None:

            cls._yolo_model = YOLO(
                resource_path(path)
            )

            cls._yolo_model.to(DEVICE)

        return cls._yolo_model


# =========================================================
# TABLE DETECTOR
# =========================================================

class TableDetector:

    @staticmethod
    def detect_tables_detr(
        pil_image,
        processor,
        model,
        detr_conf=0.6
    ):

        detections = []

        small_img = pil_image.copy()

        # FAST DETR
        small_img.thumbnail((960, 960))

        scale_x = (
            pil_image.width / small_img.width
        )

        scale_y = (
            pil_image.height / small_img.height
        )

        inputs = processor(
            images=small_img,
            return_tensors="pt"
        ).to(DEVICE)

        with torch.no_grad():

            outputs = model(**inputs)

        target_sizes = torch.tensor(
            [small_img.size[::-1]]
        ).to(DEVICE)

        results = (
            processor.post_process_object_detection(
                outputs,
                target_sizes=target_sizes,
                threshold=detr_conf
            )[0]
        )

        for score, box in zip(
            results["scores"],
            results["boxes"]
        ):

            if score.item() >= detr_conf:

                x1, y1, x2, y2 = box.tolist()

                x1 *= scale_x
                x2 *= scale_x
                y1 *= scale_y
                y2 *= scale_y

                detections.append({

                    "box": [
                        int(x1),
                        int(y1),
                        int(x2),
                        int(y2)
                    ],

                    "method": "DETR"
                })

        return detections

    @staticmethod
    def detect_tables_yolo(
        pil_image,
        model,
        yolo_conf=0.45
    ):

        detections = []

        results = model(
            pil_image,
            conf=yolo_conf,
            verbose=False,
            device=DEVICE
        )

        for result in results:

            for box in result.boxes:

                x1, y1, x2, y2 = map(
                    int,
                    box.xyxy[0].tolist()
                )

                conf = box.conf.item()

                if conf >= yolo_conf:

                    detections.append({

                        "box": [
                            x1,
                            y1,
                            x2,
                            y2
                        ],

                        "method": "YOLO"
                    })

        return detections


# =========================================================
# OCR EXTRACTOR
# =========================================================

class OCRExtractor:

    @staticmethod
    def extract_table(crop_image):

        try:

            crop = resize_for_ocr(
                crop_image
            )

            # ====================================
            # UPSCALE SMALL TABLES
            # ====================================

            w, h = crop.size

            if w < 1200:

                crop = crop.resize(
                    (
                        int(w * 2),
                        int(h * 2)
                    ),
                    Image.LANCZOS
                )

            # ====================================
            # IMAGE PREPROCESSING
            # ====================================

            img = np.array(crop)

            gray = cv2.cvtColor(
                img,
                cv2.COLOR_RGB2GRAY
            )

            # FAST BLUR
            gray = cv2.GaussianBlur(
                gray,
                (3, 3),
                0
            )

            # SHARPEN
            kernel = np.array([
                [0, -1, 0],
                [-1, 5,-1],
                [0, -1, 0]
            ])

            gray = cv2.filter2D(
                gray,
                -1,
                kernel
            )

            # THRESHOLD
            gray = cv2.adaptiveThreshold(
                gray,
                255,
                cv2.ADAPTIVE_THRESH_GAUSSIAN_C,
                cv2.THRESH_BINARY,
                11,
                2
            )

            crop = Image.fromarray(gray).convert("RGB")

            # ====================================
            # BASE64
            # ====================================

            buffered = BytesIO()

            crop.save(
                buffered,
                format="PNG"
            )

            img_base64 = base64.b64encode(
                buffered.getvalue()
            ).decode()

            # ====================================
            # OCR REQUEST
            # ====================================

            response = requests.post(

                "http://localhost:11434/api/generate",

                json={

                    "model": "glm-ocr",

                    "prompt": """

You are an industrial engineering BOM OCR system.

STRICT RULES:
- NEVER return HTML
- NEVER return XML
- NEVER return markdown
- NEVER return JSON
- NEVER return <table> tags
- ONLY return plain text rows
- Use "|" between columns
- One row per line
- Preserve exact text
- Preserve quantities
- Preserve part numbers
- Preserve row order
- Preserve column order
- Do not summarize
- Do not explain
- Ignore table borders and grid lines

Return ONLY table rows.

                    """,

                    "images": [img_base64],

                    "stream": False
                },

                timeout=900
            )

            if response.status_code != 200:

                return (
                    f"❌ Ollama Error {response.status_code}",
                    None
                )

            text = response.json().get(
                "response",
                ""
            ).strip()

            # ====================================
            # REMOVE MARKDOWN
            # ====================================

            text = text.replace(
                "```html",
                ""
            )

            text = text.replace(
                "```",
                ""
            )

            # ====================================
            # HTML CLEANER
            # ====================================

            if "<table" in text.lower():

                rows = re.findall(
                    r"<tr.*?>(.*?)</tr>",
                    text,
                    flags=re.DOTALL | re.IGNORECASE
                )

                cleaned_lines = []

                for row in rows:

                    cols = re.findall(
                        r"<t[dh].*?>(.*?)</t[dh]>",
                        row,
                        flags=re.DOTALL | re.IGNORECASE
                    )

                    cols = [
                        re.sub(r"<.*?>", "", c).strip()
                        for c in cols
                    ]

                    cols = [
                        c for c in cols
                        if c
                    ]

                    if cols:

                        cleaned_lines.append(
                            " | ".join(cols)
                        )

                text = "\n".join(cleaned_lines)

            print("\n========== OCR RAW ==========")
            print(text)
            print("=============================\n")

            if not text:

                return (
                    "No text detected",
                    None
                )

            # ====================================
            # FILTER HTML LINES
            # ====================================

            lines = [

                line.strip()

                for line in text.split("\n")

                if line.strip()
                and "<table" not in line.lower()
                and "</table>" not in line.lower()
                and "<thead" not in line.lower()
                and "</thead>" not in line.lower()
                and "<tbody" not in line.lower()
                and "</tbody>" not in line.lower()
            ]

            table = []

            # ====================================
            # PARSE TABLE
            # ====================================

            for line in lines:

                if "|" in line:

                    row = [
                        cell.strip()
                        for cell in line.split("|")
                    ]

                    row = [
                        r for r in row
                        if r
                    ]

                else:

                    row = re.split(
                        r"\s{2,}|\t",
                        line.strip()
                    )

                    if len(row) <= 1:

                        row = line.strip().split()

                if row:
                    table.append(row)

            if not table:

                return text, None

            # ====================================
            # NORMALIZE ROWS
            # ====================================

            max_cols = max(
                len(r)
                for r in table
            )

            table = [

                r + [""] * (
                    max_cols - len(r)
                )

                for r in table
            ]

            # ====================================
            # DATAFRAME
            # ====================================

            headers = table[0]
            rows = table[1:]

            df = pd.DataFrame(
                rows,
                columns=headers
            )

            return df, table

        except requests.exceptions.ConnectionError:

            return (
                "❌ Cannot connect to Ollama. Please run: ollama serve",
                None
            )

        except Exception as e:

            return (
                f"GLM-OCR Error: {str(e)}",
                None
            )


# =========================================================
# CLEAN DATAFRAME
# =========================================================

def clean_bom_dataframe(df):

    if isinstance(df, str):

        return df

    try:

        df = df.copy()

        df.columns = [

            str(col).strip()

            for col in df.columns
        ]

        return df

    except:

        return df