package model.cliente;

import java.time.LocalDate;
import java.time.Period;

public class PessoaFisica extends Cliente {

    private final String cpf;
    private final LocalDate dataNascimento;

    protected PessoaFisica(Long id, String nomeCompleto, String cpf, LocalDate dataNascimento) {
        super(id, nomeCompleto);

        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("CPF é obrigatório");
        }

        if (dataNascimento == null) {
            throw new IllegalArgumentException("Data de nascimento é obrigatória");
        }

        this.cpf = cpf;
        this.dataNascimento = dataNascimento;

    }

    public int getIdade(){
        return Period.between(this.dataNascimento, LocalDate.now()).getYears();
    }

    public boolean isMaiorDeIdade(){
        return getIdade() >= 18;
    }
}
