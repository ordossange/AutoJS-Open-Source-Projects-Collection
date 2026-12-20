package model

type Task struct {
	Name string
	Cmd string
	Deps []string
}