public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public Produto(String nome, double preco) {
        this(nome, preco, 0); // Chama o outro construtor com quantidade = 0
    }

    public double calcularValorTotal() {
        return preco * quantidade;
    }
}
