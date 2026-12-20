"""
Quick example demonstrating impact scoring in action.
Run this to see how impact scores are computed and sorted.
"""

from autojson_core.models import FrontendErrorInput, BackendErrorInput
from autojson_core.store import ErrorStore
from pathlib import Path
import json

# Create a temporary store
test_store_path = Path("test_impact_demo.json")
if test_store_path.exists():
    test_store_path.unlink()

store = ErrorStore(test_store_path)

print("=" * 70)
print("AutoJSON Impact Scoring Demo")
print("=" * 70)

# Add various errors with different characteristics
print("\n1. Adding backend error on /api/items (non-critical)...")
store.add_backend_error(BackendErrorInput(
    message="Database timeout",
    endpoint="/api/items",
    method="GET",
    status_code=500,
    severity="error"
))

print("2. Adding backend error on /api/login (CRITICAL PATH)...")
store.add_backend_error(BackendErrorInput(
    message="Authentication failed",
    endpoint="/api/login",
    method="POST",
    status_code=500,
    severity="error"
))

print("3. Adding frontend TypeError (high frequency)...")
for i in range(5):
    store.add_frontend_error(FrontendErrorInput(
        message="TypeError: Cannot read property 'user' of undefined",
        source="/src/components/Dashboard.tsx",
        line=42,
        url="http://localhost:3000/dashboard"
    ))

print("4. Adding frontend error on auth page (CRITICAL PATH)...")
store.add_frontend_error(FrontendErrorInput(
    message="ReferenceError: token is not defined",
    source="/src/pages/auth/Login.tsx",
    line=88,
    url="http://localhost:3000/login"
))

print("5. Adding low-priority warning...")
store.add_frontend_error(FrontendErrorInput(
    message="Warning: Deprecated API usage",
    source="/src/utils/helpers.js",
    line=10,
    url="http://localhost:3000/home"
))

print("\n" + "=" * 70)
print("Results (sorted by impact_score, highest first):")
print("=" * 70)

# Load and display the results
with open(test_store_path, 'r') as f:
    context = json.load(f)

print("\n[BACKEND ERRORS]")
for i, error in enumerate(context['backend_errors'], 1):
    print(f"\n  {i}. [{error['category'].upper()}] Score: {error['impact_score']}")
    print(f"     Message: {error['message']}")
    print(f"     Endpoint: {error['endpoint']}")
    print(f"     Count: {error['count']}")
    print(f"     Breakdown: Base=70 + Freq={min(error['count']*5, 20)} + Critical={'10 (login)' if 'login' in error['endpoint'].lower() else '0'}")

print("\n[FRONTEND ERRORS]")
for i, error in enumerate(context['frontend_errors'], 1):
    is_critical_type = any(k in error['message'].lower() for k in ['typeerror', 'referenceerror'])
    is_critical_path = 'auth' in (error['source'] or '').lower()

    print(f"\n  {i}. [{error['category'].upper()}] Score: {error['impact_score']}")
    print(f"     Message: {error['message']}")
    print(f"     Source: {error['source']}:{error['line']}")
    print(f"     Count: {error['count']}")
    base = 60 if is_critical_type else 40
    freq = min(error['count'] * 5, 20)
    crit = 10 if is_critical_path else 0
    print(f"     Breakdown: Base={base} + Freq={freq} + Critical={crit}")

print("\n" + "=" * 70)
print("Priority Recommendations:")
print("=" * 70)

# Combine and sort all errors
all_errors = []
for error in context['backend_errors']:
    error['type'] = 'backend'
    all_errors.append(error)
for error in context['frontend_errors']:
    error['type'] = 'frontend'
    all_errors.append(error)

all_errors.sort(key=lambda e: e['impact_score'], reverse=True)

print("\n>> Fix in this order:")
for i, error in enumerate(all_errors[:3], 1):
    loc = error.get('endpoint') or f"{error.get('source')}:{error.get('line')}"
    print(f"\n  {i}. [{error['category'].upper()}] {error['type'].upper()}")
    print(f"     Impact Score: {error['impact_score']}/100")
    print(f"     Location: {loc}")
    print(f"     Message: {error['message'][:60]}...")

print("\n" + "=" * 70)
print(f">> Full debug context saved to: {test_store_path}")
print("=" * 70)

print("\n>> Try asking an LLM:")
print('   "Read test_impact_demo.json and propose fixes for the top 3 errors."')
print()
