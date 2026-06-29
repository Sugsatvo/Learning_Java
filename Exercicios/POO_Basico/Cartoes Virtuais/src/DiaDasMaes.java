public class DiaDasMaes extends CartaoWeb{

    DiaDasMaes(String nome){
        super(nome);
    }

    @Override
    void mostrarMensagem() {
        System.out.println("\nFeliz dias das mães " + destinatario + "!!");
    }
}
