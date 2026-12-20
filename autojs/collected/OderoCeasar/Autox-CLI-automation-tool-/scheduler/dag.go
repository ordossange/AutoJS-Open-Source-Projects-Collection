// scheduler/dag.go
package scheduler

import "errors"

func TopoSort(tasks map[string][]string) ([]string, error) {
	visited := make(map[string]bool)
	stack := make(map[string]bool)
	var result []string

	var visit func(string) error
	visit = func(n string) error {
		if stack[n] {
			return errors.New("cycle detected")
		}
		if visited[n] {
			return nil
		}
		stack[n] = true
		for _, dep := range tasks[n] {
			if err := visit(dep); err != nil {
				return err
			}
		}
		stack[n] = false
		visited[n] = true
		result = append(result, n)
		return nil
	}

	for task := range tasks {
		if err := visit(task); err != nil {
			return nil, err
		}
	}

	return result, nil
}
