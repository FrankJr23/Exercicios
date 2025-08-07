// Gerente.java
public class Gerente extends Funcionario {

    public Gerente(String nome, double salario) {
        // Chama o construtor da classe base (Funcionario)
        super(nome, salario, "Gerente", "Acesso Total");
    }

    // Método específico do Gerente
    public void gerenciarEquipe() {
        System.out.println(getNome() + " está gerenciando a equipe.");
    }
    
    // Sobrescreve o método da classe base (polimorfismo)
    @Override
    public void realizarTarefa() {
        System.out.println(getNome() + " está planejando estratégias e definindo metas.");
    }
}