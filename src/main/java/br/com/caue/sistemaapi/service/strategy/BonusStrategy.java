package br.com.caue.sistemaapi.service.strategy;

import br.com.caue.sistemaapi.model.Funcionario;

public interface BonusStrategy {
    Double calcularBonus(Funcionario funcionario);
}