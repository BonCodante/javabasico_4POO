class Lampada {
    boolean ligada;

    public void ligar() {
        ligada = true;
    }

    public void desligar() {
        ligada = false;
    }
}

public class EX05 {
    public static void main(String[] args) {
        Lampada lampada = new Lampada();
        lampada.ligar();
        System.out.println("Está ligada? " + lampada.ligada);

        lampada.desligar();
        System.out.println("Está ligada? " + lampada.ligada);
    }
}