package dev.study;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

@RestController
public class Catalog {
    record Book(String title, String borrower) {}
    final Map<UUID,Book> books = new ConcurrentHashMap<>();

    @PostMapping("/books")
    UUID add(@RequestParam String title) {
        if (title.isBlank()) throw new ResponseStatusException(BAD_REQUEST);
        var id = UUID.randomUUID();
        books.put(id,new Book(title,null));
        return id;
    }

    @GetMapping("/books")
    Object available() {
        var copy = new HashMap<>(books);
        copy.values().removeIf(b -> b.borrower()!=null);
        return copy;
    }

    @PostMapping("/books/{id}/loan")
    Book lend(@PathVariable UUID id, @RequestParam String borrower) {
        return books.compute(id,(key,b) -> {
            if (b==null) throw new ResponseStatusException(NOT_FOUND);
            if (borrower.isBlank() || b.borrower()!=null) throw new ResponseStatusException(CONFLICT);
            return new Book(b.title(),borrower);
        });
    }

    @DeleteMapping("/books/{id}/loan")
    Book giveBack(@PathVariable UUID id) {
        return books.compute(id,(key,b) -> {
            if (b==null || b.borrower()==null) throw new ResponseStatusException(NOT_FOUND);
            return new Book(b.title(),null);
        });
    }
}
