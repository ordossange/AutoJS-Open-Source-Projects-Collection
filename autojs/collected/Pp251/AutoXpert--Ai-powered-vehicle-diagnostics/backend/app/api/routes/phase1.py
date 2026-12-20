from fastapi import APIRouter
from datetime import datetime
from app.models.schemas import (
    MockScanOut,
    MockVehicle,
    LiveReading,
    MockFaultSummary,
    FaultExplainRequest,
    FaultExplainResponse,
)
from app.services.dtc_decoder import get_fault_details

router = APIRouter(prefix="/phase1", tags=["Phase 1 Demo"])

@router.get("/mock-scan", response_model=MockScanOut)
def mock_scan():
    return MockScanOut(
        session_id="mock-session-001",
        vehicle=MockVehicle(
            make="BMW",
            model="M5 CS",
            year=2024,
            engine="4.4L Twin-Turbo V8",
            vin="WBS8M9C0XP******",
            mileage=28500,
        ),
        live_readings=LiveReading(
            coolant_temp_c=89,
            fuel_level_percent=68,
            intake_temp_c=35,
            engine_load_percent=42,
            throttle_position_percent=28,
            o2_sensor_voltage=0.45,
            rpm=1450,
            speed_kph=0,
        ),
                faults=[
            MockFaultSummary(
                code="P0420",
                title="Catalyst System Efficiency Below Threshold",
                severity="High",
                short_description="Catalytic converter performance is below expected efficiency.",
                estimated_cost_aed="AED 1800 - AED 4500",
            ),
            MockFaultSummary(
                code="P0171",
                title="System Too Lean (Bank 1)",
                severity="Medium",
                short_description="The engine is getting too much air or not enough fuel.",
                estimated_cost_aed="AED 350 - AED 1200",
            ),
            MockFaultSummary(
                code="P0128",
                title="Coolant Thermostat Temperature Below Regulating Temperature",
                severity="Low",
                short_description="The engine is not warming up as quickly as expected.",
                estimated_cost_aed="AED 250 - AED 900",
            ),
        ],
        created_at=datetime.utcnow().isoformat() + "Z",
    )

@router.post("/fault-explain", response_model=FaultExplainResponse)
def fault_explain(payload: FaultExplainRequest):
    details = get_fault_details(payload.code)
    return FaultExplainResponse(**details)