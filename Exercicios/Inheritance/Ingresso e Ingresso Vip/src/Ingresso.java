public class Ingresso {
    int valor = 20;
    static double valorTotal;

    double valorFinal(){
        return valor;
    }

    void valorSerPago(){
        System.out.println("O valor a ser pago é " + valorFinal());
        valorTotal += valorFinal();
    }
}
