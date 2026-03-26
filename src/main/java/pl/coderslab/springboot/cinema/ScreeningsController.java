package pl.coderslab.springboot.cinema;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.w3c.dom.ls.LSException;

import java.time.LocalDate;
import java.util.List;

@RestController
public class ScreeningsController {

    private final ScreeningsRepository screeningsRepository;

    public ScreeningsController(ScreeningsRepository screeningsRepository) {
        this.screeningsRepository = screeningsRepository;
    }

    // lista filmów granych w kinie w danym dniu
    @GetMapping("/playing")
    public ResponseEntity<List<Movie>> getMoviesPlaying(
            @RequestParam LocalDate date
    ) {
        List<Movie> movies = screeningsRepository.findByDate(date)
                .stream()
                .map(Screenings::getMovie)
                .distinct()
                .toList();

        return ResponseEntity.ok(movies);
    }

    // wszystkie seanse danego filmu
    @GetMapping("/screenings")
    public ResponseEntity<List<Screenings>> getScreeningsByMovie(@RequestParam Long movieId) {
        return ResponseEntity.ok(screeningsRepository.findByMovieId(movieId));
    }


}