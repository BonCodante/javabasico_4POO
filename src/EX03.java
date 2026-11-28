class Retangulo {
    double largura;
    double altura;

    public double area() {
        return largura * altura;
    }
}

public class EX03 {
    public static void main(String[] args) {
        Retangulo ret = new Retangulo();
        ret.largura = 5.0;
        ret.altura = 3.0;

        System.out.println("Área do retângulo: " + ret.area());
    }
}