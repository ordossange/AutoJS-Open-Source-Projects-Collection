from pydantic import BaseModel, Field
from typing import Optional, List, Dict, Any

class VehicleCreate(BaseModel):
    make: str
    model: str
    year: int
    engine: Optional[str] = None
    vin: Optional[str] = None
    mileage: Optional[int] = None

class VehicleOut(VehicleCreate):
    id: str
    user_id: str

class DiagnosticScanIn(BaseModel):
    vehicle_id: str
    dtc_codes: List[str] = Field(default_factory=list)
    pid_snapshot: Dict[str, Any] = Field(default_factory=dict)
    mileage: Optional[int] = None

class DecodedFault(BaseModel):
    code: str
    title: str
    severity: str
    explanation: str
    recommended_action: str

class DiagnosticScanOut(BaseModel):
    session_id: str
    vehicle_id: str
    faults: List[DecodedFault]
    mileage: Optional[int] = None
    created_at: str

class VinDecodeIn(BaseModel):
    vin: str

class VinDecodeOut(BaseModel):
    vin: str
    make: str
    model: str
    year: str
    engine: str
    transmission: str

class SparePartsRecommendIn(BaseModel):
    fault_code: str
    vehicle_make: str
    vehicle_model: str
    vehicle_year: str

class SparePartOut(BaseModel):
    name: str
    price_range: str
    query: str

class SparePartsRecommendOut(BaseModel):
    parts: List[SparePartOut]


# ---------------------------
# Phase 1 mock OBD models
# ---------------------------

class LiveReading(BaseModel):
    coolant_temp_c: int
    fuel_level_percent: int
    intake_temp_c: int
    engine_load_percent: int
    throttle_position_percent: int
    o2_sensor_voltage: float
    rpm: int
    speed_kph: int

class MockVehicle(BaseModel):
    make: str
    model: str
    year: int
    engine: str
    vin: str
    mileage: int

class MockFaultSummary(BaseModel):
    code: str
    title: str
    severity: str
    short_description: str
    estimated_cost_aed: str

class MockScanOut(BaseModel):
    session_id: str
    vehicle: MockVehicle
    live_readings: LiveReading
    faults: List[MockFaultSummary]
    created_at: str

class FaultExplainRequest(BaseModel):
    code: str
    make: Optional[str] = None
    model: Optional[str] = None
    year: Optional[int] = None
    engine: Optional[str] = None

class FaultExplainResponse(BaseModel):
    code: str
    title: str
    severity: str
    short_description: str
    simple_explanation: str
    possible_causes: List[str]
    recommended_fixes: List[str]
    safe_to_drive: str
    spare_parts: List[str]
    recommended_action: str
    estimated_cost_aed: str