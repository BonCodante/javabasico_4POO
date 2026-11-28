class Pessoa{
    String nome;
    int idade;
}

public class EX01 {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        p1.nome = "Guilherme";
        p1.idade = 26;

        Pessoa p2 = new Pessoa();
        p2.nome = "Mariana";
        p2.idade = 24;

        System.out.println("Pessoa 1: " + p1.nome + " - " + p1.idade + " anos");
        System.out.println("Pessoa 2: " + p2.nome + " - " + p2.idade + " anos");
    }

}
