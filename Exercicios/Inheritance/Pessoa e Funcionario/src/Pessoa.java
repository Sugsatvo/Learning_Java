public class Pessoa {
    String nome;
    String sobrenome;

    Pessoa(String nome, String sobrenome){
        this.nome = nome;
        this.sobrenome = sobrenome;
    }
    void showInformacao(){
        System.out.println("\nNome: " + nome);
        System.out.println("Sobrenome: " + sobrenome);
    }
    void novoSalario(int aumento){
    }
    void parcelaSalario(){}
}
