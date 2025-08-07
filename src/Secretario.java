// Secretario.java
public class Secretario extends Funcionario {

    public Secretario(String nome, double salario) {
        // Chama o construtor da classe base (Funcionario)
        super(nome, salario, "Secretário", "Acesso a Agenda");
    }

    // Método específico do Secretario
    public void agendarReuniao() {
        System.out.println(getNome() + " está agendando uma reunião importante.");
    }
    
    // Sobrescreve o método da classe base (polimorfismo)
    @Override
    public void realizarTarefa() {
        System.out.println(getNome() + " está organizando a agenda e a comunicação interna.");
    }
}