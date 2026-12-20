import os

from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from dotenv import load_dotenv

from app.api.routes.vehicles import router as vehicles_router
from app.api.routes.diagnostics import router as diagnostics_router
from app.api.routes.phase1 import router as phase1_router
from app.api.routes.assistant import router as assistant_router

load_dotenv()

app = FastAPI(title="AutoXpert Backend", version="1.0")

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

@app.get("/health")
def health():
    return {
        "status": "ok",
        "gemini_key_loaded": bool(os.getenv("GEMINI_API_KEY")),
    }

app.include_router(vehicles_router)
app.include_router(diagnostics_router)
app.include_router(phase1_router)
app.include_router(assistant_router)