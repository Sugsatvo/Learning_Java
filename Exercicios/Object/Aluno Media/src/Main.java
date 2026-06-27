import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Crie uma classe Aluno com nome, matrícula, duas notas de prova e uma nota de trabalho.
        // Adicione um método media que calcula a média final (cada prova tem peso 2,5 e o trabalho tem peso 2, total de peso 7)
        //  e um método situacao que retorna se o aluno está aprovado ou reprovado.
        //   Na main, crie 3 alunos diferentes e mostre nome, média e situação de cada um.

        String[] alunos = new String[3];
        int[] matricula = new int[3];
        double[] notaprova1 = new double[3];
        double[] notaprova2 = new double[3];
        double[] notaTrabalho = new double[3];
        int escolha;
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < alunos.length; i++){
            System.out.printf("\nDigite o nome do %d° aluno: ", i + 1);
            alunos[i] = scanner.nextLine();
            System.out.printf("Digite a matricula do %s: ", alunos[i]);
            matricula[i] = scanner.nextInt();
            System.out.print("Digite a nota da 1° prova dele: ");
            notaprova1[i] = scanner.nextInt();
            System.out.print("Digite a nota da 2° prova dele: ");
            notaprova2[i] = scanner.nextInt();
            System.out.print("Digite a nota do trabalho dele: ");
            notaTrabalho[i] = scanner.nextInt();
        }

        Aluno aluno1 = new Aluno(alunos[0], matricula[0], notaprova1[0], notaprova2[0], notaTrabalho[0]);
        Aluno aluno2 = new Aluno(alunos[1], matricula[1], notaprova1[1] ,notaprova2[1], notaTrabalho[1]);
        Aluno aluno3 = new Aluno(alunos[2], matricula[2], notaprova1[2], notaprova2[2], notaTrabalho[2]);

        do {
            System.out.print("\nDigite o numero do aluno para acessar suas informações (1, 2, 3), \nSe deseja sair do programa digite 4: ");
            escolha = scanner.nextInt();

            switch (escolha){
                case 1 -> {
                    System.out.printf("Aluno: %s. Matricula: %d ", aluno1.nome, aluno1.matricula);
                    System.out.printf("\nSua media final foi de %.2f", aluno1.mediaFinal());
                    if (aluno1.passouOuNao()){
                        System.out.println("\nCom essa media ele foi aprovado");
                    }
                    else{
                        System.out.println("\nCom essa media ele foi reprovado");
                    }
                }
                case 2 -> {
                    System.out.printf("Aluno: %s. Matricula: %d ", aluno2.nome, aluno2.matricula);
                    System.out.printf("\nSua media final foi de %.2f", aluno2.mediaFinal());
                    if (aluno2.passouOuNao()){
                        System.out.println("\nCom essa media ele foi aprovado");
                    }
                    else{
                        System.out.println("\nCom essa media ele foi reprovado");
                    }
                }
                case 3 -> {
                    System.out.printf("Aluno: %s. Matricula: %d ", aluno3.nome, aluno3.matricula);
                    System.out.printf("\nSua media final foi de %.2f", aluno3.mediaFinal());
                    if (aluno3.passouOuNao()){
                        System.out.println("\nCom essa media ele foi aprovado");
                    }
                    else{
                        System.out.println("\nCom essa media ele foi reprovado");
                    }
                }
                case 4 -> System.out.println("\nVocê saiu do programa");
                default -> System.out.println("\nEssa não é uma opção");
            }
        }while(escolha != 4);



        scanner.close();
    }
}
