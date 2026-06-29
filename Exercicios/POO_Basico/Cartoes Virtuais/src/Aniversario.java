public class Aniversario extends CartaoWeb{

    Aniversario(String nome){
        super(nome);
    }
    @Override
    void mostrarMensagem() {
        System.out.println("\nFeliz aniversario " + destinatario + "!!");
    }
}
