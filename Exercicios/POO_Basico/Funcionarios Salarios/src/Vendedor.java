public class Vendedor extends Funcionario{

    int comissao;

    Vendedor(String nome, int matricula, double salarioBase, int comissao){
        super(nome, matricula, salarioBase);
        this.comissao = comissao;
    }

    @Override
    double calcularSalario() {
        return salarioBase + comissao;
    }
}
