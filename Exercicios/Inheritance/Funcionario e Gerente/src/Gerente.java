
public class Gerente extends Funcionario{

    int senha = 200411;
    int senhaDigitada;

    boolean senhaCorreta(){
        return senhaDigitada == senha;
    }
}
