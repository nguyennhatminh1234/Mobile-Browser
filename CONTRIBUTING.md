# Contributing

Thanks for your interest in Mobile Browser.

The project is currently in the planning and pre-development stage. The architecture and feature set may change as prototypes reveal technical constraints.

## Before contributing

- Read [README.md](README.md).
- Review [SPECIFICATION.md](SPECIFICATION.md) for product scope.
- Review [ARCHITECTURE.md](ARCHITECTURE.md) before proposing structural changes.
- Check [ROADMAP.md](ROADMAP.md) to understand current priorities.

## Contribution principles

- Keep the browser lightweight and maintainable.
- Prefer simple solutions over unnecessary dependencies.
- Do not add advertising or analytics SDKs.
- Do not introduce mandatory accounts or project-operated backend services.
- Respect user privacy and request permissions only when needed.
- Measure performance impact instead of assuming a change is faster.
- Keep Android-specific behavior in Kotlin unless there is a clear reason to use native Rust code.
- Do not bypass WebView limitations with misleading claims.

## Proposing a change

For significant features or architecture changes, open an issue first and describe:
1. The problem being solved.
2. The proposed behavior.
3. User and privacy impact.
4. Performance and memory impact.
5. Compatibility concerns.
6. Testing approach.

For small documentation fixes, a focused pull request is welcome.

## Code quality

When implementation begins:
- Keep changes focused.
- Use clear names and document non-obvious decisions.
- Add tests for new logic where practical.
- Avoid committing generated build output, local IDE state, or secrets.
- Never commit API keys, signing credentials, passwords, or personal tokens.

## Pull requests

A pull request should:
- Explain what changed and why.
- Link related issues when applicable.
- Include test results or explain why tests could not be run.
- Mention user-visible behavior changes.
- Mention new permissions or third-party dependencies.

Be respectful and constructive in reviews. Technical disagreements should be resolved with evidence, reproducible tests, and documented trade-offs.

## License

A project license has not yet been selected. Do not assume contributions are covered by a particular open-source license until the repository owner adds and documents one.
