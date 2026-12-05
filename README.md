# TravelSnap — Tus lugares, tus momentos

Aplicación Android para registrar lugares turísticos, consultar sus datos y organizar futuras visitas. Proyecto individual de Pablo.

## Tarea 6

Se agregó una base de datos local con Room. Los lugares ya no dependen de la lista en memoria: se conservan al cerrar el proceso y volver a abrir la aplicación.

La estructura sigue los ejemplos de base de datos del curso:

- `PlaceEntity`: tabla `places`, con ID numérico autogenerado.
- `PlaceDao`: consultas para crear, buscar, listar, actualizar y eliminar.
- `Converters`: guarda categoría, provincia y referencias de fotografías.
- `AppDatabase`: abre `travelsnap_database`, versión 1.
- `PlaceRoomRepository`: conecta el DAO con el modelo y conserva los filtros existentes.
- `PlaceViewModel`: permite a las Activities usar el repositorio.

Las consultas usan métodos `suspend` y se llaman desde el ciclo de vida de la Activity para no bloquear la pantalla. No se utiliza Flow. Se mantienen Kotlin, layouts XML, `findViewById`, Intents y diálogos de confirmación.

## Funcionalidades completadas

- Crear lugares con nombre, descripción, categoría, provincia y coordenadas.
- Consultar la lista y el detalle, donde aparece el ID generado.
- Buscar por ID en el formulario para cargar el lugar en modo edición.
- Actualizar y eliminar con diálogo de confirmación. Cancelar conserva los datos.
- Validar los campos y las coordenadas antes de guardar.
- Guardar los lugares, favoritos, fecha de creación y referencias de fotos en Room.
- Buscar por nombre, filtrar por categoría, provincia y favoritos, y ordenar por nombre.
- Mantener las opciones existentes de cámara y galería. Las nuevas fotos de cámara se guardan en archivos internos, no en caché; se conserva el permiso de lectura de las imágenes seleccionadas.
- Mostrar las coordenadas en la vista local de ubicaciones.
- Textos en español e inglés y selección de tema durante la sesión.

La base de datos comienza vacía. Los ejemplos de la antigua lista en memoria no se insertan automáticamente ni se recuperan después de borrar un lugar. El usuario de demostración y sus preferencias todavía se mantienen en memoria.

## Funcionalidades pendientes

- Integrar un proveedor real de mapas; la pantalla actual es una vista local de coordenadas y marcadores simulados.
- Crear cuentas reales y autenticar contra un servidor. El inicio de sesión actual es solo de demostración.
- Guardar las preferencias de idioma y tema entre sesiones.
- Sincronizar o respaldar los lugares fuera del dispositivo.
- Gestionar automáticamente los archivos de fotos que dejan de estar asociados a un lugar.
- Grabar la explicación de la demo y agregar su enlace en la sección siguiente.

## Video de demostración

**Enlace pendiente.** Pablo grabará la demo con su voz y añadirá aquí el enlace cuando esté disponible.

Guía para la grabación:

1. Iniciar sesión con `demo@travelsnap.com` y contraseña `travel123`.
2. Pulsar **+**, completar los campos y guardar un lugar. Explicar que Room genera su ID.
3. Abrir el detalle y mostrar el ID. Volver al formulario, buscar ese ID y comprobar que los datos se cargan para editar.
4. Cambiar el nombre, cancelar la confirmación y mostrar que no se modificó. Repetir y aceptar.
5. Cerrar completamente la app y volver a abrirla; iniciar sesión de nuevo y comprobar que el lugar sigue guardado.
6. Eliminar el lugar: primero cancelar y después aceptar. Volver a abrir la app para mostrar que no reaparece.
7. Mostrar el README y mencionar las funciones pendientes, especialmente mapa real y cuentas de usuario.

## Mockups

![Mockups de TravelSnap](docs/mockups.png)

Los mockups muestran la propuesta completa. Las tecnologías sugeridas dentro de la imagen no describen necesariamente esta entrega: las pantallas actuales usan XML y el mapa real sigue pendiente.

## Ejecutar y probar

Abrir la carpeta del repositorio en Android Studio y sincronizar Gradle. Se conserva SDK 37, Android mínimo 13 y la configuración de Gradle del proyecto. La base de datos no requiere internet ni una cuenta externa.

```text
gradlew.bat assembleDebug testDebugUnitTest
```

Las pruebas de Android son `PlaceDatabaseTest` y `PlaceCrudTest`. Comprueban la persistencia al cerrar y reabrir la base de datos, la conversión de campos, filtros, favoritos y el CRUD desde el formulario con confirmaciones.

```text
gradlew.bat connectedDebugAndroidTest
```

Verificado en emulador Android 13: compilación, pruebas unitarias, pruebas de Room y del formulario. También se comprobó que un registro seguía guardado después de detener el proceso y abrir una instancia nueva de la app.

Borrar los datos de la app o desinstalarla elimina la base de datos y los archivos internos. El permiso a una imagen de galería puede dejar de ser válido si el usuario borra esa imagen o revoca el acceso.

## Entrega

La tarea 6 se prepara en `task6-pablo-travelsnap`, a partir de `Dev`, con un PR independiente hacia `main`. El PR de tarea 5 se conserva sin cambios. El PR se titula `Task6-Pablo-TravelSnap` y solicita revisión a `ebarahonautn`. La integración a `main` queda pendiente de su aprobación.
