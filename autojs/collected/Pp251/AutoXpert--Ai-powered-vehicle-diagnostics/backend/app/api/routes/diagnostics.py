from datetime import datetime
from typing import Optional

from fastapi import APIRouter, Depends, HTTPException
from google.cloud.firestore_v1 import SERVER_TIMESTAMP
from pydantic import BaseModel

from app.core.security import get_current_user
from app.db.firestore import get_db
from app.models.schemas import (
    DiagnosticScanIn,
    DiagnosticScanOut,
    DecodedFault,
    VinDecodeIn,
    VinDecodeOut,
    SparePartsRecommendIn,
    SparePartsRecommendOut,
)
from app.services.ai_explainer import explain_fault_with_ai
from app.services.dtc_decoder import decode_dtcs
from app.services.spare_parts_recommender import recommend_spare_parts
from app.services.vin_decoder import decode_vin_with_ai


router = APIRouter(prefix="/diagnostics", tags=["Diagnostics"])


class FaultDetailsRequest(BaseModel):
    code: str
    make: Optional[str] = None
    model: Optional[str] = None
    year: Optional[int] = None
    engine: Optional[str] = None


FAULT_DB = {
    "P0420": {
        "code": "P0420",
        "title": "Catalyst System Efficiency Below Threshold",
        "description": "P0420 usually means catalytic converter efficiency is below the expected threshold or oxygen sensor readings are abnormal.",
        "severity": "Medium",
        "causes": [
            "Weak or failing catalytic converter",
            "Faulty upstream or downstream oxygen sensor",
            "Exhaust leak",
            "Engine running rich or lean",
        ],
        "recommended_actions": [
            "Inspect oxygen sensor readings",
            "Check exhaust system for leaks",
            "Verify fuel trims and engine condition",
            "Get a diagnostic inspection before replacing parts",
        ],
        "safe_to_drive": "Usually yes, for short distances",
        "estimated_cost": "AED 450 - AED 2500",
        "spare_parts": [
            "Oxygen sensor",
            "Catalytic converter gasket",
            "Exhaust repair parts",
        ],
    },
    "P0043": {
        "code": "P0043",
        "title": "Heated Oxygen Sensor Heater Control Circuit Low (Bank 1 Sensor 3)",
        "description": "P0043 points to a low signal or control issue in the heated oxygen sensor heater circuit.",
        "severity": "Medium",
        "causes": [
            "Faulty oxygen sensor heater",
            "Damaged wiring or connector",
            "Short to ground in the heater circuit",
            "Exhaust-side sensor failure",
        ],
        "recommended_actions": [
            "Inspect oxygen sensor wiring and plug",
            "Check sensor heater resistance",
            "Replace the affected oxygen sensor if faulty",
            "Inspect for wiring damage near the exhaust",
        ],
        "safe_to_drive": "Usually yes, short term",
        "estimated_cost": "AED 250 - AED 600",
        "spare_parts": [
            "Oxygen sensor",
            "Sensor connector repair kit",
            "Wiring sleeve / heat protection",
        ],
    },
    "P0171": {
        "code": "P0171",
        "title": "System Too Lean (Bank 1)",
        "description": "P0171 means the engine is running too lean on Bank 1, usually because too much air is entering or not enough fuel is being delivered.",
        "severity": "Medium",
        "causes": [
            "Vacuum leak",
            "Dirty or failing mass air flow sensor",
            "Weak fuel delivery",
            "Unmetered air entering intake",
        ],
        "recommended_actions": [
            "Inspect intake and vacuum lines for leaks",
            "Check mass air flow sensor readings",
            "Check fuel pressure and fuel trims",
            "Inspect intake gasket leaks",
        ],
        "safe_to_drive": "Usually yes, but not ideal long term",
        "estimated_cost": "AED 150 - AED 900",
        "spare_parts": [
            "Mass air flow sensor",
            "Vacuum hose",
            "Intake gasket",
        ],
    },
}


@router.post("/scan", response_model=DiagnosticScanOut)
def scan_vehicle(payload: DiagnosticScanIn, user=Depends(get_current_user)):
    db = get_db()
    uid = user["uid"]

    vdoc = db.collection("vehicles").document(payload.vehicle_id).get()
    if not vdoc.exists:
        raise HTTPException(status_code=404, detail="Vehicle not found")
    if vdoc.to_dict().get("user_id") != uid:
        raise HTTPException(status_code=403, detail="Not allowed")

    decoded = decode_dtcs(payload.dtc_codes)
    faults = [DecodedFault(**f) for f in decoded]

    sref = db.collection("diagnostic_sessions").document()
    sref.set(
        {
            "user_id": uid,
            "vehicle_id": payload.vehicle_id,
            "dtc_codes": payload.dtc_codes,
            "pid_snapshot": payload.pid_snapshot,
            "mileage": payload.mileage,
            "faults": decoded,
            "created_at": SERVER_TIMESTAMP,
        }
    )

    return DiagnosticScanOut(
        session_id=sref.id,
        vehicle_id=payload.vehicle_id,
        faults=faults,
        mileage=payload.mileage,
        created_at=datetime.utcnow().isoformat() + "Z",
    )


@router.post("/decode-vin", response_model=VinDecodeOut)
def decode_vin(payload: VinDecodeIn, user=Depends(get_current_user)):
    decoded = decode_vin_with_ai(payload.vin)
    return VinDecodeOut(**decoded)


@router.post("/recommend-spare-parts", response_model=SparePartsRecommendOut)
def recommend_spare_parts_endpoint(
    payload: SparePartsRecommendIn, user=Depends(get_current_user)
):
    parts = recommend_spare_parts(
        payload.fault_code,
        payload.vehicle_make,
        payload.vehicle_model,
        payload.vehicle_year,
    )
    return SparePartsRecommendOut(
        parts=[
            {
                "name": p["name"],
                "price_range": p["price_range"],
                "query": p["query"],
            }
            for p in parts
        ]
    )


@router.post("/fault-details")
def fault_details(payload: FaultDetailsRequest):
    code = payload.code.upper().strip()

    if code in FAULT_DB:
        return FAULT_DB[code]

    try:
        ai_data = explain_fault_with_ai(
            code=code,
            make=payload.make,
            model=payload.model,
            year=payload.year,
            engine=payload.engine,
        )
        return ai_data
    except Exception as exc:
        print(f"Fault details fallback error: {exc}")
        return {
            "code": code,
            "title": "Unknown fault",
            "description": "AI could not generate explanation.",
            "severity": "Unknown",
            "causes": [],
            "recommended_actions": [],
            "safe_to_drive": "Unknown",
            "estimated_cost": "N/A",
            "spare_parts": [],
        }