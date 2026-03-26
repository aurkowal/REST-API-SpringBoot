package pl.coderslab.springboot.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.coderslab.springboot.example.Entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
