class Livro {
    String titulo;
    boolean disponivel = true;

    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Livro '" + titulo + "' emprestado com sucesso.");
        } else {
            System.out.println("Livro '" + titulo + "' já está emprestado.");
        }
    }

    public void devolver() {
        disponivel = true;
        System.out.println("Livro '" + titulo + "' devolvido.");
    }
}

public class EX07 {
    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.titulo = "Clean Code";

        livro.emprestar();
        livro.emprestar();
        livro.devolver();
        System.out.println("Disponível agora? " + livro.disponivel);
    }
}