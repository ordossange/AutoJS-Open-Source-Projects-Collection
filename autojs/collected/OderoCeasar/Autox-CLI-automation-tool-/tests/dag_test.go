package tests

import (
	"testing"

	"autox/scheduler"
)

func TestTopoSort(t *testing.T) {
	tasks := map[string][]string{
		"test":  {"build"},
		"build": {},
	}

	order, err := scheduler.TopoSort(tasks)
	if err != nil {
		t.Fatal(err)
	}

	if order[0] != "build" {
		t.Fatalf("expected build first, got %v", order)
	}
}
