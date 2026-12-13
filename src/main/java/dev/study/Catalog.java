package dev.study;

import java.util.*;
import dev.study.domain.Course;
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

    @GetMapping("/courses")
    Map<UUID, Course> list(@RequestParam(defaultValue="") String search) {
        return service.list(search);
    }

    @PostMapping("/courses")
    @ResponseStatus(CREATED)
    UUID create(@RequestBody Course value) {
        return service.create(value);
    }

    @PutMapping("/courses/{id}")
    void edit(@PathVariable UUID id, @RequestBody Course c) {
        service.edit(id, c);
    }

    @DeleteMapping("/courses/{id}")
    void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
