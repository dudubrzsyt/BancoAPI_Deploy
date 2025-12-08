package br.com.banco.service;

import br.com.banco.model.Conta;
import br.com.banco.repository.ContaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContaService {

    private final ContaRepository repository;

    public ContaService(ContaRepository repository) {
        this.repository = repository;
    }

    public List<Conta> listarContas() {
        return repository.findAll();
    }

    public Conta criarConta(Conta conta) {
        return repository.save(conta);
    }

    public Conta buscarContaPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));
    }

    public Conta atualizarConta(Long id, Conta dados) {
        Conta conta = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        conta.setNumero(dados.getNumero());
        conta.setAgencia(dados.getAgencia());
        conta.setSaldo(dados.getSaldo());
        conta.setTitular(dados.getTitular());

        return repository.save(conta);
    }

    public void deletarConta(Long id) {
        repository.deleteById(id);
    }

    public Conta atualizarParcial(Long id, Conta conta) {
        return conta;
    }
}
