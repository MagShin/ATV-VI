public class Pessoa {
    String nome;
    int idade;
    public Pessoa(){}//construtor padrao

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
    public void apresentar(){
        System.out.println("Ola, meu nome é "+nome+"e tenho "+idade+" anos.");
    }
}


