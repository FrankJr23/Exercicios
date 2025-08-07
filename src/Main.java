// Main.java
public class Main {
    public static void main(String[] args) {
        // Criando objetos de diferentes classes
        Funcionario gerente = new Gerente("João", 8500.00);
        Funcionario analista = new Analista("Maria", 5200.00);
        Funcionario secretario = new Secretario("Pedro", 3800.00);

        System.out.println("--- Demonstração de Herança ---");
        gerente.exibirInformacoes();
        System.out.println("---------------------------------");
        analista.exibirInformacoes();
        System.out.println("---------------------------------");
        secretario.exibirInformacoes();
        System.out.println("---------------------------------");

        System.out.println("\n--- Demonstração de Polimorfismo ---");
        
        // Polimorfismo em ação:
        // A mesma chamada de método 'realizarTarefa()' tem comportamentos diferentes
        // dependendo do tipo real do objeto.
        gerente.realizarTarefa();
        analista.realizarTarefa();
        secretario.realizarTarefa();
        
        System.out.println("---------------------------------");
        
        // Outro exemplo de polimorfismo:
        // Podemos armazenar diferentes tipos de funcionários em um array de 'Funcionario'
        Funcionario[] equipe = new Funcionario[3];
        equipe[0] = new Gerente("Ana", 9000.00);
        equipe[1] = new Analista("Carlos", 5500.00);
        equipe[2] = new Secretario("Lucia", 4000.00);

        System.out.println("--- Tarefas da Equipe ---");
        for (Funcionario f : equipe) {
            f.realizarTarefa();
        }
    }
}