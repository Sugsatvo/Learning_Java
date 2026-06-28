public class Main {
    public static void main(String[] args){

    Ingresso[] ingressos = {
            new Ingresso(),
            new Ingresso(),
            new Ingresso(),
            new Ingresso(),
            new Ingresso(),
            new Ingresso(),
            new Ingresso(),
    };

    IngressoVip ingressoVip1 = new IngressoVip();

    for (Ingresso ingresso : ingressos){
            ingresso.valorSerPago();
        }
        ingressoVip1.valorSerPago();
        System.out.println(Ingresso.valorTotal);
    }
}
