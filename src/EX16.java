import java.util.Objects;

class Usuario {
    private int id;
    private String nome;

    public Usuario(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return id == usuario.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

public class EX16 {
    public static void main(String[] args) {
        Usuario u1 = new Usuario(1, "Guilherme");
        Usuario u2 = new Usuario(1, "Guilherme Santos");
        Usuario u3 = new Usuario(2, "Carlos");

        System.out.println("u1 é igual a u2 (mesmo ID)? " + u1.equals(u2));
        System.out.println("u1 é igual a u3 (IDs diferentes)? " + u1.equals(u3));
    }
}