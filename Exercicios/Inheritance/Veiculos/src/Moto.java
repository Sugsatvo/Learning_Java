public class Moto extends Veiculo{
    int bagageiro;

    Moto(String modelo, int ano, int bagegeiro){
        super(modelo, ano);
        this.bagageiro = bagegeiro;
    }
    boolean hasBagageiro(){
        return bagageiro > 0;
    }
    void showInformacao() {
        super.showInformacao();
        if (hasBagageiro()){
            System.out.println("Bagageiro: " + bagageiro);
        }
        else {
            System.out.println("Não há bagageiro");
        }

    }
}
