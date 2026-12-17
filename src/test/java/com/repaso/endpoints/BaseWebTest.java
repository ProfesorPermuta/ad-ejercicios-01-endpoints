package com.repaso.endpoints;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

/** Base común de los tests. NO MODIFICAR. */
@SpringBootTest
@AutoConfigureMockMvc
abstract class BaseWebTest {

    @Autowired
    protected MockMvc mvc;

    @Autowired
    private BookStore store;

    /** Tipo de retorno (con genéricos) del método de BookController que lleva esa anotación. */
    protected String tipoDevuelto(Class<? extends java.lang.annotation.Annotation> anotacion) {
        return java.util.Arrays.stream(BookController.class.getDeclaredMethods())
                .filter(m -> m.isAnnotationPresent(anotacion))
                .map(m -> m.getGenericReturnType().getTypeName())
                .collect(java.util.stream.Collectors.joining(" "));
    }

    @BeforeEach
    void resetStore() {
        store.reset();
    }
}
