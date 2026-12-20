package cmd

import (
	"fmt"

	"autox/engine"
	"autox/parser"
	"autox/scheduler"

	"github.com/spf13/cobra"
)

var configPath string

var runCmd = &cobra.Command{
	Use:   "run [task]",
	Short: "Run an automation task",
	Args:  cobra.ExactArgs(1),
	RunE: func(cmd *cobra.Command, args []string) error {
		

		cfg, err := parser.LoadConfig(configPath)
		if err != nil {
			return err
		}

		// Build dependency map
		deps := make(map[string][]string)
		for name, t := range cfg.Tasks {
			deps[name] = t.Deps
		}

		order, err := scheduler.TopoSort(deps)
		if err != nil {
			return err
		}

		// Create jobs
		var jobs []scheduler.Job
		for _, name := range order {
			task := cfg.Tasks[name]
			taskName := name
			taskCmd := task.Cmd

			jobs = append(jobs, func() error {
				fmt.Println("▶ Running:", taskName)
				return engine.RunCommand(taskCmd)
			})
		}

		return scheduler.RunParallel(jobs, 4)
	},
}

func init() {
	runCmd.Flags().StringVarP(
		&configPath,
		"file",
		"f",
		"autox.yaml",
		"Path to automation config file",
	)
}
