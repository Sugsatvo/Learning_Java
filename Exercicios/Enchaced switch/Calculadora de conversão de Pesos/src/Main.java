import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        double valorConvertido;

        System.out.println("Bem-vindo a Calculadora de conversão de pesos");
        System.out.println("Opção 1a: converter Kilograma para grama| Opção 1b: converter Kilograma para libras| Opção 1c: converter Kilograma para onças\n");//kg to g, kg to lb, kg to oz

        System.out.println("Opção 2a: converter Gramas para kilograma Opção 2b: converter Gramas para libras| Opção 2c: converter Gramas para onças\n"); //g to kg, g to lb, g to oz

        System.out.println("Opção 3a: converter Libras para Kilograma| Opção 3b: converter Libras para grama| Opção 3c: converter Libras para onças\n"); //lb to kg, lb to g, lb to oz

        System.out.println("Opção 4a: converter Onças para Kilograma| Opção 4b: converter Libras para grama| Opção 4c: converter Libras para Libras\n"); //oz to kg, oz to g, oz to lb

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nDigite o Peso que deseja converter: ");
        double peso = scanner.nextDouble();

        if (peso < 0) {
            System.out.println("Digite um numero inteiro ");
        } else {
            System.out.println("Digite qual opção deseja selecionar: ");
            String opcao = scanner.next();

            String numeroOpcao = opcao.substring(0, 1);
            String letraOpcao = opcao.substring(1, 2);


            if (opcao.length() != 2) {
                System.out.println("Opção invalida. Certifique se digitou um numero e uma letra somente");
            } else {
                switch (numeroOpcao) {
                    case "1" -> {
                        if (letraOpcao.equalsIgnoreCase("a")) {
                            valorConvertido = peso * 1000;
                            System.out.printf("O resultado da conversão é %,.2fg", valorConvertido);
                        } else if (letraOpcao.equalsIgnoreCase("b")) {
                            valorConvertido = peso * 2.20462;
                            System.out.printf("O resultado da conversão é %,.2flb", valorConvertido);
                        } else if (letraOpcao.equalsIgnoreCase("c")) {
                            valorConvertido = peso * 35.274;
                            System.out.printf("O resultado da conversão é %,.2foz", valorConvertido);
                        } else {
                            System.out.println("Essa não é uma opção");
                        }
                    }
                    case "2" -> {
                        if (letraOpcao.equalsIgnoreCase("a")) {
                            valorConvertido = peso / 1000;
                            System.out.printf("O resultado da conversão é %,.2fkg", valorConvertido);
                        } else if (letraOpcao.equalsIgnoreCase("b")) {
                            valorConvertido = peso * 0.00220462;
                            System.out.printf("O resultado da conversão é %,.2flb", valorConvertido);
                        } else if (letraOpcao.equalsIgnoreCase("c")) {
                            valorConvertido = peso / 28.3495;
                            System.out.printf("O resultado da conversão é %,.2foz", valorConvertido);
                        } else {
                            System.out.println("Essa não é uma opção");
                        }
                    }
                    case "3" -> {
                        if (letraOpcao.equalsIgnoreCase("a")) {
                            valorConvertido = peso * 0.4536;
                            System.out.printf("O resultado da conversão é %,.2fkg", valorConvertido);
                        } else if (letraOpcao.equalsIgnoreCase("b")) {
                            valorConvertido = peso * 453.59237;
                            System.out.printf("O resultado da conversão é %,.2fg", valorConvertido);
                        } else if (letraOpcao.equalsIgnoreCase("c")) {
                            valorConvertido = peso * 16;
                            System.out.printf("O resultado da conversão é %,.2foz", valorConvertido);
                        } else {
                            System.out.println("Essa não é uma opção");
                        }
                    }
                    case "4" -> {
                        if (letraOpcao.equalsIgnoreCase("a")) {
                            valorConvertido = peso * 0.02834952;
                            System.out.printf("O resultado da conversão é %,.2fkg", valorConvertido);
                        } else if (letraOpcao.equalsIgnoreCase("b")) {
                            valorConvertido = peso * 28.3495;
                            System.out.printf("O resultado da conversão é %,.2fg", valorConvertido);
                        } else if (letraOpcao.equalsIgnoreCase("c")) {
                            valorConvertido = peso / 16;
                            System.out.printf("O resultado da conversão é %,.2flb", valorConvertido);
                        } else {
                            System.out.println("Essa não é uma opção");
                        }
                    }
                    default -> System.out.println("Essa não é uma opção");
                }
            }
        }
    }
}
