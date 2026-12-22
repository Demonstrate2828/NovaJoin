# NovaJoin

Minimal join/quit message plugin for NOVA SMP (Paper 1.21.11).

Messages (gray):
- `+ Player присоединился к игре`
- `− Player покинул игру`

## Build
Requires Java 21 and Gradle:
```bash
gradle clean build
```

The plugin JAR will be in `build/libs/`.

GitHub Actions builds the JAR on every push to `main` and on manual workflow dispatch. Download it from the workflow run's **Artifacts** section.

## Install
Copy `NovaJoin-1.0.0.jar` into the server's `plugins/` folder and restart Paper.