public class ContaBancaria {
    private double saldo;
    private String nomeCorrentista;

    public void depositar(double valor) {
        saldo += valor;
    }

    public double retornarSaldo() {
        return saldo;
    }
}