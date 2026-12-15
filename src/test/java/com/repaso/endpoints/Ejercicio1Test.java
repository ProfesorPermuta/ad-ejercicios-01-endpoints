package com.repaso.endpoints;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 1: GET de todos los libros y de uno por id")
class Ejercicio1Test extends BaseWebTest {

    @Test
    @DisplayName("GET /api/books devuelve los 4 libros")
    void listaTodos() throws Exception {
        mvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(4))
                .andExpect(jsonPath("$[0].title").value("El Quijote"));
    }

    @Test
    @DisplayName("GET /api/books/1 devuelve el libro con id 1")
    void porId() throws Exception {
        mvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("El Quijote"))
                .andExpect(jsonPath("$.author").value("Cervantes"));
    }

    @Test
    @DisplayName("GET /api/books/99 devuelve 404")
    void noExiste() throws Exception {
        mvc.perform(get("/api/books/99"))
                .andExpect(status().isNotFound());
    }
}
