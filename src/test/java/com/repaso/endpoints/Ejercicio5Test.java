package com.repaso.endpoints;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 5: @RequestHeader")
class Ejercicio5Test extends BaseWebTest {

    @Test
    @DisplayName("GET /api/greeting con X-Reader: Ana devuelve {\"message\": \"Hola, Ana\"}")
    void saluda() throws Exception {
        mvc.perform(get("/api/greeting").header("X-Reader", "Ana"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hola, Ana"));
    }

    @Test
    @DisplayName("Sin la cabecera X-Reader responde 400 (es obligatoria)")
    void sinCabecera() throws Exception {
        mvc.perform(get("/api/greeting"))
                .andExpect(status().isBadRequest());
    }
}
