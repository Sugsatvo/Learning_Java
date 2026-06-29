abstract class Funcionario {
    String nome;
    int matricula;
    double salarioBase;

    Funcionario(String nome, int matricula, double salarioBase){
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }
    abstract double calcularSalario();

    @Override
    public String toString(){
        return "\nNome: " + nome + "\nMatrícula: " + matricula + " Salario: " + calcularSalario();
    }
}
