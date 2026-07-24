package br.com.caue.sistemaapi.service.chain;

import br.com.caue.sistemaapi.model.Funcionario;
import br.com.caue.sistemaapi.service.singleton.RegrasEmpresa;

public class IdadeValidator extends FuncionarioValidator {
    @Override
    protected void verificar(Funcionario funcionario) {
        Integer idadeMinima = RegrasEmpresa.getInstance().getIdadeMinima();

        if (funcionario.getIdade() == null || funcionario.getIdade() < idadeMinima) {
            throw new IllegalArgumentException(
                    "Funcionário deve ter no mínimo " + idadeMinima + " anos");
        }
    }
}