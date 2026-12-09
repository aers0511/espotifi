# Capa de servicio de Espotifi

La capa de servicio concentra reglas de negocio y validaciones. La vista debe invocar estos servicios y no acceder directamente a los repositorios.

## Servicios

- `UsuarioService`: registro, autenticación, consulta y edición de perfil. Incluye métodos `...DTO` para que la GUI reciba datos públicos sin el hash de contraseña.
- `ArtistaService`: registro, consulta, filtros, actualización y eliminación de artistas; administra integrantes y su historial.
- `AlbumService`: registro, consulta, filtros por artista/nombre/género/fechas, actualización y eliminación. `registrarParaArtista` crea la copia descriptiva del artista dentro del álbum.
- `CancionService`: alta, consulta, edición y eliminación de canciones embebidas; valida duración, pista y duplicidad de número de pista.
- `FavoritoService`: agrega artistas, álbumes y canciones como copias descriptivas embebidas en el usuario; permite filtrar y eliminar.
- `GeneroService`: consulta, restricción y retiro de géneros no deseados. La persistencia agrega la restricción y elimina favoritos afectados en una sola actualización del documento de usuario.
- `BusquedaService`: búsqueda global simultánea de artistas, álbumes y canciones, además de consultas específicas que devuelven DTO.
- `InsercionMasivaService`: valida 30 artistas por integrante (15 solistas y 15 bandas), al menos dos álbumes por artista y tres canciones por álbum. Se invoca una vez por cada integrante del equipo.

## Reglas y límites

- Las consultas de catálogo que reciben `usuarioId` requieren un ObjectId válido y excluyen los géneros restringidos por ese usuario.
- Los DTO son proyecciones para la GUI; `UsuarioDTO` no expone `passwordHash`.
- No existe colección ni repositorio independiente de personas: los datos históricos de cada participación se guardan directamente en `artistas.integrantes`.
- La cuenta de usuario no tiene operación de eliminación.
- La inserción masiva valida todos los datos antes de iniciar escrituras. Como los repositorios actuales escriben en colecciones separadas y no comparten una sesión transaccional, un error de conexión durante las escrituras todavía podría dejar una carga parcial.
- La compilación integral Maven y las pruebas reales contra MongoDB deben ejecutarse en el entorno de desarrollo del proyecto.
