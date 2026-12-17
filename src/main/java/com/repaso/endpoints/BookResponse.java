package com.repaso.endpoints;

/** Datos de un libro que devuelve la API. La entidad Book nunca sale del controller. */
public record BookResponse(Long id, String title, String author, int year) {}
