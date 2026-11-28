class ProdutoCatalogo {
    private int codigo;
    private String nome;
    private double preco;

    public ProdutoCatalogo(int codigo, String nome, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public String toString() {
        return String.format("Produto [código=%d, nome='%s', preço=R$ %.2f]", codigo, nome, preco);
    }
}

public class EX15 {
    public static void main(String[] args) {
        ProdutoCatalogo prod = new ProdutoCatalogo(101, "Cadeira Gamer", 1199.90);
        System.out.println(prod);
    }
}