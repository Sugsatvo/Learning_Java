public class Main {
    public static void main(String[] args){

        Pessoa[] pessoas = {
                new Funcionario("Bob", "Esponja", 8000, 2040),
                new Funcionario("Patrick", "Estrela", 300, 1680),
                new Funcionario("Siri", "Guejo", 101, 10000),
        };


        for (Pessoa funcionario : pessoas){
            funcionario.showInformacao();
            funcionario.parcelaSalario();
            funcionario.novoSalario(-120);
        }
    }
}
