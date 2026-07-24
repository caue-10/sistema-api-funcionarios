package br.com.caue.sistemaapi.service.strategy;

import br.com.caue.sistemaapi.model.Funcionario;

public class EstagiarioBonusStrategy implements BonusStrategy {
    @Override
    public Double calcularBonus(Funcionario funcionario) {
        return funcionario.getSalario() * 0.05; // 5%
    }
}