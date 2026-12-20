from flask import Flask, render_template, request, jsonify
import csv, math, threading
from pathlib import Path
app = Flask(__name__)
@app.route('/')
def home():
    return render_template('index.html')

DATA = Path(__file__).resolve().parent / 'data' / 'driving_dataset.csv'
FIELDS = ['journey_id', 'speed_kmh', 'curvature_rad', 'remaining_m', 'signal_distance_m', 'obstacle_distance_m', 'obstacle_type', 'front', 'front_right', 'right', 'rear_right', 'rear', 'rear_left', 'left', 'front_left', 'decision']
LOCK = threading.Lock()
@app.post('/api/driving-data')
def collect():
    row = request.get_json(silent=True)
    if not isinstance(row, dict) or set(row) != set(FIELDS):
        return jsonify(error='Invalid fields'), 400
    if row['decision'] not in ['ACCELERATE', 'BRAKE', 'TURN', 'FOLLOW ROUTE']:
        return jsonify(error='Invalid decision'), 400
    if row['obstacle_type'] not in ['none', 'vehicle', 'pedestrian', 'animal'] or not isinstance(row['journey_id'], str) or not row['journey_id'].isalnum():
        return jsonify(error='Invalid category'), 400
    for key in set(FIELDS)-{'journey_id','obstacle_type','decision'}:
        if not isinstance(row[key], (int,float)) or not math.isfinite(row[key]) or row[key]<0:
            return jsonify(error='Invalid number'), 400
    with LOCK:
        DATA.parent.mkdir(exist_ok=True)
        header = not DATA.exists() or DATA.stat().st_size == 0
        with DATA.open('a', newline='', encoding='utf-8') as f:
            writer = csv.DictWriter(f, fieldnames=FIELDS)
            if header: writer.writeheader()
            writer.writerow(row)
    return jsonify(saved=True)

# AUTOXAI_SHAP_V1
import joblib
import numpy as np
import pandas as pd
import shap
from threading import Lock
_xai_model = joblib.load(Path(__file__).resolve().parent / 'models/random_forest.joblib')
_xai_pre = _xai_model.named_steps['features']
_xai_forest = _xai_model.named_steps['forest']
_xai_explainer = shap.TreeExplainer(_xai_forest)
_xai_lock = Lock()
@app.post('/api/predict')
def predict_driving():
    row = request.get_json(silent=True)
    cols = list(_xai_model.feature_names_in_)
    if not isinstance(row, dict) or not all(k in row for k in cols):
        return jsonify(error='Missing features'), 400
    try:
        frame = pd.DataFrame([{k: row[k] for k in cols}])
        for k in cols:
            if k != 'obstacle_type':
                frame[k] = pd.to_numeric(frame[k], errors='raise')
                if not np.isfinite(frame[k]).all(): raise ValueError('Nonfinite feature')
        with _xai_lock:
            x = _xai_pre.transform(frame)
            if hasattr(x, 'toarray'): x = x.toarray()
            probs = _xai_forest.predict_proba(x)[0]
            idx = int(np.argmax(probs))
            values = _xai_explainer.shap_values(x)
        v = values[idx][0] if isinstance(values, list) else np.asarray(values)[0,:,idx]
        names = _xai_pre.get_feature_names_out()
        ranked = sorted(zip(names,v), key=lambda p: abs(p[1]), reverse=True)[:5]
        return jsonify(prediction=str(_xai_forest.classes_[idx]), confidence=float(probs[idx]), contributions=[dict(feature=str(n).split('__',1)[-1],value=float(s)) for n,s in ranked])
    except Exception as e:
        return jsonify(error=str(e)), 400

@app.get('/api/evaluation')
def evaluation():
    import json
    path = Path(__file__).resolve().parent / 'models' / 'evaluation.json'
    if not path.exists(): return jsonify(error='Saved evaluation unavailable'), 404
    return jsonify(json.loads(path.read_text(encoding='utf-8')))

if __name__ == '__main__':
    app.run(port=5002)
