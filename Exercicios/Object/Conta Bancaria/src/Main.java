import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Crie uma classe ContaBancaria com número da conta e saldo.
        // Adicione métodos: depositar (recebe um valor e soma ao saldo), sacar (recebe um valor e subtrai do saldo),
        // e extrato (mostra número da conta e saldo atual).
        // Na main, crie uma conta,
        // faça alguns depósitos e saques,
        // e mostre o extrato depois de cada operação.

        int conta;
        int saldo;
        int depositar;
        int sacar;
        int choice;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o numero da sua conta: ");
        conta = scanner.nextInt();

        System.out.print("Digite o saldo atual da sua conta: ");
        saldo = scanner.nextInt();

        contaBancaria contaBancaria = new contaBancaria(conta, saldo);

        System.out.println("Sua conta foi acessada!!");
        do {
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Ver o extrato");
            System.out.println("4 - Sair");
            System.out.println("O que deseja fazer?");
            choice = scanner.nextInt();

            switch (choice){
                case 1 -> {
                    System.out.print("Digite quanto irá depositar: ");
                    depositar = scanner.nextInt();

                    contaBancaria.depositar(depositar);
                }
                case 2 -> {
                    System.out.print("Digite quanto irá sacar: ");
                    sacar = scanner.nextInt();
                    contaBancaria.sacar(sacar);
                }
                case 3 -> contaBancaria.extrato();
                case 4 -> System.out.println("Você saiu do Banco");
                default -> System.out.println("Essa não é uma opção");
            }

        }while(choice != 4);



        scanner.close();


    }
}
