package cmd

import (
	"github.com/spf13/cobra"
)

var rootCmd = &cobra.Command{
	Use:   "autox",
	Short: "Autox is a fast concurrent task automation CLI",
	Long: `Autox is an open-source automation engine written in Go.
It allows you to define tasks with dependencies and execute them concurrently.`,
}

func Execute() error {
	return rootCmd.Execute()
}

func init() {
	rootCmd.AddCommand(runCmd)
}
