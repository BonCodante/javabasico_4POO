class Curso {
    String nome;
    int cargaHoraria;

    public Curso(String nomeCurso, int horas) {
        nome = nomeCurso;
        cargaHoraria = horas;
    }
}

public class EX08 {
    public static void main(String[] args) {
        Curso curso = new Curso("Java Básico", 40);
        System.out.println("Curso: " + curso.nome + " | Carga horária: " + curso.cargaHoraria + "h");
    }
}