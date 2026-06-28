import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String nome;
        long CPF;
        int salario;

        Gerente funcionario = new Gerente();

        Funcionario funcionario1 = new Funcionario("Gustavo", 12345678, 1234567);
        Funcionario funcionario2 = new Funcionario("Porta", 87654321, 98837);
        Funcionario funcionario3 = new Funcionario("Gaveta", 3463536, 435634);

        System.out.print("Digite seu nome: ");
        funcionario.nome = scanner.nextLine();

        System.out.print("Digite seu CPF: ");
        funcionario.CPF = scanner.nextInt();

        System.out.print("Digite seu salario: ");
        funcionario.salario = scanner.nextInt();

        do {

            System.out.print("Digite a senha para acessar o banco de dados dos funcionarios: ");
            funcionario.senhaDigitada = scanner.nextInt();

            if (!funcionario.senhaCorreta()){
                System.out.println("Senha errada, tente novamente");
            }
        }while(!funcionario.senhaCorreta());

        System.out.println("Banco de Dados acessado!!\n");

        funcionario.informacoes();
        funcionario1.informacoes();
        funcionario2.informacoes();
        funcionario3.informacoes();

        scanner.close();
    }
}
