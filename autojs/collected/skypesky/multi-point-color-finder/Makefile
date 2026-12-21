.PHONY: dev build build-m1 build-intel build-win bump-version docs npm-mirror npm-mirror-cn npm-mirror-default clean help

# Development
dev:
	bun run tauri dev

# Bump version (auto generate RYY.M.D version)
bump-version:
	bun run bump-version

# Documentation dev server
docs:
	bun run docs

# Production build
build:
	bun run tauri build

# Apple Silicon M1 build
build-m1:
	./build.m1

# Intel Mac build
build-intel:
	./build.x64

# Windows build
build-win:
	bun run tauri build -- --target x86_64-pc-windows-msvc --bundles msi,nsis

# Set NPM to use China mirror (Alibaba/Taobao)
npm-mirror-cn:
	@echo "设置 NPM 镜像为淘宝..."
	@npm config set registry https://registry.npmmirror.com
	@echo "当前 registry: $$(npm config get registry)"

# Restore NPM to default registry
npm-mirror-default:
	@echo "恢复 NPM 镜像为官方..."
	@npm config set registry https://registry.npmjs.org
	@echo "当前 registry: $$(npm config get registry)"

# Show current NPM registry
npm-mirror:
	@echo "当前 NPM registry: $$(npm config get registry)"

# Clean cache
clean:
	rm -rf dist/
	rm -rf node_modules/.vite/
	rm -rf src-tauri/target/aarch64-apple-darwin/release/.fingerprint
	rm -rf src-tauri/target/aarch64-apple-darwin/release/build
	rm -rf src-tauri/target/aarch64-apple-darwin/release/deps
	rm -rf src-tauri/target/aarch64-apple-darwin/release/incremental

# Help
help:
	@echo "七七多点找色助手 - Makefile"
	@echo ""
	@echo "用法:"
	@echo "  make dev              开发模式运行 (bun run tauri dev)"
	@echo "  make build            生产构建 (bun run tauri build)"
	@echo "  make build-m1         构建 Apple Silicon 版本"
	@echo "  make build-intel      构建 Intel Mac 版本"
	@echo "  make build-win        构建 Windows 版本"
	@echo "  make docs             文档开发服务器 (本地预览)"
	@echo "  make npm-mirror-cn    设置淘宝 NPM 镜像 (中国用户)"
	@echo "  make npm-mirror-default 恢复官方 NPM 镜像"
	@echo "  make npm-mirror       查看当前 NPM 镜像"
	@echo "  make clean            清理构建缓存"
	@echo "  make help             显示本帮助"
