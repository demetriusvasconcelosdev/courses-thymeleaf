package dev.study;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

@RestController
public class Catalog {
    record Course(String name, String category, boolean active) {}
    final Map<UUID, Course> courses = new ConcurrentHashMap<>();

    @GetMapping("/courses")
    Map<UUID, Course> list(@RequestParam(defaultValue="") String search) {
        var view = new HashMap<>(courses);
        view.values().removeIf(c -> !(c.name()+" "+c.category()).toLowerCase().contains(search.toLowerCase()));
        return view;
    }

    @PostMapping("/courses")
    @ResponseStatus(CREATED)
    UUID create(@RequestBody Course value) {
        var id = UUID.randomUUID();
        save(id, value);
        return id;
    }

    void save(UUID id, Course c) {
        if (c.name()==null || c.name().isBlank() || c.category()==null || c.category().isBlank())
            throw new ResponseStatusException(BAD_REQUEST);
        courses.put(id, c);
    }

    @PutMapping("/courses/{id}")
    void edit(@PathVariable UUID id, @RequestBody Course c) {
        if (!courses.containsKey(id)) throw new ResponseStatusException(NOT_FOUND);
        save(id, c);
    }

    @DeleteMapping("/courses/{id}")
    void delete(@PathVariable UUID id) {
        if (courses.remove(id)==null) throw new ResponseStatusException(NOT_FOUND);
    }
}
