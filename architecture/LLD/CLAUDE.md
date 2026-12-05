# LLD — Low Level Design Examples

Java LLD examples demonstrating SOLID principles and design patterns.

## Structure

```
src/main/java/examples/
  <problem_name>/    Each LLD problem gets its own sub-package
```

## Package Convention

- Source root: `src/main/java`
- Base package: `examples.<problem_name>`
- Sub-packages: `entities`, `enums`, `interfaces`, `services`
- Never use reserved keywords as package names (`enum`, `class`, etc.) — use plural form (`enums`)

## SOLID Rules — Enforce on Every Class

### S — Single Responsibility
- Each class does exactly one thing
- If you need "and" to describe what a class does, split it

### O — Open/Closed
- Add behavior via new classes, not by modifying existing ones
- Use interfaces/abstract classes as extension points

### L — Liskov Substitution
- Subclasses must be fully substitutable for their parent
- Never override a method to throw or no-op

### I — Interface Segregation
- Keep interfaces small and focused
- Don't force a class to implement methods it doesn't need

### D — Dependency Inversion
- Depend on interfaces, not concrete classes
- Inject dependencies via constructor, not `new` inside a class

## Before Writing Any Class

1. Can you describe it in one sentence without "and"? → Single Responsibility check
2. Is behavior added via extension or modification? → Open/Closed check
3. Are dependencies injected or constructed internally? → Dependency Inversion check
4. Is the interface the smallest it can be? → Interface Segregation check

## Code Style

- Enums go in `enums/` sub-package
- Interfaces go in an `interfaces/` sub-package or alongside implementations with a descriptive name
- Each LLD problem lives in its own sub-package under `examples/`
- Client/main class named `<ProblemName>Client.java`

## SOLID Violation Alerts

When reading or writing any Java file in this project, check for SOLID violations and flag them explicitly before proceeding. Format:

> ⚠️ SOLID violation — [Principle]: [what the issue is] in `ClassName`

## Before Every Commit

Before committing any Java file, scan all changed files for SOLID violations. If any are found, report them and do not commit until they are resolved.
