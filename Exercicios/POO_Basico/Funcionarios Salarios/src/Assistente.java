public class Assistente extends Funcionario{

    Assistente(String nome, int matricula, double salarioBase){
        super(nome, matricula, salarioBase);
    }

    @Override
    double calcularSalario() {
        return salarioBase;
    }
}
