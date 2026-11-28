class Conta {
    double saldo;

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }
}

public class EX04 {
    public static void main(String[] args) {
        Conta conta = new Conta();
        conta.saldo = 100.00;
        conta.depositar(250.50);

        System.out.printf("Saldo atual: R$ %.2f%n", conta.saldo);
    }
}