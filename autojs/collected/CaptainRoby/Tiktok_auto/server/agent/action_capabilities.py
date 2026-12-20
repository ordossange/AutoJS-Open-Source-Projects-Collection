from __future__ import annotations

from typing import Any

ACTION_LAYER_L0 = "L0"
ACTION_LAYER_L1 = "L1"
ACTION_LAYER_L2 = "L2"

VERIFICATION_NONE = "none"
VERIFICATION_PACKAGE_STABLE = "package_stable"
VERIFICATION_UI_TRANSITION = "ui_transition"
VERIFICATION_VISUAL_RECONFIRM = "visual_reconfirm"

_ACTION_DEFAULTS: dict[str, dict[str, Any]] = {
    "idle": {
        "action_layer": ACTION_LAYER_L0,
        "action_capability": "noop",
        "action_source": "planner_rule",
        "verification_hint": VERIFICATION_NONE,
        "requires_visual_analysis": False,
    },
    "back": {
        "action_layer": ACTION_LAYER_L0,
        "action_capability": "global_back",
        "action_source": "system_capability",
        "verification_hint": VERIFICATION_UI_TRANSITION,
        "requires_visual_analysis": False,
    },
    "double_back": {
        "action_layer": ACTION_LAYER_L0,
        "action_capability": "global_back",
        "action_source": "system_capability",
        "verification_hint": VERIFICATION_UI_TRANSITION,
        "requires_visual_analysis": False,
    },
    "home": {
        "action_layer": ACTION_LAYER_L0,
        "action_capability": "global_home",
        "action_source": "system_capability",
        "verification_hint": VERIFICATION_PACKAGE_STABLE,
        "requires_visual_analysis": False,
    },
    "recents": {
        "action_layer": ACTION_LAYER_L0,
        "action_capability": "global_recents",
        "action_source": "system_capability",
        "verification_hint": VERIFICATION_UI_TRANSITION,
        "requires_visual_analysis": False,
    },
    "open_notifications": {
        "action_layer": ACTION_LAYER_L0,
        "action_capability": "global_notifications",
        "action_source": "system_capability",
        "verification_hint": VERIFICATION_UI_TRANSITION,
        "requires_visual_analysis": False,
    },
    "open_quick_settings": {
        "action_layer": ACTION_LAYER_L0,
        "action_capability": "global_quick_settings",
        "action_source": "system_capability",
        "verification_hint": VERIFICATION_UI_TRANSITION,
        "requires_visual_analysis": False,
    },
    "scroll_up": {
        "action_layer": ACTION_LAYER_L0,
        "action_capability": "gesture_swipe",
        "action_source": "system_gesture",
        "verification_hint": VERIFICATION_UI_TRANSITION,
        "requires_visual_analysis": False,
    },
    "scroll_down": {
        "action_layer": ACTION_LAYER_L0,
        "action_capability": "gesture_swipe",
        "action_source": "system_gesture",
        "verification_hint": VERIFICATION_UI_TRANSITION,
        "requires_visual_analysis": False,
    },
    "click": {
        "action_layer": ACTION_LAYER_L1,
        "action_capability": "gesture_tap",
        "action_source": "vision_anchor",
        "verification_hint": VERIFICATION_VISUAL_RECONFIRM,
        "requires_visual_analysis": True,
    },
    "long_press": {
        "action_layer": ACTION_LAYER_L1,
        "action_capability": "gesture_long_press",
        "action_source": "vision_anchor",
        "verification_hint": VERIFICATION_VISUAL_RECONFIRM,
        "requires_visual_analysis": True,
    },
    "drag": {
        "action_layer": ACTION_LAYER_L1,
        "action_capability": "gesture_drag",
        "action_source": "vision_anchor",
        "verification_hint": VERIFICATION_VISUAL_RECONFIRM,
        "requires_visual_analysis": True,
    },
}

_POINTER_CAPABILITIES = {
    "gesture_tap",
    "gesture_long_press",
    "gesture_drag",
}


def build_action_metadata(
    action: str,
    *,
    action_layer: str | None = None,
    action_capability: str | None = None,
    action_source: str | None = None,
    verification_hint: str | None = None,
    requires_visual_analysis: bool | None = None,
) -> dict[str, Any]:
    defaults = _ACTION_DEFAULTS.get(
        action,
        {
            "action_layer": ACTION_LAYER_L2,
            "action_capability": "custom",
            "action_source": "llm_policy",
            "verification_hint": VERIFICATION_VISUAL_RECONFIRM,
            "requires_visual_analysis": True,
        },
    )
    return {
        "action_layer": action_layer or defaults["action_layer"],
        "action_capability": action_capability or defaults["action_capability"],
        "action_source": action_source or defaults["action_source"],
        "verification_hint": verification_hint or defaults["verification_hint"],
        "requires_visual_analysis": (
            defaults["requires_visual_analysis"]
            if requires_visual_analysis is None
            else bool(requires_visual_analysis)
        ),
    }


def action_requires_pointer(
    action: str | None,
    capability: str | None = None,
) -> bool:
    if capability in _POINTER_CAPABILITIES:
        return True
    return action in {"click", "long_press", "drag"}
