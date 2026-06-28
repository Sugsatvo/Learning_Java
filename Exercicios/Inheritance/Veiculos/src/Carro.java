public class Carro extends Veiculo{

    int numeroDePortas;

    Carro(String modelo, int ano, int numeroDePortas){
        super(modelo, ano);
        this.numeroDePortas = numeroDePortas;
    }

    void showInformacao() {
        super.showInformacao();
        System.out.println("Numeros de Portas: " + numeroDePortas);
    }
}
