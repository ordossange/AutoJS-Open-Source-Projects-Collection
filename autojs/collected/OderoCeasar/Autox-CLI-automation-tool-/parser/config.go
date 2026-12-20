package parser

import (
	"os"

	"gopkg.in/yaml.v3"
)

type Config struct {
	Tasks map[string]struct {
		Cmd  string   `yaml:"cmd"`
		Deps []string `yaml:"deps"`
	} `yaml:"tasks"`
}

func LoadConfig(path string) (*Config, error) {
	data, err := os.ReadFile(path)
	if err != nil {
		return nil, err
	}

	var cfg Config
	err = yaml.Unmarshal(data, &cfg)
	return &cfg, err
}
