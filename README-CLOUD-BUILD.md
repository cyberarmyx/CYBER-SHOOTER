# CYBER SHOOTER cloud APK builder

This repository workflow builds the Android project on GitHub-hosted runners and publishes the APK as a downloadable workflow artifact.

## Setup
1. Create/sign in to a GitHub account.
2. Create a **private** repository named `cyber-shooter`.
3. Upload/extract the contents of this ZIP into the repository root, preserving `.github/workflows/build-apk.yml`.
4. Commit to the `main` branch.
5. Open the repository's **Actions** tab. Enable Actions if prompted.
6. Select **Build CYBER SHOOTER APK**, press **Run workflow**, and wait for the green successful run.
7. Open that run and find **Artifacts** at the bottom. Download `CYBER-SHOOTER-debug-apk`; unzip it to obtain `app-debug.apk`.
8. Transfer the APK to your Android device and install. If Android asks, allow installation from that file manager/browser.

## Caveat
This produces a debug APK, suitable for testing and sideloading. It is not a Play Store signed release. A successful cloud build is required before an APK artifact exists. This workflow does not itself certify gameplay or app quality.
