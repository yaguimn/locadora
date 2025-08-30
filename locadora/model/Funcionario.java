package model;

public class Funcionario extends Pessoa {

    private String cargo;
    private String matricula;
    private Double salario;
    private String dataNascimento;

    public Funcionario(String nome, String cpf, String telefone, String endereco, 
    String cargo, String matricula, Double salario, String dataNascimento){
          super(nome, cpf, telefone, endereco);
        this.cargo = cargo;
        this.matricula = matricula;
        this.salario = salario;
        this.dataNascimento = dataNascimento;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    
}


