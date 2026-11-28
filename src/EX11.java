class ContaBancaria {
    private double saldo;

    public ContaBancaria(double saldoInicial) {
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        }
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    public double getSaldo() {
        return this.saldo;
    }
}

public class EX11 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(500.0);
        conta.depositar(150.0);
        conta.sacar(200.0);

        System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
    }
}