package model;


public class Cliente extends Pessoa {
    private String CNH;
    private String tipoCNH;
    private String dataNascimento;

    //INCLUSÃO QUERY SQL
    //insert into Cliente values (nome, cpf...)

    public Cliente(String nome, String cpf, String telefone, String endereco, String CNH, String tipoCNH,
            String dataNascimento) {
        super(nome, cpf, telefone, endereco);
        this.CNH = CNH;
        this.tipoCNH = tipoCNH;
        this.dataNascimento = dataNascimento;
    }

    public void setCNH(String CNH) {
        this.CNH = CNH;
    }

    public void setTipoCNH(String tipoCNH) {
        this.tipoCNH = tipoCNH;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getCNH() {
        return CNH;
    }

    public String getTipoCNH() {
        return tipoCNH;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }
}
