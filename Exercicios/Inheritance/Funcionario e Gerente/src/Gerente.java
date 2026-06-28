
public class Gerente extends Funcionario{

    int senha = 200411;
    int senhaDigitada;

    Gerente(String nome, long cpf, int salario, int senhaDigitada){
        super(nome, cpf, salario);
        this.senhaDigitada = senhaDigitada;
    }

    boolean senhaCorreta(){
        return senhaDigitada == senha;
    }
}
