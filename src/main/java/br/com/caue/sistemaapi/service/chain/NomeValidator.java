package br.com.caue.sistemaapi.service.chain;

import br.com.caue.sistemaapi.model.Funcionario;

public class NomeValidator extends FuncionarioValidator {
    @Override
    protected void verificar(Funcionario funcionario) {
        if (funcionario.getNome() == null || funcionario.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do funcionário é obrigatório");
        }
    }
}