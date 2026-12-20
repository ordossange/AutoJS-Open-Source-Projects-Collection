from fastapi import Depends, HTTPException
from fastapi.security import HTTPAuthorizationCredentials, HTTPBearer
from firebase_admin import auth

bearer_scheme = HTTPBearer(auto_error=False)

def get_current_user(credentials: HTTPAuthorizationCredentials = Depends(bearer_scheme)) -> dict:
    if credentials is None:
        raise HTTPException(status_code=401, detail="Missing Authorization header (Bearer token required).")

    token = credentials.credentials
    try:
        decoded = auth.verify_id_token(token)
        # decoded contains uid, email (if available), etc.
        return decoded
    except Exception:
        raise HTTPException(status_code=401, detail="Invalid or expired token.")
