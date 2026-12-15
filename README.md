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


## Video de demostración

https://youtu.be/cjGe9cG6EsA?si=PXlIOGvDDuDKBmqO
