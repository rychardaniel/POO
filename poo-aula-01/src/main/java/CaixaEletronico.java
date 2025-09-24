public class CaixaEletronico {
    public static void main(String[] args) {
        System.out.println("Caixa Eletronico");

        var itau = new ContaBancaria();
        itau.depositar(1000);

        System.out.println("Saldo atual: " + itau.retornarSaldo());

        var sicredi = new ContaBancaria();
        sicredi.depositar(500);

        System.out.println("Saldo atual: " + sicredi.retornarSaldo());
    }
}