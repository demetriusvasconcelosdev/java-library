package dev.study.application;

import dev.study.domain.Book;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class CatalogService {
    final Map<UUID,Book> books = new ConcurrentHashMap<>();

    public UUID add(String title) {
        if (title.isBlank()) throw new IllegalArgumentException();
        var id = UUID.randomUUID();
        books.put(id,new Book(title,null));
        return id;
    }

    public Object available() {
        var copy = new HashMap<>(books);
        copy.values().removeIf(b -> b.borrower()!=null);
        return copy;
    }

    public Book lend(UUID id, String borrower) {
        return books.compute(id,(key,b) -> {
            if (b==null) throw new NoSuchElementException();
            if (borrower.isBlank() || b.borrower()!=null) throw new IllegalStateException();
            return new Book(b.title(),borrower);
        });
    }

    public Book giveBack(UUID id) {
        return books.compute(id,(key,b) -> {
            if (b==null || b.borrower()==null) throw new NoSuchElementException();
            return new Book(b.title(),null);
        });
    }
}
