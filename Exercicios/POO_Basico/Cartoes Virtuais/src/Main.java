public class Main {
    public static void main(String[] args) {

        CartaoWeb[] cartoes = {
                new Aniversario("Jorge"),
                new Natal("Gustavo"),
                new DiaDasMaes("Sugsatvo"),
                new Aniversario("Augsvto"),
                new Natal("Bob"),
                new DiaDasMaes("Esponja"),
                new Aniversario("Patrick"),
        };

        for (CartaoWeb cartao : cartoes){
            cartao.mostrarMensagem();
        }


    }
}
