package model.cliente;

import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {

    private final Long id;
    private final String nomeCompleto;
    private List<Conta> contas;

    protected Cliente(Long id, String nomeCompleto) {
        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        this.id = id;
        this.nomeCompleto = nomeCompleto;
        this.contas = new ArrayList<>();
    }

    public Long getId(){
        return id;
    }
    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public List<Conta> getContas(){
        return List.copyOf(contas);
    }

    protected void adicionarConta( Conta conta){
        if( conta == null){
            throw new IllegalArgumentException("Conta inválida");
        }
        this.contas.add(conta);
    }
}
