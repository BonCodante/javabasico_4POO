class Produto {
    String nome;
    double preco;
}

public class EX02 {
    public static void main(String[] args) {
        Produto p1 = new Produto();
        p1.nome = "Teclado";
        p1.preco = 150.00;

        Produto p2 = new Produto();
        p2.nome = "Monitor";
        p2.preco = 890.00;

        Produto p3 = new Produto();
        p3.nome = "Mouse";
        p3.preco = 85.00;

        Produto maisCaro = p1;
        if (p2.preco > maisCaro.preco) {
            maisCaro = p2;
        }
        if (p3.preco > maisCaro.preco) {
            maisCaro = p3;
        }

        System.out.printf("Produto mais caro: %s (R$ %.2f)%n", maisCaro.nome, maisCaro.preco);
    }
}