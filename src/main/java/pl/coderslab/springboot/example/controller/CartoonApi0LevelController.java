package pl.coderslab.springboot.example.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.coderslab.springboot.example.Entity.Cartoon;
import pl.coderslab.springboot.example.repository.CartoonRepository;

@RestController
public class CartoonApi0LevelController {


    private final CartoonRepository cartoonRepository;

    public CartoonApi0LevelController(CartoonRepository cartoonRepository) {
        this.cartoonRepository = cartoonRepository;
    }

    @GetMapping("/get-cartoon/{id}")
    public Cartoon findById(@PathVariable("id") long id) {
        return cartoonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cartoon not found"));
    }
    @PostMapping("/add-cartoon")
    public Cartoon addStu(Cartoon cartoon) {
        return cartoonRepository.save(cartoon);
    }

    @GetMapping("/delete-student/{id}")
    public void addStdent(@PathVariable("id") Long id) {
        cartoonRepository.deleteById(id);
    }
}