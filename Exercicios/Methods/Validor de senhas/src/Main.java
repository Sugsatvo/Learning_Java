import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        /*Crie um validador de senha que checa,
        // separadamente: se tem pelo menos 8 caracteres, metodo verificarSize boolean
        // se tem pelo menos um número, e se tem pelo menos uma letra maiúscula. metodo verificarNumbUppercase
        // A senha só é aceita se passar todas as regras. metodo confirmar
        // Peça a senha ao usuário repetidamente até ser válida, avisando o que está faltando.
        */

        Scanner scanner = new Scanner(System.in);

        System.out.println("A senha deve ter pelo menos 8 caracteres, e um número e uma Letra maiuscula");

        System.out.print("Crie sua senha: ");
        String senha = scanner.nextLine();

        boolean senhaValida = false;
        boolean validarSize = validarSize(senha);
        boolean verificarNumb = verificarNumb(senha);
        boolean verificarUpperCase = verificarUpperCase(senha);


        while (!senhaValida) {
            validarSize = validarSize(senha);
            verificarNumb = verificarNumb(senha);
            verificarUpperCase = verificarUpperCase(senha);

        if (validarSize && verificarNumb && verificarUpperCase){
            break;
        } else if (!validarSize) {
            System.out.println("Tamanho minimo não atingido");
        }
        else if(!verificarNumb){
            System.out.println("Falta um número");
        } else if (!verificarUpperCase) {
            System.out.println("Falta um caracter maiusculo");
        }
            System.out.print("Crie a senha dentro das exigências: ");
            senha = scanner.nextLine();
            senhaValida = validarSize(senha) && verificarNumb(senha) && verificarUpperCase(senha);
        }

        System.out.println("Sua senha está dentro das regras");
        scanner.close();
    }

    static boolean validarSize(String senha) {
        return senha.length() >= 8;
    }

    static boolean verificarNumb(String senha) {
        int contemNumb = 0;
        for (int i = 0; i < senha.length(); i++) {
            switch (senha.charAt(i)) {
                case '1', '2', '3', '4', '5', '6', '7', '8', '9', '0' -> contemNumb++;
            }
        }
        return contemNumb >= 1;
    }

    static boolean verificarUpperCase(String senha) {
        int contemUppercase = 0;
        String upperCase = senha.toUpperCase();

        for (int i = 0; i < senha.length(); i++) {
                switch (senha.charAt(i)) {
                    case '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', ' ' -> {
                        continue;
                    }
                }
            if (senha.charAt(i) == upperCase.charAt(i)) {
                contemUppercase++;
            }
        }
        return contemUppercase>=1;
    }
}


