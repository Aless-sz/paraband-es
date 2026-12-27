# Flujo de actualización desde la app original

Objetivo: cuando `dylenq/paraband` publique una versión nueva, poder traerla a nuestra copia sin
perder la traducción al español ni nuestras mejoras, y decidir con criterio qué conservar.

## Preparación (una sola vez)

```bash
git remote add upstream https://github.com/dylenq/paraband.git
git fetch upstream --tags
```

Nuestra rama de trabajo es `main` (o `es`). La original vive en `upstream/main`.

## Actualización paso a paso

```bash
./scripts/update-from-upstream.sh
```

O a mano:

```bash
git fetch upstream --tags
git checkout -b update/upstream-$(date +%Y%m%d)
git merge upstream/main
```

### Si hay conflictos

Los conflictos más probables:

- `app/src/main/res/values/strings.xml` y `values-es/strings.xml`: la original añade o cambia
  textos. Resolver conservando nuestras claves y añadiendo las nuevas.
- Archivos Kotlin donde extrajimos literales a recursos: la original puede haber cambiado esas
  líneas. Resolver manteniendo `stringResource(...)` / `UiStrings.s(...)` y el texto nuevo.

Después de resolver:

```bash
./gradlew :app:assembleDebug -PeqAppIdSuffix=.es
```

## Revisión de qué conservar

En cada actualización, comparar `upstream/main` con nuestra rama:

```bash
git log --oneline HEAD..upstream/main        # qué trae la original
git diff upstream/main..HEAD --stat          # qué tenemos nosotros de más
```

Criterios:

1. **Mejoras de la original** (accesibilidad, rendimiento, nuevos ajustes, correcciones): aceptarlas
   y traducir los textos nuevos.
2. **Textos nuevos o cambiados**: añadir a `values/strings.xml` y traducir en `values-es/strings.xml`.
3. **Nuestras cosas** (traducción, sufijo `.es`, mejoras propias): conservarlas salvo que la
   original aporte algo claramente mejor.
4. **Solapamientos** (p. ej. si la original añade su propia traducción al español): comparar
   cobertura y calidad, y quedarse con la mejor o fusionar.
5. **Cambios de comportamiento**: si la original cambia algo que nosotros también tocamos, decidir
   caso por caso y anotarlo en `docs/BITACORA.md`.

## Bitácora

Anotar cada actualización en `docs/BITACORA.md`: fecha, versión/commit de la original, qué se
aceptó, qué se conservó y qué se descartó.
