class ProdutoValidado {
    private String nome;
    private double preco;

    public ProdutoValidado(String nome, double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}

public class EX12 {
    public static void main(String[] args) {
        ProdutoValidado p1 = new ProdutoValidado("Notebook", 3500.00);
        System.out.println(p1.getNome() + " - R$ " + p1.getPreco());

        try {
            ProdutoValidado p2 = new ProdutoValidado("Cabo HDMI", -25.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
    }
}