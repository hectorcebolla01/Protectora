# API de Protectoras de Animales

Autor/a: Héctor APELLIDO · 2º DAW · DWES · Proyecto 1

## Tema

API para gestionar protectoras de animales y los animales que tienen en adopción. El recurso principal es la **protectora** (`Shelter`) y el secundario es el **animal** (`Animal`). Cada animal pertenece a una protectora y guarda su `shelterId`.

## Cómo arrancarla

```
./mvnw spring-boot:run           (en PowerShell: .\mvnw.cmd spring-boot:run)
```

La API queda en http://localhost:8080. Los datos de ejemplo se cargan al arrancar: 5 protectoras y 9 animales. La protectora 5 (Huellas de Getafe) no tiene animales.

## Endpoints

| Método | Ruta | Qué hace | Respuestas |
|---|---|---|---|
| GET | /api/v1/shelters | Lista todas las protectoras | 200 (sin protectoras: [] y 200) |
| GET | /api/v1/shelters/{id} | Una protectora | 200 · 404 si no existe |
| POST | /api/v1/shelters | Crea una protectora | 201 + Location · 409 si el nombre ya existe |
| PUT | /api/v1/shelters/{id} | Reemplaza todos los datos de una protectora | 200 · 404 · 409 si el nombre es de otra protectora |
| DELETE | /api/v1/shelters/{id} | Borra una protectora | 204 · 404 · 409 si tiene animales |
| GET | /api/v1/shelters/{id}/animals | Los animales de una protectora | 200 · 404 si la protectora no existe |
| GET | /api/v1/animals?species=DOG | Lista los animales; el filtro por especie es opcional | 200 |
| GET | /api/v1/animals/{id} | Un animal | 200 · 404 |
| POST | /api/v1/animals | Crea un animal en una protectora (el `shelterId` va en el cuerpo) | 201 + Location · 404 si la protectora no existe · 400 si la edad no está entre 0 y 30 |
| DELETE | /api/v1/animals/{id} | Borra un animal | 204 · 404 |
| PATCH | /api/v1/animals/{id} | Cambia solo el estado del animal (ampliación) | 200 · 404 · 400 si no se indica el estado |
| GET | /api/v1/shelters/{id}/stats | Resumen de la protectora calculado con Streams (ampliación) | 200 · 404 |

Valores de los enum: `type` = PUBLIC, PRIVATE, ASSOCIATION · `species` = DOG, CAT, RABBIT, BIRD · `status` = AVAILABLE, RESERVED, ADOPTED.

## Reglas de negocio

- 404 cuando se pide, modifica o borra una protectora o un animal que no existe, y cuando se crea un animal en una protectora que no existe.
- 409 cuando se crea o se modifica una protectora con un nombre que ya tiene otra (sin distinguir mayúsculas).
- 409 cuando se borra una protectora que todavía tiene animales.
- 400 cuando se crea un animal con una edad menor que 0 o mayor que 30, o sin `shelterId`.
- Un animal nuevo siempre empieza con el estado AVAILABLE; el estado se cambia con el PATCH.

## Ampliaciones hechas

- PATCH que cambia solo el estado del animal: `PATCH /api/v1/animals/{id}` con `{"status": "ADOPTED"}` (0,5).
- Endpoint de resumen con Streams: `GET /api/v1/shelters/{id}/stats` devuelve el total de animales, cuántos hay de cada especie, cuántos están disponibles, la edad media y las plazas libres (0,5).

## Decisiones

- El estado del animal no se envía al crearlo: un animal que llega a la protectora siempre está disponible, y solo cambia con el PATCH. Así el cliente no puede crear un animal ya adoptado.
- El nombre de la protectora no se puede repetir porque es como la reconoce la gente; la comparación ignora mayúsculas para que "patitas madrid" y "Patitas Madrid" cuenten como el mismo.
- La edad máxima es 30 porque ningún animal de las especies que acogemos vive más.
- La respuesta del animal incluye `shelterName` para que el cliente no tenga que hacer otra petición para saber dónde está.
