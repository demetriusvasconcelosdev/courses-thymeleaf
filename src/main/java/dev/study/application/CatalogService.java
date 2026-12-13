package dev.study.application;

import dev.study.domain.Course;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class CatalogService {
    final Map<UUID, Course> courses = new ConcurrentHashMap<>();

    public Map<UUID, Course> list(String search) {
        var view = new HashMap<>(courses);
        view.values().removeIf(c -> !(c.name()+" "+c.category()).toLowerCase().contains(search.toLowerCase()));
        return view;
    }

    public UUID create(Course value) {
        var id = UUID.randomUUID();
        save(id, value);
        return id;
    }

    public void save(UUID id, Course c) {
        if (c.name()==null || c.name().isBlank() || c.category()==null || c.category().isBlank())
            throw new IllegalArgumentException();
        courses.put(id, c);
    }

    public void edit(UUID id, Course c) {
        if (!courses.containsKey(id)) throw new NoSuchElementException();
        save(id, c);
    }

    public void delete(UUID id) {
        if (courses.remove(id)==null) throw new NoSuchElementException();
    }
}
