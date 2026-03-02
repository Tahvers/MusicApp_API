# MusicApp API – Backend REST con Spring Boot

API REST inspirada en un reproductor de música, desarrollada con Spring Boot.

Permite gestionar usuarios, canciones y playlists, incluyendo una relación muchos-a-muchos entre playlists y canciones mediante una tabla intermedia.

El proyecto sigue una arquitectura por capas (Controller – Service – Repository), utiliza DTOs para separar modelos de entrada y salida, mappers para la conversión de datos, validación con Jakarta Validation y un sistema centralizado de manejo de excepciones.

---

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- Base de datos H2 (en memoria)
- Maven
- Lombok
- Jakarta Validation

---

## Arquitectura

El proyecto sigue una arquitectura por capas claramente separada:

- **Controller** → Gestiona las peticiones HTTP.
- **Service** → Contiene la lógica de negocio.
- **Repository** → Acceso a base de datos.
- **DTOs** → Separación entre modelos de entrada y salida.
- **Mappers** → Conversión entre entidades y DTOs.
- **Global Exception Handler** → Manejo centralizado de errores (400 y 404).

---

## Modelo de datos

Entidades principales:

- **User**
- **Song**
- **Playlist**
- **PlaylistSong** (tabla intermedia para relación muchos-a-muchos)

Relaciones:

- Un usuario puede tener varias playlists.
- Una playlist puede contener varias canciones.
- Una canción puede pertenecer a varias playlists.

---

## Endpoints principales

### Usuarios
- `POST /users`
- `GET /users`
- `GET /users/{id}`

### Canciones
- `POST /songs`
- `GET /songs`
- `GET /songs/{id}`

### Playlists
- `POST /users/{id}/playlists`
- `GET /users/{id}/playlists`
- `GET /playlists/{id}`
- `DELETE /playlists/{id}`

### Gestión de canciones en playlist
- `POST /playlists/{playlistId}/songs`
- `DELETE /playlists/{playlistId}/songs/{songId}`

---

## Manejo de errores

La API implementa un sistema centralizado de gestión de errores:

- **400 Bad Request** → Errores de validación.
- **404 Not Found** → Recurso no encontrado (mediante `ResourceNotFoundException`).
- **204 No Content** → Eliminaciones exitosas.

Ejemplo de error 400:


```json
{
  "message": "Validation failed",
  "errors": [
    {
      "field": "name",
      "error": "no debe estar vacío"
    }
  ]
}
```

Ejemplo de error 404:

```json
{
  "message": "User not found with id 10"
}
```


