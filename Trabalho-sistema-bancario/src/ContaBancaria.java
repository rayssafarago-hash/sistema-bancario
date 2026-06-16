class ContaBancaria {
    private String titular;
    protected double saldo;

    public ContaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor){
        if(valor >0){
            saldo+= valor;
        }
    }
    public boolean sacar(double valor){
        if (valor > 0 && saldo>= valor){
            return true;
        }
        return false;
    }
    public String extrato(){
        return "Titular" + titular + "\nSaldo: R$" +saldo;
    }
}
