package AULA0405;

public class ContaBancaria {
    private String titular;
    private float saldo;
    private boolean ativa;



    public ContaBancaria(){
        ativa = true;
    }
    public ContaBancaria(String titular, float saldo){
        this.titular = titular;
        this.saldo = saldo;
    }
    public void setTitular(String titular){
        this.titular = titular;
    }
    public String getTitular(){
        return this.titular;
    }
    public void setSaldo(float saldo){
        this.saldo = saldo;
    }
    public double getSaldo(){
        return this.saldo;
    }
    public void depositar(float dep){
        if(ativa){
            saldo = saldo + dep;
            System.out.println("Depósito realizado! Saldo atual: " + saldo);
        } else {
            System.out.println("Depósito não pode ser realizado! Conta inativa.");
        }
    }
    public void sacar(float sac){
        if(saldo > 0 && saldo > sac) {
            saldo = saldo - sac;
            System.out.println("O saque foi realizado! Saldo atual: " + saldo);

        }if(sac > saldo){
            System.out.println("O saque não pode ser realizado! Conta sem saldo.");

        }if(ativa == false) {
            System.out.println("O saque não pode ser realizado! Conta inativa.");
        }
    }

}
