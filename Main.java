public class Main {

    public static void main(String[] args) {
        Cliente iury = new Cliente();
        iury.setNome("Iury Rodrigues");

        Conta cc = new ContaCorrente(iury);
        Conta poupanca = new ContaPoupanca(iury);

        cc.depositar(100);
        cc.transferir(50, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();
    }
}
