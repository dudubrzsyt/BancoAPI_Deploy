package br.com.banco.controller;

import br.com.banco.model.User;
import br.com.banco.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> listar() {
        return service.listarUsers();
    }

    @PostMapping
    public User criarUser(@RequestBody User user) {
        return service.criarUser(user);
    }

    @GetMapping("/{id}")
    public User buscarPorId(@PathVariable Long id) {
        return service.buscarUserPorId(id);
    }

    @PutMapping("/{id}")
    public User atualizarUser(@PathVariable Long id, @RequestBody User user) {
        return service.atualizarUser(id, user);
    }

    @DeleteMapping("/{id}")
    public void deletarUser(@PathVariable Long id) {
        service.deletarUser(id);
    }
}
