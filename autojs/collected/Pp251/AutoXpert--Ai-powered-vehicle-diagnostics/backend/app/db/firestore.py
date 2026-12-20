import firebase_admin
from firebase_admin import credentials, firestore
from app.core.config import FIREBASE_SERVICE_ACCOUNT_PATH

_app = None
_db = None

def get_db():
    global _app, _db
    if _db is not None:
        return _db

    if not firebase_admin._apps:
        cred = credentials.Certificate(FIREBASE_SERVICE_ACCOUNT_PATH)
        _app = firebase_admin.initialize_app(cred)

    _db = firestore.client()
    return _db
