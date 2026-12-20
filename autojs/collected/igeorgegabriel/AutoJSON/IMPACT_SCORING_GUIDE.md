# AutoJSON Impact Scoring Guide

## Overview

AutoJSON now includes **impact scoring and prioritization** to help LLMs (and developers) focus on the highest-impact errors first. Each error in `.autojson_debug_context.json` now has two additional fields:

- **`impact_score`**: Integer from 0-100 indicating the severity and importance of the error
- **`category`**: String label describing the error type (crash, api_failure, minor_ui, low_priority)

Errors are automatically sorted by `impact_score` in **descending order** (highest impact first).

---

## How Impact Scores are Calculated

### Base Score

**Backend errors:**
- Status code >= 500 OR severity is "error" or "critical": **Base 70**
- Other errors: **Base 40**

**Frontend errors:**
- Message contains "TypeError", "ReferenceError", or "uncaught": **Base 60**
- Other errors: **Base 40**

### Frequency Factor

Adds points based on how often the error occurs:
- **Formula**: `min(count × 5, 20)`
- **Maximum bonus**: +20 points
- **Example**: An error that occurs 4 times gets +20 points (capped)

### Critical Path Bonus

Adds **+10 points** if the error occurs in critical user flows:

**Backend critical endpoints:**
- `/login`, `/auth`, `/checkout`, `/payment`, `/signup`, `/register`

**Frontend critical paths:**
- Source files containing: `auth`, `payment`, `checkout`, `login`, `signup`, `register`

### Final Score

The final score is clamped to the range **[0, 100]**.

---

## Category Mapping

Based on the final impact score:

| Score Range | Category | Meaning |
|-------------|----------|---------|
| 80-100 | `crash` | Critical errors that likely break core functionality |
| 60-79 | `api_failure` | Important errors affecting API or major features |
| 40-59 | `minor_ui` | UI glitches or minor issues |
| 0-39 | `low_priority` | Low-impact warnings or edge cases |

---

## Example Scenarios

### Scenario 1: Critical Login Error

```json
{
  "id": "be_abc123",
  "message": "ValueError: Invalid credentials",
  "endpoint": "/api/login",
  "status_code": 500,
  "count": 5,
  "impact_score": 95,
  "category": "crash"
}
```

**Score breakdown:**
- Base: 70 (5xx error)
- Frequency: +20 (5 occurrences, capped at 20)
- Critical path: +10 (`/login` endpoint)
- **Total: 100** (clamped to 100)

**Why it's a crash:** High frequency 5xx on the login endpoint = users can't log in.

---

### Scenario 2: Frontend TypeError with Medium Frequency

```json
{
  "id": "fe_xyz789",
  "message": "TypeError: Cannot read property 'name' of undefined",
  "source": "/src/components/UserProfile.tsx",
  "count": 3,
  "impact_score": 75,
  "category": "api_failure"
}
```

**Score breakdown:**
- Base: 60 (TypeError)
- Frequency: +15 (3 × 5)
- Critical path: 0 (not in auth/payment)
- **Total: 75**

**Why it's api_failure:** Moderate frequency TypeError affecting user profiles.

---

### Scenario 3: Low-Impact Warning

```json
{
  "id": "fe_def456",
  "message": "Warning: Component did not receive expected prop",
  "source": "/src/components/Footer.tsx",
  "count": 1,
  "impact_score": 45,
  "category": "minor_ui"
}
```

**Score breakdown:**
- Base: 40 (generic error)
- Frequency: +5 (1 occurrence)
- Critical path: 0
- **Total: 45**

**Why it's minor_ui:** Low frequency, non-critical path, likely a cosmetic issue.

---

### Scenario 4: High-Frequency Checkout Error

```json
{
  "id": "be_checkout_001",
  "message": "PaymentError: Card declined",
  "endpoint": "/api/checkout",
  "status_code": 500,
  "count": 12,
  "impact_score": 100,
  "category": "crash"
}
```

**Score breakdown:**
- Base: 70 (5xx)
- Frequency: +20 (12 × 5 = 60, capped at 20)
- Critical path: +10 (`/checkout`)
- **Total: 100**

**Why it's a crash:** High-frequency payment failure = revenue impact.

---

## How to Use Impact Scores

### 1. Quick Prioritization

When reading `.autojson_debug_context.json`, errors are already sorted by impact score. Focus on the **top 3-5 errors** first.

```bash
# View top errors
cat .autojson_debug_context.json | jq '.frontend_errors[:3]'
cat .autojson_debug_context.json | jq '.backend_errors[:3]'
```

### 2. Ask Your LLM for Prioritized Fixes

```
Read .autojson_debug_context.json and focus on errors with category "crash"
or impact_score >= 80. Propose fixes for the top 3 highest-impact errors.
```

### 3. Track Impact Over Time

- After fixing high-impact errors, monitor if their `count` decreases
- Impact scores will automatically update as errors recur
- Use `impact_score` trends to measure debugging progress

### 4. Filter by Category

```
Read .autojson_debug_context.json. Show me all "crash" category errors
and explain which one is the most urgent based on the endpoint/source.
```

---

## Scoring Logic Customization

If you need to adjust the scoring logic, edit the `compute_impact_score()` function in:

**File:** [`autojson_core/utils.py`](autojson_core/utils.py)

### Common Adjustments

**Increase base scores:**
```python
# Make all 5xx errors start at 80 instead of 70
if status_code >= 500:
    score = 80  # Was 70
```

**Add more critical keywords:**
```python
critical_keywords = [
    "login", "auth", "checkout", "payment",
    "signup", "register",
    "dashboard", "profile"  # Add more
]
```

**Change frequency multiplier:**
```python
# More aggressive frequency penalty
frequency_bonus = min(count * 10, 30)  # Was count * 5, max 20
```

**Adjust category thresholds:**
```python
# Make "crash" threshold higher
if score >= 90:  # Was 80
    category = "crash"
```

---

## Backwards Compatibility

**Legacy JSON files** (created before impact scoring was added) will:
- Load successfully
- Have `impact_score` set to `0` and `category` set to `"unknown"`
- Automatically receive proper scores on the next update (when count increments or new errors arrive)

**No manual migration needed** - scores are computed on-the-fly when errors are added or updated.

---

## Impact Score API

### View Scores via API

```bash
# Get all errors with scores
curl http://localhost:9000/context | jq '.frontend_errors[] | {message, impact_score, category}'
```

### Test Scoring Logic

Run the impact scoring tests:

```bash
pytest tests/test_impact_scoring.py -v
```

Tests cover:
- Base score calculation
- Frequency factor
- Critical path bonuses
- Category mapping
- Edge cases

---

## Best Practices

### ✅ Do:
- **Fix crashes first** (category: "crash", score >= 80)
- **Monitor high-frequency errors** (count > 5)
- **Prioritize critical paths** (login, checkout, payment)
- **Use scores to guide LLM debugging** ("Focus on impact_score > 70")

### ❌ Don't:
- Don't ignore low-frequency crashes (even count=1 can be critical if it's on `/login`)
- Don't over-optimize scoring logic (defaults work well for most cases)
- Don't rely solely on scores (context matters - read the error messages)

---

## Interpreting Your Debug Context

When you open `.autojson_debug_context.json`, you'll see:

```json
{
  "meta": {
    "environment": "local",
    "last_updated": "2024-01-15T10:30:00Z"
  },
  "frontend_errors": [
    {
      "id": "fe_abc123",
      "message": "TypeError: ...",
      "impact_score": 85,
      "category": "crash",
      "count": 4,
      ...
    },
    {
      "impact_score": 70,
      "category": "api_failure",
      ...
    }
  ],
  "backend_errors": [...]
}
```

**Key points:**
- Errors are **sorted by impact_score** (highest first)
- **`category`** gives you a quick label
- **`count`** shows frequency (higher count → higher score)
- **`first_seen` / `last_seen`** show error persistence

---

## Questions?

See the main [HOW_TO_OPERATE.md](HOW_TO_OPERATE.md) for general usage, or check the [test file](tests/test_impact_scoring.py) for scoring examples.
