// Analista.java
public class Analista extends Funcionario {

    public Analista(String nome, double salario) {
        // Chama o construtor da classe base (Funcionario)
        super(nome, salario, "Analista", "Acesso a Relatórios");
    }

    // Método específico do Analista
    public void analisarRelatorios() {
        System.out.println(getNome() + " está analisando relatórios financeiros.");
    }
    
    // Sobrescreve o método da classe base (polimorfismo)
    @Override
    public void realizarTarefa() {
        System.out.println(getNome() + " está coletando e interpretando dados.");
    }
}