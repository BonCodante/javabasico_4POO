class Cliente {
    private String nome;
    private String email;

    public Cliente(String nome) {
        this.nome = nome;
        this.email = "Não informado";
    }

    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public void exibirDados() {
        System.out.println("Cliente: " + nome + " | E-mail: " + email);
    }
}

public class EX13 {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Lucas");
        Cliente c2 = new Cliente("Beatriz", "beatriz@email.com");

        c1.exibirDados();
        c2.exibirDados();
    }
}