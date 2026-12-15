package com.repaso.endpoints;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 2: filtros con @RequestParam")
class Ejercicio2Test extends BaseWebTest {

    @Test
    @DisplayName("?author=cervantes filtra sin distinguir mayúsculas")
    void filtraPorAutor() throws Exception {
        mvc.perform(get("/api/books").param("author", "cervantes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].author").value("Cervantes"));
    }

    @Test
    @DisplayName("?author= busca por 'contiene' (rojas -> Fernando de Rojas)")
    void autorContiene() throws Exception {
        mvc.perform(get("/api/books").param("author", "ROJAS"))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("La Celestina"));
    }

    @Test
    @DisplayName("?author=zzz devuelve lista vacía (200, no 404)")
    void sinResultados() throws Exception {
        mvc.perform(get("/api/books").param("author", "zzz"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    @DisplayName("?limit=2 devuelve como máximo 2 libros")
    void limite() throws Exception {
        mvc.perform(get("/api/books").param("limit", "2"))
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @DisplayName("Sin limit, el valor por defecto es 10")
    void limitePorDefecto() throws Exception {
        mvc.perform(get("/api/books"))
                .andExpect(jsonPath("$.length()").value(4));
    }

    @Test
    @DisplayName("author y limit se pueden combinar")
    void combinados() throws Exception {
        mvc.perform(get("/api/books").param("author", "cervantes").param("limit", "1"))
                .andExpect(jsonPath("$.length()").value(1));
    }
}
