# AutoXtractor AI

AutoXtractor AI is a desktop application that automatically detects engineering/BOM (Bill of Materials) tables from PDFs and technical drawings, extracts the table content using AI-powered OCR, and exports the results to Excel.

## Theoretical  Background

Engineering drawings contain critical information in the form of Bill of Materials (BOM) tables and technical notes. Traditionally, extracting this data is done manually, which is time-consuming and error-prone.
This project is based on modern Computer Vision and OCR techniques to automate the process. It uses a hybrid table detection approach:
DETR (Table Transformer) – Best for detecting well-bordered tables
YOLOv8 – Highly effective for borderless and irregular tables found in assembly drawings
For text extraction, GLM-OCR (a multi-modal OCR model) is used. It supports multiple languages (English, French, German) and technical symbols with high accuracy.
After detection and extraction, post-processing techniques such as row-column alignment, header detection, and merged-cell handling are applied. The final output is converted into clean, structured Excel sheets.
This combination of object detection, multi-modal OCR, and intelligent post-processing forms the theoretical foundation of the AutoXtractor system.

## Features

- Detects tables using a hybrid approach:
  - DETR table detection model
  - YOLO-based BOM table detector
- Supports:
  - PDF files
  - PNG
  - JPG / JPEG
  - BMP
  - TIFF / TIF (including multi-page TIFF)
  - WEBP
  - AVIF
- Interactive GUI built with PyQt6
- AI-powered OCR extraction using GLM-OCR through Ollama
- Excel export with multiple extracted tables saved into separate sheets
- Automatic duplicate table detection filtering
- BOM/table validation and cleaning

---

## Project Structure

```text
AutoXtractor/
│
├── app.py                     # Main GUI application
├── backend.py                 # Detection, OCR, utilities
├── assets/
│   └── app.ico
│
├── models/
│   ├── detr-doc-table-detection/
│   └── best_bom.pt
│
├── AutoXtractor.spec          # PyInstaller build file
├── requirements.txt
└── README.md
```

---

## Requirements

### Python

Recommended:

```bash
Python 3.10+
```

### System Requirements

- Windows 10/11
- 8 GB RAM minimum
- NVIDIA GPU recommended
- Ollama installed locally

---

## Clone Repository

```bash
git clone https://github.com/djdhairya/AutoXtractor.git
cd AutoXtractor
```

## Install Dependencies

```bash
pip install -r requirements.txt
```

## Download Required Models

### DETR Table Detection Model

The application expects the DETR model inside:

```text
models/detr-doc-table-detection
```

Use the provided download script:

```bash
python dter.py
```

This downloads:

```text
TahaDouaji/detr-doc-table-detection
```

and stores it locally.

## Dataset

The dataset used for training the YOLO BOM Detection model can be downloaded from Hugging Face:

https://huggingface.co/datasets/djDhairya/AutoXtractor/blob/main/data.zip

Download the ZIP file and extract it before training or fine-tuning the model.

### YOLO BOM Detection Model

Place the trained model at:

```text
models/best_bom.pt
```

---

## Install Ollama

Download and install:

https://ollama.com

Verify installation:

```bash
ollama --version
```

Start the Ollama server:

```bash
ollama serve
```

---

## Install GLM OCR Model

Pull the OCR model used by AutoXtractor:

```bash
ollama pull glm-ocr
```

The application communicates with:

```text
http://localhost:11434
```

If Ollama is not running, OCR extraction will fail.

---

## Running the Application

Launch:

```bash
python app.py
```

---

## How to Use

### 1. Upload Drawing or PDF

Click:

```text
📂 Upload Drawing/PDF
```

Supported formats:

- PDF
- PNG
- JPG
- JPEG
- BMP
- TIFF
- WEBP
- AVIF

### 2. Wait for Table Detection

The application:

1. Converts pages/images.
2. Runs DETR detection.
3. Runs YOLO detection.
4. Removes duplicate detections.
5. Filters non-table regions.

Detected tables are highlighted.

### 3. Select a Table

Click a detected table on the right preview panel.

Selected tables are highlighted.

### 4. Extract Table

Click:

```text
🧠 Extract Table
```

The application:

- Crops the table
- Enhances image quality
- Sends image to GLM OCR
- Parses rows and columns
- Creates a Pandas DataFrame

### 5. Review Results

Extracted data is displayed in the table viewer.

### 6. Export to Excel

Click:

```text
⬇ Download Excel
```

Each extracted table is exported to a separate Excel worksheet.

---

## Building Executable

Using PyInstaller:

```bash
pyinstaller AutoXtractor.spec --clean
```

Or:

```bash
pyinstaller app.py --name AutoXtractor --windowed --onedir --icon=assets/app.ico --add-data "assets;assets" --add-data "models;models" --hidden-import=cv2 --hidden-import=torch --hidden-import=transformers --hidden-import=ultralytics --hidden-import=PIL --hidden-import=numpy --hidden-import=pandas --hidden-import=fitz --hidden-import=requests --hidden-import=PyQt6 --hidden-import=pillow_avif --hidden-import=pillow_heif --collect-all ultralytics --collect-all transformers --collect-all torch --collect-all PyQt6 --clean
```

Generated files will appear inside:

```text
dist/AutoXtractor/AutoXtractor.exe
```

---

## Troubleshooting

### OCR Not Working

Check:

```bash
ollama serve
```

and:

```bash
ollama list
```

Ensure:

```text
glm-ocr
```

is installed.

### DETR Model Not Found

Verify:

```text
models/detr-doc-table-detection
```

exists and contains the downloaded model files.

### YOLO Model Not Found

Verify:

```text
models/best_bom.pt
```

exists.

### CUDA Not Detected

Check:

```python
import torch
print(torch.cuda.is_available())
```

The application automatically falls back to CPU mode.

---

## Workflow

<img width="330" height="744" alt="Screenshot 2026-04-18 230754" src="https://github.com/user-attachments/assets/e94cf221-fe0e-4e31-b91a-22c6cc477d31" />



---

## License

This project is licensed under the MIT License - see the LICENSE file for details.

---

## Results

<img width="1138" height="581" alt="Screenshot 2026-04-20 223444" src="https://github.com/user-attachments/assets/32ddb8c2-af8c-492e-afff-81bbe7c7763e" />
<img width="1207" height="545" alt="Screenshot 2026-04-20 223310" src="https://github.com/user-attachments/assets/57df9f40-b999-4e81-b5e5-98d37b54ab95" />
<img width="1918" height="1011" alt="Screenshot 2026-06-09 102901" src="https://github.com/user-attachments/assets/e3fb10a2-fac6-4b94-a9f4-06fa3cd6d0ab" />

