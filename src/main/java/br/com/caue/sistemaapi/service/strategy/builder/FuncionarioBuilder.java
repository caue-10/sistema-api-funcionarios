package br.com.caue.sistemaapi.service.builder;

import br.com.caue.sistemaapi.model.Funcionario;

public class FuncionarioBuilder {

    private Integer matricula;
    private String nome;
    private String cargo;
    private Double salario;
    private Integer idade;

    public FuncionarioBuilder comMatricula(Integer matricula) {
        this.matricula = matricula;
        return this;
    }

    public FuncionarioBuilder comNome(String nome) {
        this.nome = nome;
        return this;
    }

    public FuncionarioBuilder comCargo(String cargo) {
        this.cargo = cargo;
        return this;
    }

    public FuncionarioBuilder comSalario(Double salario) {
        this.salario = salario;
        return this;
    }

    public FuncionarioBuilder comIdade(Integer idade) {
        this.idade = idade;
        return this;
    }

    public Funcionario build() {
        return new Funcionario(matricula, nome, cargo, salario, idade);
    }
}