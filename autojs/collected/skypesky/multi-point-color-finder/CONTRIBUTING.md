# Contributing to Multi-Point Color Finder

Thank you for your interest in contributing to Multi-Point Color Finder!

## Development Setup

### Prerequisites

- [Bun](https://bun.sh/) (do **not** use npm/yarn)
- Rust (latest stable)
- Node.js 18+

### Install Dependencies

```bash
bun install
```

### Run in Development Mode

```bash
bun run tauri dev
```

### Build for Production

```bash
bun run tauri build
```

## Code Conventions

### Commit Messages

This project follows [Conventional Commits](https://www.conventionalcommits.org/):

- `feat:` new feature
- `fix:` bug fix
- `refactor:` code refactoring
- `chore:` build/tooling changes
- `docs:` documentation only changes
- `test:` adding or updating tests

Format: `<type>: <description>`

Examples:
```
feat: add dark mode support
fix: correct color picking on rotated images
chore: update Rust dependencies
```

### TypeScript

- Use TypeScript for all new code
- Avoid `any` type
- Prefer interfaces over type aliases for object shapes

### Rust (Tauri Backend)

- Run `cargo check --manifest-path src-tauri/Cargo.toml` before committing
- Follow Rust idioms and best practices
- All public APIs should have documentation comments

## Testing

### Run Tests

```bash
bun run test:run
```

### Rust Checks

```bash
cargo check --manifest-path src-tauri/Cargo.toml
```

## Documentation

When modifying source code:

1. Check if documentation in `docs/` needs updating
2. Run `bun run doc` to verify docs build correctly
3. Update relevant guides if behavior changes

## Pull Request Process

1. Fork the repository
2. Create a feature branch from `master`
3. Make your changes with passing tests
4. Ensure both `bun run test:run` and `cargo check` pass
5. Open a pull request with a clear description

## Code of Conduct

- Be respectful and constructive
- Focus on what is best for the project
- Open an issue for discussions before large changes
