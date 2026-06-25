public class contaBancaria {
    int conta;
    int saldo;

    contaBancaria(int conta, int saldo){
        this.conta = conta;
        this.saldo = saldo;
    }
    void depositar(int depositar){
        if (depositar < 0){
            System.out.println("Você não pode depositar numeros negativos");
        }
        else {
            saldo += depositar;
            System.out.println("Seu saldo atual após o deposito é " + saldo);
        }
    }
    void sacar(int sacar){
        if (sacar > saldo){
            System.out.println("Você não tem o saldo necessario para efetuar esse saque");
        } else if (sacar < 0) {
            System.out.println("Você não pode sacar numeros negativos");
        } else {
            saldo -= sacar;
            System.out.println("Seu saldo atual após o saque é " + saldo);
        }
    }
    void extrato(){
        System.out.println("A sua conta é " + conta);
        System.out.println("E o saldo dela é de " + saldo);
    }
}
