package model.cliente;

public abstract class Cliente {

    private final String nomeCompleto;

    protected Cliente(String nomeCompleto) {
        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        this.nomeCompleto = nomeCompleto;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }
}
