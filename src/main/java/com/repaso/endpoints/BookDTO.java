package com.repaso.endpoints;

/** Datos que envía el cliente al crear o actualizar un libro. */
public record BookDTO(String title, String author, int year) {}
