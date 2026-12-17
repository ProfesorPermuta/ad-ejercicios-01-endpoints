package com.repaso.endpoints;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

@DisplayName("Ejercicio 4: PUT y DELETE con @PathVariable")
class Ejercicio4Test extends BaseWebTest {

    private static final String CAMBIOS = """
            {"title": "Don Quijote de la Mancha", "author": "Miguel de Cervantes", "year": 1605}
            """;

    @Test
    @DisplayName("PUT /api/books/1 actualiza y devuelve el libro (200)")
    void actualiza() throws Exception {
        mvc.perform(put("/api/books/1").contentType(MediaType.APPLICATION_JSON).content(CAMBIOS))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Don Quijote de la Mancha"));

        mvc.perform(get("/api/books/1"))
                .andExpect(jsonPath("$.author").value("Miguel de Cervantes"));
    }

    @Test
    @DisplayName("El PUT devuelve BookResponse, nunca la entidad Book")
    void noExponeLaEntidad() {
        String tipo = tipoDevuelto(org.springframework.web.bind.annotation.PutMapping.class);
        org.assertj.core.api.Assertions.assertThat(tipo)
                .contains("BookResponse")
                .doesNotContainPattern("\\bBook\\b");
    }

    @Test
    @DisplayName("PUT sobre un id inexistente devuelve 404")
    void actualizaNoExistente() throws Exception {
        mvc.perform(put("/api/books/99").contentType(MediaType.APPLICATION_JSON).content(CAMBIOS))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/books/1 devuelve 204 sin cuerpo y borra el libro")
    void borra() throws Exception {
        mvc.perform(delete("/api/books/1"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        mvc.perform(get("/api/books/1")).andExpect(status().isNotFound());
        mvc.perform(get("/api/books")).andExpect(jsonPath("$.length()").value(3));
    }

    @Test
    @DisplayName("DELETE sobre un id inexistente devuelve 404")
    void borraNoExistente() throws Exception {
        mvc.perform(delete("/api/books/99"))
                .andExpect(status().isNotFound());
    }
}
