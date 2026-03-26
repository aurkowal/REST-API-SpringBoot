package pl.coderslab.springboot.cinema;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ScreeningsRepository extends JpaRepository<Screenings, Long> {

    List<Screenings> findByDate(LocalDate date);
    List<Screenings> findByMovieId(Long movieId);

}
