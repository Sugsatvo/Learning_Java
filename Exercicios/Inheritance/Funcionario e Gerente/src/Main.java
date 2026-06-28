import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String nome;
        long cpf;
        int salario;
        int senhaDigitada;



        Funcionario[] funcionarios = {
                new Funcionario("Gustavo", 12345678L, 1234567),
                new Funcionario("Porta", 87654321L, 98837),
                new Funcionario("Gaveta", 3463536L, 435634)
        };

        System.out.print("Digite seu nome: ");
        nome = scanner.nextLine();

        System.out.print("Digite seu CPF: ");
        cpf = scanner.nextInt();

        System.out.print("Digite seu salario: ");
        salario = scanner.nextInt();

        System.out.print("Digite a senha para acessar o banco de dados dos funcionarios: ");
        senhaDigitada = scanner.nextInt();

        Gerente gerente = new Gerente(nome, cpf, salario, senhaDigitada);

        while (!gerente.senhaCorreta()) {
            System.out.print("Senha errada, tente novamente: ");
            gerente.senhaDigitada = scanner.nextInt();
        }


        System.out.println("Banco de Dados acessado!!\n");

        gerente.informacoes();
        for (Funcionario funcionario : funcionarios) {
            funcionario.informacoes();
        }

        scanner.close();
    }
}
