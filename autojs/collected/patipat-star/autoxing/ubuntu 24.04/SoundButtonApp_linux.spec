# -*- mode: python ; coding: utf-8 -*-
# SoundButtonApp.spec — Ubuntu/Linux version
# หมายเหตุ: ชื่อไฟล์นี้คงไว้ตามต้นฉบับเพื่อความเข้ากันได้ แต่แพ็กเกจจริงคือ app.py
# (แอปนับนิ้วมือ YOLO-Pose + MediaPipe) ไม่ใช่แอปปุ่มเล่นเสียงตามที่ระบุใน README เดิม

a = Analysis(
    ['app.py'],
    pathex=[],
    binaries=[],
    datas=[('yolov8n-pose.pt', '.'), ('hand_landmarker.task', '.')],
    hiddenimports=[],
    hookspath=[],
    hooksconfig={},
    runtime_hooks=[],
    excludes=[],
    noarchive=False,
)
pyz = PYZ(a.pure)

exe = EXE(
    pyz,
    a.scripts,
    [],
    exclude_binaries=True,
    name='SoundButtonApp',
    debug=False,
    bootloader_ignore_signals=False,
    strip=False,
    upx=True,
    console=True,
    disable_windowed_traceback=False,
    argv_emulation=False,
    target_arch=None,
    codesign_identity=None,
    entitlements_file=None,
    # บน Linux ไม่ต้องระบุ icon (PyInstaller ใช้ .ico ของ Windows เท่านั้น) จึงตัดออก
)
coll = COLLECT(
    exe,
    a.binaries,
    a.datas,
    strip=False,
    upx=True,
    upx_exclude=[],
    name='SoundButtonApp',
)
