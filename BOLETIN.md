# Boletín 1: Endpoints en Spring Boot

Repaso teórico: `01-endpoints.md` (apuntes del curso)

## Cómo trabajar

1. Abre esta carpeta como proyecto Maven (Java 25).
2. Edita **solo** [BookController.java](src/main/java/com/repaso/endpoints/BookController.java) y [GreetingController.java](src/main/java/com/repaso/endpoints/GreetingController.java).
3. Comprueba tu trabajo:
   ```
   mvn test                          # todos los ejercicios
   mvn test -Dtest=Ejercicio3Test    # solo el ejercicio 3
   ```
4. Un ejercicio está **completo cuando todos los tests de su clase pasan** (`Ejercicio1Test`, `Ejercicio2Test`...).

No modifiques `BookStore`, `Book`, `BookDTO` ni nada de `src/test`.

> Al empezar, algunos tests de "404 si no existe" ya pasan sin hacer nada (Spring devuelve 404 para una ruta que no existe). No cuentan: el ejercicio solo está hecho cuando pasan **todos** los de su clase.

## El dominio

Una API de libros. `BookStore` guarda los libros en memoria y ofrece estos métodos:

| Método | Qué hace |
|---|---|
| `findAll()` | `List<Book>` con todos |
| `findById(long id)` | `Optional<Book>` |
| `save(BookDTO dto)` | Crea un libro nuevo y lo devuelve (con id) |
| `update(long id, BookDTO dto)` | `Optional<Book>`: vacío si el id no existe |
| `delete(long id)` | `true` si borró algo, `false` si no existía |

Empieza con 4 libros (ids 1 a 4): *El Quijote* y *Novelas ejemplares* (Cervantes), *La Celestina* (Fernando de Rojas) y *Don Juan Tenorio* (Zorrilla).

---

## Ejercicio 1: GET de todos los libros y de uno por id

En `BookController` crea:

| Petición | Respuesta |
|---|---|
| `GET /api/books` | `200` y un array JSON con todos los libros |
| `GET /api/books/{id}` | `200` y el libro; `404` si no existe |

Pistas: `@GetMapping`, `@PathVariable`, `ResponseEntity`.

---

## Ejercicio 2: filtros con `@RequestParam`

Amplía `GET /api/books` con dos parámetros **opcionales**:

- `author`: solo libros cuyo autor **contenga** ese texto, sin distinguir mayúsculas (`?author=cervantes`).
- `limit`: número máximo de libros a devolver. Si no se envía, vale **10**.

Los dos se pueden combinar. Si no hay resultados, devuelve `200` con una lista vacía.

Pistas: `@RequestParam(required = false)`, `@RequestParam(defaultValue = "10")`, `stream().filter(...).limit(...)`.

---

## Ejercicio 3: crear con POST y `@RequestBody`

`POST /api/books` con un JSON como

```json
{ "title": "Fortunata y Jacinta", "author": "Galdós", "year": 1887 }
```

debe crear el libro y responder **`201 Created`** con el libro creado (incluido su `id`).

Pistas: `@PostMapping`, `@RequestBody BookDTO`, `ResponseEntity.status(HttpStatus.CREATED)`.

---

## Ejercicio 4: PUT y DELETE

| Petición | Respuesta |
|---|---|
| `PUT /api/books/{id}` con un `BookDTO` | `200` y el libro actualizado; `404` si no existe |
| `DELETE /api/books/{id}` | `204 No Content` (sin cuerpo); `404` si no existe |

Pistas: `@PutMapping`, `@DeleteMapping`, `ResponseEntity.noContent().build()`.

---

## Ejercicio 5: leer una cabecera con `@RequestHeader`

En `GreetingController` crea `GET /api/greeting`. Debe leer la cabecera **`X-Reader`** y devolver:

```json
{ "message": "Hola, Ana" }
```

(si la cabecera vale `Ana`). Si falta la cabecera, la petición debe fallar con `400`, que es lo que hace Spring por defecto cuando una cabecera obligatoria no llega.

Pistas: `@RequestHeader("X-Reader")`, `Map.of(...)`.
