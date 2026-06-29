abstract class CartaoWeb {
    String destinatario;

    CartaoWeb(String nome){
        this.destinatario = nome;
    }

    abstract void mostrarMensagem();
}
