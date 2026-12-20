#!/bin/bash
cd /Users/rahul/Developer/AutoX
lsof -ti:5001 | xargs kill -9 2>/dev/null || true
sleep 1
export AUTOX_MODEL="${AUTOX_MODEL:-deepseek-coder}"
python3 backend/api_gateway.py > /tmp/autox_gateway.log 2>&1 &
sleep 4
open /Users/rahul/Developer/AutoX/frontend/dashboard.html
echo "AutoX v0.4 started at http://localhost:5001 (model: $AUTOX_MODEL)"
tail -f /tmp/autox_gateway.log
