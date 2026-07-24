package br.com.caue.sistemaapi.service.singleton;

public class RegrasEmpresa {

    private static RegrasEmpresa instance;

    private final Integer idadeMinima;
    private final Double salarioMinimo;

    // construtor privado: ninguém cria com "new" de fora
    private RegrasEmpresa() {
        this.idadeMinima = 18;
        this.salarioMinimo = 0.01;
    }

    public static synchronized RegrasEmpresa getInstance() {
        if (instance == null) {
            instance = new RegrasEmpresa();
        }
        return instance;
    }

    public Integer getIdadeMinima() {
        return idadeMinima;
    }

    public Double getSalarioMinimo() {
        return salarioMinimo;
    }
}