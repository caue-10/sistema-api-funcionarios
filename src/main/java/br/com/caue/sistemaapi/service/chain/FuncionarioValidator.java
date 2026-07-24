package br.com.caue.sistemaapi.service.chain;

import br.com.caue.sistemaapi.model.Funcionario;

public abstract class FuncionarioValidator {

    private FuncionarioValidator proximo;

    public FuncionarioValidator setProximo(FuncionarioValidator proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public void validar(Funcionario funcionario) {
        verificar(funcionario);
        if (proximo != null) {
            proximo.validar(funcionario);
        }
    }

    protected abstract void verificar(Funcionario funcionario);
}