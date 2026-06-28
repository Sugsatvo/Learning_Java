public class Funcionario {

    String nome;
    long CPF;
    int salario;

    Funcionario(String name, long cpf, int salario){
        this.nome = name;
        this.CPF = cpf;
        this.salario = salario;
    }

    public Funcionario() {
    }

    void informacoes(){
        System.out.println("Trabalhador: " + nome);
        System.out.println("CPF: " + CPF);
        System.out.println("Salario: " + salario);
    }
}
