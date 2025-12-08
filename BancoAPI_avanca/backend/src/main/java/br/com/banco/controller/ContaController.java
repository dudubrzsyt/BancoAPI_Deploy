package br.com.banco.controller;

import br.com.banco.model.Conta;
import br.com.banco.service.ContaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final ContaService service;

    public ContaController(ContaService service) {
        this.service = service;
    }

    // GET /contas
    @GetMapping
    public List<Conta> listar() {
        return service.listarContas();
    }

    // HEAD /contas
    @RequestMapping(method = RequestMethod.HEAD)
    public ResponseEntity<Void> headContas() {
        return ResponseEntity.ok().build();
    }

    // OPTIONS /contas
    @RequestMapping(method = RequestMethod.OPTIONS)
    public ResponseEntity<?> optionsContas() {
        return ResponseEntity.ok()
                .header("Allow", "GET,POST,PUT,PATCH,DELETE,OPTIONS,HEAD")
                .build();
    }

    // POST /contas
    @PostMapping
    public Conta criarConta(@RequestBody Conta conta) {
        return service.criarConta(conta);
    }

    // GET /contas/{id}
    @GetMapping("/{id}")
    public Conta buscarPorId(@PathVariable Long id) {
        return service.buscarContaPorId(id);
    }

    // PUT /contas/{id}
    @PutMapping("/{id}")
    public Conta atualizarConta(@PathVariable Long id, @RequestBody Conta conta) {
        return service.atualizarConta(id, conta);
    }

    // PUT /contas (SEM ID — usa ID no JSON)
    @PutMapping
    public Conta atualizarContaSemId(@RequestBody Conta conta) {
        return service.atualizarConta(conta.getId(), conta);
    }

    // PATCH /contas/{id}
    @PatchMapping("/{id}")
    public Conta atualizarParcial(@PathVariable Long id, @RequestBody Conta conta) {
        return service.atualizarParcial(id, conta);
    }

    // PATCH /contas (SEM ID)
    @PatchMapping
    public Conta atualizarParcialSemId(@RequestBody Conta conta) {
        return service.atualizarParcial(conta.getId(), conta);
    }

    // DELETE /contas/{id}
    @DeleteMapping("/{id}")
    public void deletarConta(@PathVariable Long id) {
        service.deletarConta(id);
    }
}
