public class Funcionario extends Pessoa{
    int matricula;
    int salario;

    Funcionario(String nome, String sobrenome, int matricula, int salario){
        super(nome, sobrenome);
        this.matricula = matricula;
        this.salario = salario;
    }

    void novoSalario(int aumento){
        if (aumento< 0){
            System.out.println("Aumento rejeitado");
        }
        else{
            salario+=aumento;
        System.out.println("Salario atualizado: " + salario);
        }
    }

    void parcelaSalario(){
        System.out.println("Valor da primeira parcela de seu salario: " + salario * 0.6);
        System.out.println("Valor da segunda parcela de seu salario: " + salario * 0.4);
    }
    void showInformacao(){
        super.showInformacao();
        System.out.println("Matricula: " + matricula);
        System.out.println("salario: " + salario);
    }
}
