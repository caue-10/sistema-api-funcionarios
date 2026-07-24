package br.com.caue.sistemaapi.facade;

import br.com.caue.sistemaapi.model.Funcionario;
import br.com.caue.sistemaapi.repository.FuncionarioRepository;
import br.com.caue.sistemaapi.service.builder.FuncionarioBuilder;
import br.com.caue.sistemaapi.service.chain.ValidadorChainFactory;
import br.com.caue.sistemaapi.service.strategy.BonusStrategyFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FuncionarioFacade {

    @Autowired
    private FuncionarioRepository repository;

    // Orquestra: Builder monta -> Chain valida -> salva -> Strategy calcula bônus
    public Funcionario contratarFuncionario(Integer matricula, String nome, String cargo,
                                            Double salario, Integer idade) {

        Funcionario funcionario = new FuncionarioBuilder()
                .comMatricula(matricula)
                .comNome(nome)
                .comCargo(cargo)
                .comSalario(salario)
                .comIdade(idade)
                .build();

        ValidadorChainFactory.criarChain().validar(funcionario);

        Funcionario salvo = repository.save(funcionario);

        Double bonus = BonusStrategyFactory.getStrategy(salvo.getCargo())
                .calcularBonus(salvo);

        System.out.printf("Funcionário %s contratado com bônus inicial de R$ %.2f%n",
                salvo.getNome(), bonus);

        return salvo;
    }
}