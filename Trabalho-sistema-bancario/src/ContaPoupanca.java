class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public void renderJuros() {
        saldo += saldo * taxaRendimento;
    }

    @Override
    public String extrato() {
        return super.extrato() +
                "\nTaxa de rendimento: " + (taxaRendimento * 100) + "%";
    }
}