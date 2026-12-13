package dev.study;
import dev.study.application.CatalogService;
import dev.study.domain.Course;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import java.util.UUID;

@Controller
class Pages {
    final CatalogService catalog;
    Pages(CatalogService catalog) { this.catalog=catalog; }

    @GetMapping("/")
    String index(Model model) {
        model.addAttribute("courses",catalog.list(""));
        return "courses";
    }

    @PostMapping("/save")
    String save(@RequestParam(required=false) UUID id, @RequestParam String name,
                @RequestParam String category, @RequestParam(defaultValue="false") boolean active) {
        catalog.save(id==null?UUID.randomUUID():id,new Course(name,category,active));
        return "redirect:/";
    }

    @PostMapping("/remove")
    String remove(@RequestParam UUID id) {
        catalog.delete(id);
        return "redirect:/";
    }
}
