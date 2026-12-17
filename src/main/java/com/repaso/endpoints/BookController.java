package com.repaso.endpoints;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * EJERCICIOS 1 a 4: escribe aquí los endpoints de /api/books.
 * Usa el atributo 'store' para acceder a los datos (ver BookStore).
 * No devuelvas nunca la entidad Book: recibe BookRequest y responde con BookResponse.
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookStore store;

    public BookController(BookStore store) {
        this.store = store;
    }

    // TODO Ejercicio 1: GET /api/books y GET /api/books/{id}
    // TODO Ejercicio 2: filtros ?author= y ?limit=
    // TODO Ejercicio 3: POST /api/books
    // TODO Ejercicio 4: PUT /api/books/{id} y DELETE /api/books/{id}
}
