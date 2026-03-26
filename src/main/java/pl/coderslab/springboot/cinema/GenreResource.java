package pl.coderslab.springboot.cinema;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.coderslab.springboot.utils.ResourceNotFoundException;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
public class GenreResource {

    private final GenreRepository genreRepository;

    public GenreResource(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    @GetMapping
    public ResponseEntity<List<Genre>> getAllGenres() {
        return ResponseEntity.ok(genreRepository.findAllByEnabled("true"));
//        return genreRepository.findAll();
    }
    @GetMapping("{id}")
    public Genre find(@PathVariable Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format("Resource with %d not found", id), "G_1"));
    }

    @PostMapping("/s1")
    public ResponseEntity<String> statusWithResponseEntity9() {
        throw  new RuntimeException("some exception");
    }



}