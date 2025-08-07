// Funcionario.java
public class Funcionario {
    private String nome;
    private double salario;
    private String cargo;
    private String nivelAcesso;

    public Funcionario(String nome, double salario, String cargo, String nivelAcesso) {
        this.nome = nome;
        this.salario = salario;
        this.cargo = cargo;
        this.nivelAcesso = nivelAcesso;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: R$" + salario);
        System.out.println("Nível de Acesso: " + nivelAcesso);
    }
    
    // Método para ser sobrescrito
    public void realizarTarefa() {
        System.out.println(nome + " está realizando uma tarefa genérica.");
    }

    // Getters para os atributos
    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }
}