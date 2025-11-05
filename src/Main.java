public class Main {
    public static void main(String[] args){
        Pessoa p1  = new Pessoa( "João", 25);

        Carro carro = new Carro("Toyota", "Corolla", 2020);
        System.out.println("=== Carro ===");
        carro.exibirInformacoes();

        Produto produto1 = new Produto("Caneta", 2.5, 10);
        Produto produto2 = new Produto("Caderno", 15.0); // quantidade padrão = 0
        System.out.println("\n=== Produto ===");
        System.out.println("Valor total produto1: R$ " + produto1.calcularValorTotal());
        System.out.println("Valor total produto2: R$ " + produto2.calcularValorTotal());

        Aluno aluno1 = new Aluno("João");
        Aluno aluno2 = new Aluno("Maria", 8.5, 9.0);
        System.out.println("\n=== Aluno ===");
        System.out.println("Média aluno1: " + aluno1.media());
        System.out.println("Média aluno2: " + aluno2.media());

        Funcionario funcionario = new Funcionario("Carlos", 3000.0);
        System.out.println("\n=== Funcionário ===");
        System.out.println("Salário anual: R$ " + funcionario.salarioAnual());
        funcionario.aumentarSalario(10); // aumento de 10%
        System.out.println("Salário após aumento: R$ " + funcionario.salarioAnual());

        ContaBancaria conta1 = new ContaBancaria("12345");
        ContaBancaria conta2 = new ContaBancaria("67890", 500.0);
        System.out.println("\n=== Conta Bancária ===");
        conta1.depositar(200.0);
        conta1.sacar(50.0);
        conta1.exibirSaldo();

        conta2.sacar(600.0); // saldo insuficiente
        conta2.depositar(100.0);
        conta2.exibirSaldo();
    }
}
