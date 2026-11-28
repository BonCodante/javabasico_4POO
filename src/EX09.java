class Celular {
    String marca;
    String modelo;

    public Celular(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }
}

public class EX09 {
    public static void main(String[] args) {
        Celular celular = new Celular("Samsung", "Galaxy S24");
        System.out.println("Celular: " + celular.marca + " " + celular.modelo);
    }
}