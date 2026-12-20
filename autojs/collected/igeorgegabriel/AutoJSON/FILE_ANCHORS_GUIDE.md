# File Anchors Guide

## Overview

AutoJSON now includes **stable file anchors** in every error entry to help LLMs (and developers) jump directly to the relevant source code.

Each error in `.autojson_debug_context.json` now includes:
- **`primary_file`**: Repo-relative path to the source file (e.g., `src/components/Button.tsx`)
- **`approx_line`**: Approximate line number where the error occurs (e.g., `42`)

---

## How It Works

### Frontend Errors

For frontend errors, anchors are extracted from the error input:
- **`primary_file`**: Normalized from the `source` field
- **`approx_line`**: Copied from the `line` field

**Example:**
```json
{
  "id": "fe_abc123",
  "message": "TypeError: Cannot read property 'user' of undefined",
  "source": "/src/components/Dashboard.tsx",
  "line": 42,
  "primary_file": "src/components/Dashboard.tsx",
  "approx_line": 42,
  ...
}
```

### Backend Errors

For backend errors, anchors are extracted from the **stack trace**:
- **`primary_file`**: Extracted from the deepest project-code frame in the traceback
- **`approx_line`**: Line number from that frame

**Example:**
```json
{
  "id": "be_xyz789",
  "message": "ValueError: Invalid user ID",
  "endpoint": "/api/users",
  "stack": "Traceback (most recent call last):\n  File \"/app/routes/users.py\", line 88...",
  "primary_file": "app/routes/users.py",
  "approx_line": 88,
  ...
}
```

---

## Path Normalization

All file paths are **normalized to repo-relative format**:

| Input | Normalized |
|-------|-----------|
| `/src/app.tsx` | `src/app.tsx` |
| `C:\app\main.py` | `app/main.py` |
| `/usr/local/app/routes/users.py` | `app/routes/users.py` |
| `src\components\Button.tsx` | `src/components/Button.tsx` |

**Rules:**
- Remove leading `/` and `\`
- Remove Windows drive letters (`C:`, `D:`, etc.)
- Convert backslashes to forward slashes
- Keep the path relative to the repo root

---

## Traceback Parsing for Backend Errors

AutoJSON searches the traceback for **project code** using these indicators (in priority order):

| Pattern | Example Match |
|---------|---------------|
| `/app/` | `/app/routes/users.py` |
| `/src/` | `/src/api/endpoints.py` |
| `/routes/` | `/routes/items.py` |
| `/services/` | `/services/processor.py` |
| `/api/` | `/api/handlers.py` |
| `app.`, `src.` | `app.main`, `src.utils` |

**The deepest matching frame wins** (prefers your code over library code).

### Example Traceback

```python
Traceback (most recent call last):
  File "/usr/lib/python3.9/threading.py", line 973, in _bootstrap_inner
    self.run()
  File "/app/main.py", line 42, in run
    process_request()
  File "/app/services/processor.py", line 120, in process_request  # ← This one!
    validate_data(data)
ValueError: Invalid data
```

**Result:**
- `primary_file`: `app/services/processor.py`
- `approx_line`: `120`

---

## Using File Anchors with LLMs

### Direct Navigation

Ask your LLM to jump to the error location:

```
Read .autojson_debug_context.json. For the error with ID "fe_abc123",
navigate to {primary_file}:{approx_line} and show me the problematic code.
```

**Response:**
```
The error is in src/components/Dashboard.tsx at line 42.
Here's the code around that line:

40: const Dashboard = () => {
41:   const { user } = useAuth();
42:   return <div>{user.name}</div>;  // ← Error: user may be undefined
43: };
```

### Automated Fixes

```
Read .autojson_debug_context.json. Fix the top 3 errors.
For each error:
1. Navigate to {primary_file}:{approx_line}
2. Show the problematic code
3. Propose a minimal fix
4. Apply the fix using the Edit tool
```

### Code Review

```
Read .autojson_debug_context.json. Review the code at each error location
and identify common patterns or root causes.
```

---

## Example: Full Error with File Anchors

```json
{
  "id": "be_6c92686e2033",
  "message": "ValueError: Invalid user ID",
  "endpoint": "/api/users",
  "method": "GET",
  "status_code": 500,
  "severity": "error",
  "impact_score": 85,
  "category": "crash",
  "primary_file": "app/routes/users.py",
  "approx_line": 88,
  "stack": "Traceback (most recent call last):\n  File \"/app/routes/users.py\", line 88...",
  "count": 3,
  "first_seen": "2025-01-15T10:00:00Z",
  "last_seen": "2025-01-15T11:30:00Z"
}
```

**LLM usage:**
```
This is a critical error (score 85) in app/routes/users.py at line 88.
Let me read that file and propose a fix...
```

---

## Backwards Compatibility

**Old JSON files** (without `primary_file` / `approx_line`):
- Load successfully with both fields as `null`
- Automatically populated on next error update

**No migration needed** - fields are populated incrementally as errors are added.

---

## Edge Cases

### No Source Available

Some errors may not have anchor information:

```json
{
  "id": "fe_no_source",
  "message": "Script error.",
  "source": null,
  "primary_file": null,
  "approx_line": null,
  ...
}
```

**LLM handling:**
```
This error has no source location. It may be from:
- Cross-origin scripts
- Minified/bundled code
- Browser extensions

Focus on errors with valid primary_file for better results.
```

### Library Code Only

If the traceback contains only library code (no project indicators), anchors will be `null`:

```python
Traceback (most recent call last):
  File "/usr/lib/python3.9/socket.py", line 123, in connect
    self._connect()
ConnectionError: Connection refused
```

**Result:**
- `primary_file`: `null`
- `approx_line`: `null`

---

## Best Practices

### ✅ Do:

1. **Use anchors for navigation**:
   ```
   Navigate to {primary_file}:{approx_line} and inspect the code
   ```

2. **Filter errors with valid anchors**:
   ```
   Show me errors where primary_file is not null
   ```

3. **Prioritize by both impact and anchor availability**:
   ```
   Fix errors with impact_score >= 80 AND primary_file != null
   ```

### ❌ Don't:

1. **Don't assume line numbers are exact** - they're approximate (stack traces may shift)
2. **Don't ignore errors without anchors** - they may still be important
3. **Don't rely on anchors alone** - use `message`, `stack`, and context too

---

## Testing File Anchors

Run the file anchor tests:

```bash
cd C:\Users\george.gabrielujai\Documents\AutoJSON
pytest tests/test_file_anchors.py -v
```

**Tests cover:**
- ✅ Path normalization (leading slashes, backslashes, drive letters)
- ✅ Traceback parsing (simple, multi-frame, Windows paths)
- ✅ Frontend anchor extraction
- ✅ Backend anchor extraction
- ✅ Edge cases (missing source, library-only tracebacks)

---

## API Changes

### New Fields in ErrorRecord

```python
class ErrorRecord(BaseModel):
    # ... existing fields ...

    # File anchor fields (backwards compatible)
    primary_file: Optional[str] = Field(default=None, description="Repo-relative path to primary source file")
    approx_line: Optional[int] = Field(default=None, description="Approximate line number in primary file")
```

### New Utility Functions

```python
# Normalize file path to repo-relative format
normalize_file_path(file_path: str) -> str

# Extract file and line from Python traceback
extract_primary_file_and_line_from_traceback(stack: str) -> tuple[Optional[str], Optional[int]]
```

---

## Integration with Impact Scoring

File anchors work seamlessly with impact scoring:

```json
{
  "id": "be_critical",
  "message": "Authentication failed",
  "endpoint": "/api/login",
  "impact_score": 95,
  "category": "crash",
  "primary_file": "app/routes/auth.py",
  "approx_line": 142,
  ...
}
```

**LLM prompt:**
```
Fix all "crash" errors in order of impact_score.
For each error, navigate to {primary_file}:{approx_line} before proposing a fix.
```

---

## Troubleshooting

### Anchor is null but error has a stack trace

**Cause:** Stack trace doesn't contain project code patterns.

**Solution:** Add custom patterns to `extract_primary_file_and_line_from_traceback()` in [`utils.py`](autojson_core/utils.py):

```python
project_indicators = [
    "/app/", "\\app\\",
    "/src/", "\\src\\",
    "/myproject/",  # Add your pattern here
    ...
]
```

### Path includes unexpected directories

**Cause:** Normalization removes only leading slashes and drive letters.

**Solution:** Manually trim paths in post-processing or update `normalize_file_path()` to handle your specific case.

---

## Summary

File anchors provide **stable navigation points** for LLMs to:
- Jump directly to error locations
- Understand error context
- Propose targeted fixes
- Review code systematically

**All 76 tests pass** including 23 new file anchor tests. ✅

For more details, see:
- [Main Documentation](HOW_TO_OPERATE.md)
- [Impact Scoring Guide](IMPACT_SCORING_GUIDE.md)
- [Test File](tests/test_file_anchors.py)
