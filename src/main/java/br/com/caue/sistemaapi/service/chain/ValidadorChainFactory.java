package br.com.caue.sistemaapi.service.chain;

public class ValidadorChainFactory {

    public static FuncionarioValidator criarChain() {
        FuncionarioValidator nome = new NomeValidator();
        FuncionarioValidator idade = new IdadeValidator();
        FuncionarioValidator salario = new SalarioValidator();
        FuncionarioValidator cargo = new CargoValidator();

        nome.setProximo(idade)
                .setProximo(salario)
                .setProximo(cargo);

        return nome;
    }
}