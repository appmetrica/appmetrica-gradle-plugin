### AppMetrica Gradle Plugin

This plugin is designed for uploading mappings and symbols during your application build process.
An example of integration is described on [the documentation page](https://appmetrica.io/docs/en/sdk/android/analytics/android-build-plugin).

### Build identity override for checks

For all non-release builds and checks (including tests and linters), we recommend explicitly setting
a stable UUID in `APPMETRICA_BUILD_ID`. This keeps the build identity in generated resources and `info.txt` stable
between runs and improves Gradle remote-cache reuse for downstream tasks.

Also set `offline.set(true)` in the `appmetrica { }` configuration of these non-release variants to prevent
mapping and symbol archives with duplicate UUIDs from being uploaded to the backend. Keep this setting scoped
to non-release variants so release uploads are unaffected.

After the integration setup linked above, set the variable when invoking Gradle, for example:

```sh
APPMETRICA_BUILD_ID=6dc20b78-2ba9-4de6-96b4-77824dd31f14 ./gradlew assembleDebug test lint
```

The plugin reads this environment variable automatically; no DSL setter is needed for the UUID override.
For release builds, leave it unset to preserve the default fresh random UUID on each execution.
Do not share a fixed identity across production builds with different mapping or symbol payloads.

### Requirements

- Android Gradle Plugin from `7.2.0` to `9.4.+` (except `8.0.+`)
- Gradle from `7.4` to `9.8.1`

### Suggesting improvements

To file bugs, make feature requests, or to suggest other improvements, please use the [feedback form](https://appmetrica.io/docs/en/troubleshooting/index).
