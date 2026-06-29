public class Gerente extends Funcionario{

    Gerente(String nome, int matricula, double salarioBase){
        super(nome, matricula, salarioBase);
    }

    @Override
    double calcularSalario() {
        return salarioBase * 2;
    }

}
