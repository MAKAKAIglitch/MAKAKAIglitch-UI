# GitHub Actions

## Android CI

Workflow: [android-ci.yml](../.github/workflows/android-ci.yml)

The workflow is intentionally manual-only. Its only event is `workflow_dispatch`; it does not run on commits, pushes, pull requests, tags, or a schedule.

### Run manually

1. Open the repository's **Actions** tab.
2. Select **Android CI**.
3. Select **Run workflow**.
4. Keep the branch set to `main`.
5. Leave **Upload the debug APK** enabled if you want the APK attached to the run.
6. Start the workflow.

### What it checks

- Sets up JDK 17 and Android SDK API 37.
- Installs the Gradle version required by AGP 9.5.0.
- Builds the reusable library and Showcase debug variants.
- Uploads the Showcase debug APK as an artifact when enabled.

The workflow does not publish releases or deploy artifacts. The APK artifact is retained for 14 days.

### Trigger policy

Do not add `push`, `pull_request`, `schedule`, or other automatic events without an explicit project-owner decision. Keep this workflow manual-only.
