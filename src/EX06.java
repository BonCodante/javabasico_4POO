class Aluno {
    double nota1;
    double nota2;

    public double calcularMedia() {
        return (nota1 + nota2) / 2.0;
    }
}

public class EX06 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nota1 = 8.0;
        aluno.nota2 = 7.0;

        System.out.println("Média do aluno: " + aluno.calcularMedia());
    }
}