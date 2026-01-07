package model.cliente;

public class PessoaJuridica extends Cliente{

    private final String cnpj;


    protected PessoaJuridica(Long id, String nomeCompleto, String cnpj) {
        super(id, nomeCompleto);

        if (cnpj == null || cnpj.isBlank()) {
            throw new IllegalArgumentException("CNPJ é obrigatório");
        }

        this.cnpj = cnpj;
    }

}
