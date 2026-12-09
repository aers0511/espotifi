# Espotifi — capa de persistencia MongoDB

## Modelo documental

La persistencia utiliza tres colecciones principales:

- `usuarios`: perfil, favoritos y géneros no deseados embebidos.
- `artistas`: solistas y bandas; los integrantes de cada banda son subdocumentos.
- `albumes`: álbum, fotografía del artista y canciones embebidas.

No se guardan referencias entre colecciones. Los `_id` de `usuarios`, `artistas` y `albumes` identifican documentos raíz. Los `_id` de canciones e integrantes identifican subdocumentos dentro de su documento padre; no son referencias a otra colección.

## Historial de integrantes

Cada participación conserva `nombreCompleto` y `nombreArtisticoEnBanda`. El nombre guardado en la banda es una fotografía histórica y no cambia cuando la persona adopta otro nombre artístico. No se persiste `activo`: `fechaSalida == null` significa que sigue activo; una fecha significa que ya salió.

## Álbumes y canciones

Cada álbum contiene una copia de presentación del artista (`nombre`, `tipo`, `genero`, `imagen`) y el arreglo de canciones. Esta copia conserva la atribución histórica del álbum aunque después cambie el nombre del artista.

## Favoritos

Cada favorito se embebe en el usuario y contiene una copia de presentación: tipo, nombre, género principal, géneros relacionados, imagen y, cuando corresponde, artista, álbum, pista y duración. No almacena `elementoId` ni una referencia al documento original. La identidad para evitar duplicados se determina con esos datos descriptivos. Los géneros relacionados permiten que restringir el género del artista también oculte/elimine los álbumes y canciones asociados, aunque tengan otro género propio.

Los favoritos se pueden filtrar por tipo, género y rango de `fechaAgregado`. Al agregarlos se comprueba que el género no esté restringido. `GeneroNoDeseadoRepository.restringirYEliminarFavoritos` agrega el género y elimina sus favoritos en una sola actualización atómica del documento del usuario.

## Restricciones de género

Las consultas destinadas a usuarios reciben `generosNoDeseados` y aplican el filtro en MongoDB. Para artistas, álbumes y canciones se proporcionan métodos de búsqueda que reciben esa lista. En álbumes y canciones se comprueba tanto el género propio como el género del artista embebido. Las búsquedas administrativas por id sin lista de restricciones deben reservarse para tareas internas; la capa de servicio debe utilizar las sobrecargas filtradas al atender consultas de un usuario.

## Imágenes

Los campos `imagen`, `imagenPerfil` y `portada` almacenan rutas relativas, no binarios. Esto evita inflar documentos y permite cargar miniaturas por separado. La aplicación debe guardar los archivos en una carpeta de recursos/imágenes compartida por el proyecto y validar que las rutas existan.

## Conexión y base de datos

Variables opcionales:

- `ESPOTIFI_MONGODB_URI` (por defecto `mongodb://localhost:27017`).
- `ESPOTIFI_DB_NAME` (por defecto `bibliotecaMusical1`; cámbiala al número real de equipo).

La configuración crea índices para correo/nombre de usuario y para campos consultados con frecuencia.
