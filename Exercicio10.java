package AULA0405;

public class Exercicio10 {
    public static void main(String[] args){
        ContaBancaria p1 = new ContaBancaria();

        p1.setTitular("Kauan");
        p1.setSaldo(500);

        p1.depositar(1000);
        p1.depositar(100);
        p1.sacar(200);

    }
}
