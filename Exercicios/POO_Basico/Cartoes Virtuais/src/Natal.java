public class Natal extends CartaoWeb{

    Natal(String nome){
        super(nome);
    }


    @Override
    void mostrarMensagem() {
        System.out.println("\nFeliz natal " + destinatario + "!!");
    }
}
