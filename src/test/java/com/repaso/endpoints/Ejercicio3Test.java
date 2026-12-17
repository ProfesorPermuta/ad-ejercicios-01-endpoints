package com.repaso.endpoints;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

@DisplayName("Ejercicio 3: POST con @RequestBody")
class Ejercicio3Test extends BaseWebTest {

    private static final String NUEVO = """
            {"title": "Fortunata y Jacinta", "author": "Galdós", "year": 1887}
            """;

    @Test
    @DisplayName("POST /api/books responde 201 Created con el libro y su id")
    void crea() throws Exception {
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(NUEVO))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(5))
                .andExpect(jsonPath("$.title").value("Fortunata y Jacinta"))
                .andExpect(jsonPath("$.year").value(1887));
    }

    @Test
    @DisplayName("El POST devuelve BookResponse, nunca la entidad Book")
    void noExponeLaEntidad() {
        String tipo = tipoDevuelto(org.springframework.web.bind.annotation.PostMapping.class);
        org.assertj.core.api.Assertions.assertThat(tipo)
                .contains("BookResponse")
                .doesNotContainPattern("\\bBook\\b");
    }

    @Test
    @DisplayName("Tras el POST el libro aparece en el listado")
    void apareceEnLaLista() throws Exception {
        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(NUEVO));

        mvc.perform(get("/api/books"))
                .andExpect(jsonPath("$.length()").value(5));
        mvc.perform(get("/api/books/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.author").value("Galdós"));
    }
}
