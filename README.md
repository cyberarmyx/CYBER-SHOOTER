# CYBER SHOOTER — Android starter project
Copyright CYBERARMY®

## What is included
- Native Android Java project, landscape immersive game canvas
- Stickman protagonist CYBER, five named enemy identities with rotating colors
- 100-stage progression, four selectable weapon profiles, scoring, health, saved level/gun
- Touch movement, fire and weapon switch controls
- Offline/no permissions

## Build APK
1. Install Android Studio (current stable) and Android SDK platform 35.
2. Open this folder in Android Studio.
3. Let Gradle sync (requires internet once to download Gradle/Android plugin).
4. Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Output typically: `app/build/outputs/apk/debug/app-debug.apk`.

## Important prototype limits
This is a playable starter, not a polished commercial game. It currently uses drawn stick figures and canvas shapes (no external art/audio), simple enemy movement and hit detection, and four weapon profiles whose damage/rate values are defined for extension. Level advancement is automatic on enemy defeat. Production-quality sound, boss mechanics, proper projectile collision, balanced weapon-specific behavior, pause/menu/settings, and signed release build are not included yet.
