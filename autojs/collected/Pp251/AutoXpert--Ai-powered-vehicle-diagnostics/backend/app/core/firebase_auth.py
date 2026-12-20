import firebase_admin
from firebase_admin import credentials, auth
from fastapi import Depends, HTTPException
from fastapi.security import HTTPBearer, HTTPAuthorizationCredentials

# 1) Init Firebase Admin once
cred = credentials.Certificate("app/firebase_service_account.json")
firebase_admin.initialize_app(cred)

# 2) Bearer token extractor
bearer_scheme = HTTPBearer(auto_error=False)

def verify_firebase_token(
    creds: HTTPAuthorizationCredentials = Depends(bearer_scheme),
):
    if creds is None or creds.credentials is None:
        raise HTTPException(status_code=401, detail="Missing Authorization token")

    token = creds.credentials

    try:
        decoded = auth.verify_id_token(token)
        # decoded contains uid, email, etc (if available)
        return decoded
    except Exception:
        raise HTTPException(status_code=401, detail="Invalid or expired token")
