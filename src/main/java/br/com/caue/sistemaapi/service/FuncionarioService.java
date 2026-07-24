package br.com.caue.sistemaapi.service;

import br.com.caue.sistemaapi.model.Funcionario;
import br.com.caue.sistemaapi.repository.FuncionarioRepository;
import br.com.caue.sistemaapi.service.chain.ValidadorChainFactory;
import br.com.caue.sistemaapi.service.strategy.BonusStrategyFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import br.com.caue.sistemaapi.service.builder.FuncionarioBuilder;

import java.util.List;
import java.util.Optional;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    // Listar todos
    public List<Funcionario> listarFuncionarios() {
        return repository.findAll();
    }

    // Buscar por matrícula
    public Optional<Funcionario> buscarPorMatricula(Integer matricula) {
        return repository.findById(matricula);
    }

    // Cadastrar
    public Funcionario cadastrarFuncionario(Funcionario funcionario) {
        ValidadorChainFactory.criarChain().validar(funcionario);
        return repository.save(funcionario);
    }

    // Atualizar funcionário
    public Funcionario atualizarFuncionario(Integer matricula, Funcionario funcionarioAtualizado) {

        Optional<Funcionario> funcionarioExistente = repository.findById(matricula);

        if (funcionarioExistente.isPresent()) {

            Funcionario funcionario = funcionarioExistente.get();

            funcionario.setNome(funcionarioAtualizado.getNome());
            funcionario.setCargo(funcionarioAtualizado.getCargo());
            funcionario.setSalario(funcionarioAtualizado.getSalario());
            funcionario.setIdade(funcionarioAtualizado.getIdade());

            ValidadorChainFactory.criarChain().validar(funcionario);

            return repository.save(funcionario);
        }

        return null;
    }

    // Remover funcionário
    public void removerFuncionario(Integer matricula) {
        repository.deleteById(matricula);
    }

    // Calcular bônus (usa Strategy conforme o cargo)
    public Double calcularBonus(Integer matricula) {
        Funcionario funcionario = repository.findById(matricula)
                .orElseThrow(() -> new IllegalArgumentException("Funcionário não encontrado"));

        return BonusStrategyFactory.getStrategy(funcionario.getCargo())
                .calcularBonus(funcionario);
    }

    // Cadastrar usando Builder
    public Funcionario cadastrarComBuilder(Integer matricula, String nome, String cargo,
                                           Double salario, Integer idade) {

        Funcionario funcionario = new FuncionarioBuilder()
                .comMatricula(matricula)
                .comNome(nome)
                .comCargo(cargo)
                .comSalario(salario)
                .comIdade(idade)
                .build();

        ValidadorChainFactory.criarChain().validar(funcionario);
        return repository.save(funcionario);
    }
}