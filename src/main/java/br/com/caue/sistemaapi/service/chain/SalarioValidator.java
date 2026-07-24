package br.com.caue.sistemaapi.service.chain;

import br.com.caue.sistemaapi.model.Funcionario;
import br.com.caue.sistemaapi.service.singleton.RegrasEmpresa;

public class SalarioValidator extends FuncionarioValidator {
    @Override
    protected void verificar(Funcionario funcionario) {
        Double salarioMinimo = RegrasEmpresa.getInstance().getSalarioMinimo();

        if (funcionario.getSalario() == null || funcionario.getSalario() < salarioMinimo) {
            throw new IllegalArgumentException("Salário deve ser maior que zero");
        }
    }
}