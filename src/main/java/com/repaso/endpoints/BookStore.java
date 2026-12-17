package com.repaso.endpoints;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

/**
 * "Base de datos" en memoria. YA ESTÁ HECHA: no hay que modificarla.
 * Empieza siempre con 4 libros (ids 1 a 4).
 */
@Component
public class BookStore {

    private final List<Book> books = new ArrayList<>();
    private long nextId;

    public BookStore() {
        reset();
    }

    public synchronized void reset() {
        books.clear();
        books.add(new Book(1L, "El Quijote", "Cervantes", 1605));
        books.add(new Book(2L, "La Celestina", "Fernando de Rojas", 1499));
        books.add(new Book(3L, "Don Juan Tenorio", "Zorrilla", 1844));
        books.add(new Book(4L, "Novelas ejemplares", "Cervantes", 1613));
        nextId = 5;
    }

    public synchronized List<Book> findAll() {
        return List.copyOf(books);
    }

    public synchronized Optional<Book> findById(long id) {
        return books.stream().filter(b -> b.id() == id).findFirst();
    }

    public synchronized Book save(BookRequest request) {
        Book book = new Book(nextId++, request.title(), request.author(), request.year());
        books.add(book);
        return book;
    }

    public synchronized Optional<Book> update(long id, BookRequest request) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).id() == id) {
                Book updated = new Book(id, request.title(), request.author(), request.year());
                books.set(i, updated);
                return Optional.of(updated);
            }
        }
        return Optional.empty();
    }

    public synchronized boolean delete(long id) {
        return books.removeIf(b -> b.id() == id);
    }
}
