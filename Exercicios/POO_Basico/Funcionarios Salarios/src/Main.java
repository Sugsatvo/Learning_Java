public class Main {
    public static void main(String[] args){

    Funcionario[] funcionarios = {
            new Gerente("Gustavo", 200411, 6780),
            new Assistente("Bob Esponja", 3030, 2000),
            new Vendedor("Jorge", 6769, 5000, 500)
    };

    for (Funcionario funcionario : funcionarios){
        System.out.println(funcionario);
    }

    }
}
