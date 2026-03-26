package pl.coderslab.springboot.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.coderslab.springboot.example.Entity.Cartoon;

@Repository
public interface CartoonRepository extends JpaRepository<Cartoon, Long> {
}