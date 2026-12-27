# Bitácora de cambios

## 2026-12-27 — Traducción inicial al español

- Base: `dylenq/paraband` commit `d6bfc86` (v0.3.3, versionCode 6), licencia GPL-3.0.
- Se extrajeron los textos de la interfaz a `res/values/strings.xml` (inglés) y
  `res/values-es/strings.xml` (español), 307 cadenas cada uno.
- Se añadió `UiStrings` para que los objetos de texto puro lean de recursos sin romper los tests JVM.
- Se añadió el sufijo opcional `-PeqAppIdSuffix=.es` para instalar junto a la original.
- Shizuku usa `BuildConfig.APPLICATION_ID`.
- No se compiló la APK en este entorno (sin JDK/Android SDK).
