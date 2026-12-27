# Paraband en español (copia propia)

Esta es una copia de **Paraband** (app Android de ecualizador paramétrico de Dylenq) con la interfaz
traducida al español. Se mantiene como repositorio propio para poder actualizarla cuando la app
original publique cambios, conservando nuestra traducción y lo que vayamos añadiendo.

- Repositorio original: https://github.com/dylenq/paraband
- Licencia original: **GPL-3.0** (ver `LICENSE`). Al ser software libre, se puede modificar y
  redistribuir manteniendo la misma licencia y conservando los avisos de copyright.
- Base de esta copia: commit `d6bfc86` (versión 0.3.3, versionCode 6).

## Qué se ha hecho

1. **Internacionalización real**: los textos estaban incrustados en Kotlin/Compose. Se han extraído
   a recursos Android:
   - `app/src/main/res/values/strings.xml` — inglés (por defecto)
   - `app/src/main/res/values-es/strings.xml` — español
2. **Traducción completa** de pantallas, ajustes, mensajes, errores, botones, descripciones de
   accesibilidad y plurales (307 cadenas en cada idioma).
3. **Sin cambios de diseño ni de comportamiento**: se conservan los mismos componentes, medidas,
   colores, iconos, rutas y lógica. Solo cambia de dónde salen los textos.
4. **Objetos de texto puro** (`AppsCopy`, `DevicesCopy`, `SessionCopy`, `TrackingCopy`,
   `ImportExportCopy`, `PresetNames`, `NumericField`, `Formats`, `CurveStats`, `NodeSpeech`,
   `BandMenu`) leen de recursos mediante `UiStrings`, y siguen devolviendo el inglés por defecto
   cuando no hay `Resources` (tests JVM), para no romper las pruebas existentes.
5. **Instalación junto a la original**: `app/build.gradle.kts` admite el sufijo opcional
   `-PeqAppIdSuffix=.es`, que cambia el `applicationId` a `com.dylenq.eq.es` para que la APK en
   español conviva con la oficial. Shizuku usa el `applicationId` real (`BuildConfig.APPLICATION_ID`).

## Compilar la APK en español

Requisitos: JDK 17+, Android SDK (platform 37, build-tools) y Gradle wrapper incluido.

```bash
# 1) APK en español que sustituye a la original (mismo applicationId)
./gradlew :app:assembleRelease

# 2) APK en español que se instala AL LADO de la original (recomendado)
./gradlew :app:assembleRelease -PeqAppIdSuffix=.es

# 3) Prueba de compilación sin firma de release
./gradlew :app:assembleDebug -PeqAppIdSuffix=.es
```

La APK queda en `app/build/outputs/apk/release/` (o `debug/`).

Firma: el proyecto usa `keystore.properties` o variables de entorno
(`EQ_KEYSTORE_FILE`, `EQ_KEYSTORE_PASSWORD`, `EQ_KEY_ALIAS`, `EQ_KEY_PASSWORD`). Para una build de
prueba se puede usar `-PtestSigning=true` (clave de prueba incluida, no publicar).

Instalar sin reemplazar la original:

```bash
adb install -r app/build/outputs/apk/release/app-release.apk
```

Con el sufijo `.es`, la app aparece como una segunda instalación y no toca la oficial.

## Actualizar desde la app original

Ver `docs/ACTUALIZACIONES.md` y el script `scripts/update-from-upstream.sh`.

Resumen del flujo:

```bash
git remote add upstream https://github.com/dylenq/paraband.git   # una sola vez
./scripts/update-from-upstream.sh
```

El script:
1. Trae los cambios de `upstream`.
2. Crea una rama `update/upstream-<fecha>`.
3. Hace merge de `upstream/main` en nuestra rama.
4. Si hay conflictos, los deja marcados para revisar (normalmente en `strings.xml` y en los
   archivos donde extrajimos textos).
5. Muestra un resumen de qué cambió en la original para decidir qué conservar.

## Criterio para decidir qué conservar

En cada actualización conviene revisar:

- **Textos nuevos en la original**: añadirlos a `values/strings.xml` y traducirlos en
  `values-es/strings.xml`.
- **Textos que la original cambió**: actualizar el inglés y revisar si la traducción española sigue
  siendo correcta.
- **Cambios de diseño o comportamiento**: si la original mejora algo (accesibilidad, rendimiento,
  nuevos ajustes), normalmente se acepta y se vuelve a traducir lo que haga falta.
- **Cosas nuestras** (traducción, sufijo `.es`, mejoras propias): se conservan siempre que no
  entren en conflicto con una mejora clara de la original.
- **Si la original ya incorpora algo que teníamos** (por ejemplo, su propia traducción al español):
  comparar calidad y cobertura, y quedarse con la mejor o fusionar.

## Estado y limitaciones

- La traducción se ha hecho sobre el código público; **no se ha compilado la APK en este entorno**
  (no hay JDK ni Android SDK aquí). Hay que compilarla en una máquina con Android Studio/SDK.
- Los textos de `help/` o documentación interna, si existen en la original, no forman parte de la
  interfaz de la app y no se han traducido.
- Revisar en dispositivo: pantallas de Ajustes, hoja de preajustes, curva, tarjetas de preamp/tono,
  notificación y mosaico de Ajustes rápidos.
