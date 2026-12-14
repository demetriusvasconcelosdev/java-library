package dev.study;

import java.util.*;
import dev.study.domain.Book;
import dev.study.application.CatalogService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

@RestController
public class Catalog {
    private final CatalogService service;
    public Catalog(CatalogService service) { this.service = service; }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(BAD_REQUEST)
    void invalid() {}

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(NOT_FOUND)
    void missing() {}

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(CONFLICT)
    void conflict() {}

    @PostMapping("/books")
    UUID add(@RequestParam String title) {
        return service.add(title);
    }

    @GetMapping("/books")
    Object available() {
        return service.available();
    }

    @PostMapping("/books/{id}/loan")
    Book lend(@PathVariable UUID id, @RequestParam String borrower) {
        return service.lend(id, borrower);
    }

    @DeleteMapping("/books/{id}/loan")
    Book giveBack(@PathVariable UUID id) {
        return service.giveBack(id);
    }
}
