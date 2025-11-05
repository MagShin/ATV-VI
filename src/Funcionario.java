public class Funcionario {
    private String nome;
    private double salarioMensal;

    public Funcionario(String nome, double salarioMensal) {
        this.nome = nome;
        this.salarioMensal = salarioMensal;
    }

    public double salarioAnual() {
        return salarioMensal * 12;
    }

    public void aumentarSalario(double percentual) {
        salarioMensal += salarioMensal * (percentual / 100);
    }
}
