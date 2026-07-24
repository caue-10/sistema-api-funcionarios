package br.com.caue.sistemaapi.controller;

import br.com.caue.sistemaapi.facade.FuncionarioFacade;
import br.com.caue.sistemaapi.model.Funcionario;
import br.com.caue.sistemaapi.service.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    @Autowired
    private FuncionarioFacade facade;

    // Listar todos
    @GetMapping
    public List<Funcionario> listarFuncionarios() {
        return service.listarFuncionarios();
    }

    // Buscar por matrícula
    @GetMapping("/{matricula}")
    public Optional<Funcionario> buscarFuncionario(@PathVariable Integer matricula) {
        return service.buscarPorMatricula(matricula);
    }

    // Cadastrar
    @PostMapping
    public Funcionario cadastrarFuncionario(@RequestBody Funcionario funcionario) {
        return service.cadastrarFuncionario(funcionario);
    }

    // Atualizar
    @PutMapping("/{matricula}")
    public Funcionario atualizarFuncionario(
            @PathVariable Integer matricula,
            @RequestBody Funcionario funcionario) {

        return service.atualizarFuncionario(matricula, funcionario);
    }

    // Remover
    @DeleteMapping("/{matricula}")
    public void removerFuncionario(@PathVariable Integer matricula) {
        service.removerFuncionario(matricula);
    }

    // Calcular bônus (Strategy)
    @GetMapping("/{matricula}/bonus")
    public Double calcularBonus(@PathVariable Integer matricula) {
        return service.calcularBonus(matricula);
    }

    // Cadastrar usando Builder
    @PostMapping("/builder")
    public Funcionario cadastrarComBuilder(@RequestBody Funcionario funcionario) {
        return service.cadastrarComBuilder(
                funcionario.getMatricula(),
                funcionario.getNome(),
                funcionario.getCargo(),
                funcionario.getSalario(),
                funcionario.getIdade()
        );
    }

    // Contratar (Facade: Builder + Chain + Strategy juntos)
    @PostMapping("/contratar")
    public Funcionario contratarFuncionario(@RequestBody Funcionario funcionario) {
        return facade.contratarFuncionario(
                funcionario.getMatricula(),
                funcionario.getNome(),
                funcionario.getCargo(),
                funcionario.getSalario(),
                funcionario.getIdade()
        );
    }
}