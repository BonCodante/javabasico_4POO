enum Turno {
    MANHA,
    TARDE,
    NOITE
}

public class EX10 {
    public static void main(String[] args) {
        for (Turno turno : Turno.values()) {
            System.out.println(turno);
        }
    }
}