public class Main {
    public static void main(String[] args){

        Veiculo[] veiculos = {
                new Carro("Civic", 1998, 4),
                new Carro("Gol", 2002, 2),
                new Moto("Ninja", 2017, 2),
        };

        for (Veiculo veiculo : veiculos){
            veiculo.showInformacao();
            veiculo.acelerar(100);
            veiculo.frear(30);
        }
    }
}
