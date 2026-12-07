package atividade16;
public abstract class Funcionario {
    private String nome;
    private String cpf;
    private String dataNascimento;

    public Funcionario(String nome, String cpf, String dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public abstract double calcularSalario();

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getDataNascimento() {
        return dataNascimento;
    }
    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    public String toString() {
        return "Nome: " + nome + " | CPF: " + cpf + " | Nascimento: " + dataNascimento;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Funcionario outro = (Funcionario) obj;
        return this.cpf.equals(outro.cpf);
    }

    public int hashCode() {
        return cpf.hashCode();
    }
}