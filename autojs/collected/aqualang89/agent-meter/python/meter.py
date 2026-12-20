import json
import os
import time
import traceback

FILE = os.environ.get("AGENT_METER_FILE", "usage.jsonl")
FRAMES = 5


def _call_chain():
    """Where the call came from, as a chain of file:line.

    A project that uses one model for a dozen features gets a dozen identical rows
    without this. We keep a chain rather than one frame because the call usually goes
    through the project's own wrapper: the nearest frame is then identical for every
    feature, and the frame that names the feature sits two or three levels up.
    """
    try:
        return _frames()
    except Exception:  # metering must never break the call it is measuring
        return []


def _frames():
    here = os.path.abspath(__file__)
    cwd = os.getcwd()
    out = []
    for f in reversed(traceback.extract_stack()[:-1]):
        if os.path.abspath(f.filename) == here:
            continue
        try:
            name = os.path.relpath(f.filename, cwd)
        except ValueError:  # different drive on Windows
            name = f.filename
        out.append(f"{name.replace(os.sep, '/')}:{f.lineno}")
        if len(out) >= FRAMES:
            break
    return out

# $ per 1M tokens (input, output) for providers that do not return a cost field.
# Fireworks is one of them; OpenRouter returns usage.cost and needs no entry.
PRICES = {}


def set_prices(table):
    PRICES.update(table)


def meter(response, ms, model=None, provider=None, wasted=None, site=None, tool=None):
    """Pass the response object from an OpenAI-compatible SDK call.

    Only metadata is stored: token counts, cache hits, latency, cost.
    Message content never touches the file.
    """
    usage = getattr(response, "usage", None)
    if usage is None:
        return None
    g = lambda o, k: getattr(o, k, 0) or 0
    pd = getattr(usage, "prompt_tokens_details", None)
    cd = getattr(usage, "completion_tokens_details", None)
    m = model or getattr(response, "model", None) or "unknown"
    inp, out = g(usage, "prompt_tokens"), g(usage, "completion_tokens")
    pin, pout = PRICES.get(m, (0, 0))

    if wasted is None:
        try:
            text = response.choices[0].message.content
            wasted = not (text or "").strip() or response.choices[0].finish_reason == "length"
        except (AttributeError, IndexError):
            wasted = False

    chain = [site] if site else _call_chain()

    row = {
        "t": time.strftime("%Y-%m-%dT%H:%M:%S"),
        "model": m,
        "provider": provider,
        # site = the caller, chain = the path up to it, tool = which agent tool asked
        # for this call (only the caller knows that)
        "site": chain[0] if chain else None,
        "in": inp,
        "hit": g(pd, "cached_tokens") if pd else 0,
        "write": g(pd, "cache_write_tokens") if pd else 0,
        "out": out,
        "reasoning": g(cd, "reasoning_tokens") if cd else 0,
        "cost": getattr(usage, "cost", None) or round(inp / 1e6 * pin + out / 1e6 * pout, 6),
        # "estimated" means we priced it ourselves because the provider returned no cost.
        # Such an estimate is an UPPER bound: it cannot know the provider's discount for
        # cached tokens, which on a warm prefix is most of the bill.
        "cost_src": "provider" if getattr(usage, "cost", None) is not None else "estimated",
        "ms": ms,
        "wasted": bool(wasted),
    }
    if len(chain) > 1:
        row["chain"] = chain
    if tool:
        row["tool"] = tool

    try:
        d = os.path.dirname(FILE)
        if d:
            os.makedirs(d, exist_ok=True)
        with open(FILE, "a", encoding="utf-8") as f:
            f.write(json.dumps(row) + "\n")
    except OSError:
        pass  # a read-only volume should never break the caller
    return row


def read(file=None):
    try:
        with open(file or FILE, encoding="utf-8") as f:
            return [json.loads(l) for l in f if l.strip()]
    except OSError:
        return []