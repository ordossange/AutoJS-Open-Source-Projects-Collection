import json
import os
import tempfile
import pytest
from src.state import load_state, save_state, get_new_registrants

def test_load_state_returns_empty_dict_when_file_missing():
    result = load_state("/nonexistent/path/state.json")
    assert result == {}

def test_save_and_load_roundtrip():
    with tempfile.NamedTemporaryFile(suffix=".json", delete=False) as f:
        path = f.name
    try:
        data = {"event_123": ["reg_1", "reg_2"]}
        save_state(data, path)
        result = load_state(path)
        assert result == data
    finally:
        os.unlink(path)

def test_get_new_registrants_returns_all_when_event_unseen():
    state = {}
    registrants = [
        {"id": "reg_1", "name": "Alice", "car_class": "STR"},
        {"id": "reg_2", "name": "Bob", "car_class": "CS"},
    ]
    new = get_new_registrants("event_123", registrants, state)
    assert new == registrants

def test_get_new_registrants_filters_seen():
    state = {"event_123": ["reg_1"]}
    registrants = [
        {"id": "reg_1", "name": "Alice", "car_class": "STR"},
        {"id": "reg_2", "name": "Bob", "car_class": "CS"},
    ]
    new = get_new_registrants("event_123", registrants, state)
    assert len(new) == 1
    assert new[0]["id"] == "reg_2"

def test_get_new_registrants_returns_empty_when_all_seen():
    state = {"event_123": ["reg_1", "reg_2"]}
    registrants = [
        {"id": "reg_1", "name": "Alice", "car_class": "STR"},
        {"id": "reg_2", "name": "Bob", "car_class": "CS"},
    ]
    new = get_new_registrants("event_123", registrants, state)
    assert new == []
