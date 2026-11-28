enum Prioridade {
    BAIXA(48),
    MEDIA(24),
    ALTA(4);

    private final int slaHoras;

    Prioridade(int slaHoras) {
        this.slaHoras = slaHoras;
    }

    public int getSlaHoras() {
        return slaHoras;
    }
}
public class EX17 {
    public static void main(String[] args) {
        for (Prioridade p : Prioridade.values()) {
            System.out.println("Prioridade: " + p + " | SLA: " + p.getSlaHoras() + " horas");
        }
    }
}