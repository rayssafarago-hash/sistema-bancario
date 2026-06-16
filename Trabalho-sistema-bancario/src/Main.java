//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ContaBancaria cc = new ContaCorrente("Paulo", 1000, 500);
        ContaPoupanca cp = new ContaPoupanca("Edilma", 2000, 0.05);

        cc.depositar(200);
        cc.sacar(1500);

        cp.depositar(500);
        cp.renderJuros();

        ContaBancaria[] contas = {cc, cp};

        for (ContaBancaria conta: contas){
            System.out.println("\n----------------------------");
            System.out.println(conta.extrato());

        }

    }
}
