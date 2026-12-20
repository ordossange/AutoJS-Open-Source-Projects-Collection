from fastapi import APIRouter, Depends, HTTPException
from app.core.security import get_current_user
from app.db.firestore import get_db
from app.models.schemas import VehicleCreate, VehicleOut
from google.cloud.firestore_v1 import SERVER_TIMESTAMP

router = APIRouter(prefix="/vehicles", tags=["vehicles"])

@router.post("", response_model=VehicleOut)
def create_vehicle(payload: VehicleCreate, user=Depends(get_current_user)):
    db = get_db()
    uid = user["uid"]

    doc_ref = db.collection("vehicles").document()
    doc_ref.set({
        "user_id": uid,
        "make": payload.make,
        "model": payload.model,
        "year": payload.year,
        "engine": payload.engine,
        "vin": payload.vin,
        "mileage": payload.mileage,
        "created_at": SERVER_TIMESTAMP
    })

    return VehicleOut(id=doc_ref.id, user_id=uid, **payload.model_dump())

@router.get("", response_model=list[VehicleOut])
def list_vehicles(user=Depends(get_current_user)):
    db = get_db()
    uid = user["uid"]

    qs = db.collection("vehicles").where("user_id", "==", uid).stream()
    vehicles = []
    for doc in qs:
        data = doc.to_dict()
        vehicles.append(VehicleOut(
            id=doc.id,
            user_id=data.get("user_id"),
            make=data.get("make"),
            model=data.get("model"),
            year=data.get("year"),
            engine=data.get("engine"),
            vin=data.get("vin"),
            mileage=data.get("mileage"),
        ))
    return vehicles

@router.get("/{vehicle_id}", response_model=VehicleOut)
def get_vehicle(vehicle_id: str, user=Depends(get_current_user)):
    db = get_db()
    uid = user["uid"]

    doc = db.collection("vehicles").document(vehicle_id).get()
    if not doc.exists:
        raise HTTPException(status_code=404, detail="Vehicle not found")

    data = doc.to_dict()
    if data.get("user_id") != uid:
        raise HTTPException(status_code=403, detail="Not allowed")

    return VehicleOut(
        id=vehicle_id,
        user_id=uid,
        make=data.get("make"),
        model=data.get("model"),
        year=data.get("year"),
        engine=data.get("engine"),
        vin=data.get("vin"),
        mileage=data.get("mileage"),
    )
