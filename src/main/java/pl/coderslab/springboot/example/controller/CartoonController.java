package pl.coderslab.springboot.example.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import pl.coderslab.springboot.example.Entity.Cartoon;
import pl.coderslab.springboot.example.repository.CartoonRepository;

import java.util.List;
import java.util.Optional;

//   http://localhost:8080/swagger-ui/index.html#/

@RestController
public class CartoonController {
    private final CartoonRepository cartoonRepository;

    public CartoonController(CartoonRepository cartoonRepository) {
        this.cartoonRepository = cartoonRepository;
    }
//
//    @Operation(summary = "Find Cartoon by ID", description = "Returns a single Cartoon",
//            tags = {"cartoon"})
//
//    @GetMapping("/{id}")
//    public Cartoon findById(@PathVariable long id) {
//        return cartoonRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Cartoon not found"));
//    }

    @Operation(summary = "Find Cartoon by ID", description = "Returns a single Cartoon",
            tags = {"cartoon"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation",
                    content = @Content(schema = @Schema(implementation = Cartoon.class))),
            @ApiResponse(responseCode = "404", description = "Cartoon not found")})
    @GetMapping("/{id}")
    public Cartoon findById(@PathVariable long id, HttpServletResponse response) {
        Optional<Cartoon> byId = cartoonRepository.findById(id);
        if (byId.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return null;
        }
        response.setStatus(HttpServletResponse.SC_OK);
        return byId.get();
    }

    @Operation(summary = "Find All Cartoons", description = "Returns all cartoons",
            tags = {"cartoon"})
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of cartoons")
    })
    @GetMapping("/all")
    public List<Cartoon> findAll(HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_OK);
        return cartoonRepository.findAll();
    }

    @Operation(summary = "Create Cartoon", description = "Create a single Cartoon",
            tags = {"cartoon"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "successful operation")})
    @PostMapping
    public Cartoon create(@RequestBody Cartoon cartoon, HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_CREATED);
        return cartoonRepository.save(cartoon);
    }

    @Operation(summary = "Update Cartoon by ID", description = "Update a single Cartoon",
            tags = {"cartoon"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation",
                    content = @Content(schema = @Schema(implementation = Cartoon.class))),
            @ApiResponse(responseCode = "404", description = "Cartoon not found")})
    @PutMapping("/{id}")
    public Cartoon update(@PathVariable long id, @RequestBody Cartoon cartoon, HttpServletResponse response) {
        Optional<Cartoon> byId = cartoonRepository.findById(id);
        if (byId.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return null;
        }
        Cartoon cartoonExist = byId.get();
        cartoonExist.setName(cartoon.getName());
        cartoonExist.setDescription(cartoon.getDescription());
        response.setStatus(HttpServletResponse.SC_OK);
        return cartoonRepository.save(cartoonExist);
    }

    @Operation(summary = "Delete Cartoon by ID", description = "Delete a single Cartoon",
            tags = {"cartoon"})
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "successful operation",
                    content = @Content(schema = @Schema(implementation = Cartoon.class))),
            @ApiResponse(responseCode = "404", description = "Cartoon not found")})
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id, HttpServletResponse response) {
        if (!cartoonRepository.existsById(id)) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        cartoonRepository.deleteById(id);
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }





}