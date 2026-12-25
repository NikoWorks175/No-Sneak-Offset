
# Contributing to No Sneak Offset

Thank you for your interest in contributing to No Sneak Offset.

Contributions are welcome, whether they involve bug fixes, code improvements, documentation or compatibility updates.

Please take a moment to read these guidelines before submitting a contribution.

## Before You Start

Before opening an issue or submitting a pull request:

- Check whether the issue has already been reported.
- Check whether a similar pull request already exists.
- Make sure your contribution is relevant to the purpose of No Sneak Offset.

For significant changes, it is recommended to open an issue first to discuss the proposed approach.

## Reporting Bugs

If you encounter a bug, please use the official bug report template:

[Open a Bug Report](https://github.com/NikoWorks175/No-Sneak-Offset/issues/new?template=bug_report.yml)

Please provide as much relevant information as possible, including:

- Minecraft version.
- No Sneak Offset version.
- Fabric Loader version.
- Operating system.
- Steps to reproduce the issue.
- Expected and actual behavior.
- Relevant logs or crash reports, if available.

Clear and reproducible reports make it easier to investigate problems.

## Suggesting Changes

Suggestions are welcome, provided they remain consistent with the project's purpose.

No Sneak Offset is designed to address the unwanted visual offset affecting the player's feet while sneaking.

Contributions should preserve this focus and avoid introducing unrelated functionality or unnecessary complexity.

## Pull Requests

When submitting a pull request:

1. Make sure your changes address a specific problem or improvement.
2. Keep changes focused and avoid unrelated modifications.
3. Follow the existing project structure and coding style.
4. Verify that the project builds successfully.
5. Provide a clear description of what you changed and why.

For changes affecting rendering behavior, include reproduction steps or screenshots when useful.

Pull requests may be reviewed, requested for changes or declined if they do not fit the project's direction.

## Development Environment

The project currently targets:

- Minecraft Java Edition 26.4.1
- Java 25
- Fabric Loader 0.20.1 or newer
- Fabric API

To build the project locally, run:

```bash
./gradlew build
```

On Windows, use:

```powershell
.\gradlew.bat build
```

The generated artifacts can be found in the `build/libs` directory.

## Code Style

Please follow the conventions already used throughout the codebase.

In particular:

- Use clear and descriptive names.
- Keep methods focused on their responsibilities.
- Avoid unnecessary dependencies.
- Remove unused imports and code.
- Do not introduce unrelated formatting changes.

Keep the implementation as simple as possible while maintaining readability.

## License

By submitting a contribution, you confirm that you have the right to submit it under the project's licensing terms.

No Sneak Offset is distributed under the [Mozilla Public License 2.0](LICENSE).

Contributions are subject to the same license.

---

Thank you for helping improve No Sneak Offset.
