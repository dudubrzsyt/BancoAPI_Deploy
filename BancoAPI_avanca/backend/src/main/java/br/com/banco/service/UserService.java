package br.com.banco.service;

import br.com.banco.model.User;
import br.com.banco.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> listarUsers() {
        return repo.findAll();
    }

    public User criarUser(User user) {
        return repo.save(user);
    }

    public User buscarUserPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public User atualizarUser(Long id, User dados) {
        User user = repo.findById(id).orElse(null);
        if (user == null) return null;

        user.setNome(dados.getNome());
        user.setEmail(dados.getEmail());
        user.setSenha(dados.getSenha());

        return repo.save(user);
    }

    public void deletarUser(Long id) {
        repo.deleteById(id);
    }
}
