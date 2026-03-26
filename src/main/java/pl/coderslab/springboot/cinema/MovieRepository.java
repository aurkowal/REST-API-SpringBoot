package pl.coderslab.springboot.cinema;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findDistinctByGenresId(Long genreId);
    List<Movie> findAllByDirectorId(Long directorId);

}
