final class Cpf {
    private final String numero;

    public Cpf(String numero) {
        if (numero == null || !numero.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF inválido! Deve conter exatamente 11 dígitos numéricos.");
        }
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }
}

public class EX14 {
    public static void main(String[] args) {
        Cpf cpfValido = new Cpf("12345678901");
        System.out.println("CPF cadastrado: " + cpfValido.getNumero());

        try {
            Cpf cpfInvalido = new Cpf("12345");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
    }
}