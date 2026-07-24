package br.com.caue.sistemaapi.service.strategy;

public class BonusStrategyFactory {

    public static BonusStrategy getStrategy(String cargo) {
        return switch (cargo.toUpperCase()) {
            case "ESTAGIARIO" -> new EstagiarioBonusStrategy();
            case "ANALISTA" -> new AnalistaBonusStrategy();
            case "GERENTE" -> new GerenteBonusStrategy();
            case "DIRETOR" -> new DiretorBonusStrategy();
            default -> throw new IllegalArgumentException("Cargo sem estratégia de bônus: " + cargo);
        };
    }
}