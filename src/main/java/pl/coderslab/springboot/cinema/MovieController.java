package pl.coderslab.springboot.cinema;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MovieController {

    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    // wyszukaj filmy po id gatunku
    @GetMapping("/by-genre")
    public ResponseEntity<List<Movie>> getMoviesByGenre(@RequestParam Long genreId) {
        return ResponseEntity.ok(movieRepository.findDistinctByGenresId(genreId));
    }


    // wyszukuje filmy po id rezysera
    @GetMapping("/by-director")
    public ResponseEntity<List<Movie>> getMoviesByDirector(@RequestParam Long directorId) {
        return ResponseEntity.ok(movieRepository.findAllByDirectorId(directorId));
    }

}
