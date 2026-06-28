import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String nome;
        long CPF;
        int salario;

        Funcionario funcionario1 = new Funcionario("Gustavo", 12345678, 1234567);
        Funcionario funcionario2 = new Funcionario("Porta", 87654321, 98837);
        Funcionario funcionario3 = new Funcionario("Gaveta", 3463536, 435634);

        System.out.print("Digite seu nome: ");
        nome = scanner.next();

        System.out.print("Digite seu CPF: ");
        CPF = scanner.nextLong();

        System.out.print("Digite seu salario: ");
        salario = scanner.nextInt();

        Funcionario funcionario = new Funcionario(nome, CPF, salario);

        Gerente gerente = new Gerente();

        do {
            System.out.print("Digite a senha para acessar o banco de dados dos funcionarios: ");
            gerente.senhaDigitada = scanner.nextInt();
            if (!gerente.senhaCorreta()){
                System.out.println("Senha errada, tente novamente");
            }
        }while(!gerente.senhaCorreta());

        System.out.println("Banco de Dados acessado!!\n");

        funcionario.informacoes();
        funcionario1.informacoes();
        funcionario2.informacoes();
        funcionario3.informacoes();

        scanner.close();
    }
}
