package br.com.caue.sistemaapi.service.chain;

import br.com.caue.sistemaapi.model.Funcionario;
import java.util.List;

public class CargoValidator extends FuncionarioValidator {

    private static final List<String> CARGOS_VALIDOS =
            List.of("ESTAGIARIO", "ANALISTA", "GERENTE", "DIRETOR");

    @Override
    protected void verificar(Funcionario funcionario) {
        if (funcionario.getCargo() == null ||
                !CARGOS_VALIDOS.contains(funcionario.getCargo().toUpperCase())) {
            throw new IllegalArgumentException(
                    "Cargo inválido. Use um de: " + CARGOS_VALIDOS);
        }
    }
}