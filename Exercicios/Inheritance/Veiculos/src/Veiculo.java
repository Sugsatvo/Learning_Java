public class Veiculo {
    String modelo;
    int ano;
    int velocidadeAtual = 0;

    Veiculo(String modelo, int ano){
        this.modelo = modelo;
        this.ano = ano;
    }

    void acelerar(int acelerar){
        velocidadeAtual+= acelerar;
        System.out.println("Sua velocidade atual é " + velocidadeAtual);
    }
    void frear(int frear){
        if (velocidadeAtual<frear){
            System.out.println("Sua parou o carro");
            velocidadeAtual=0;
        }
        else {
            velocidadeAtual -= frear;
            System.out.println("Sua velocidade atual é " + velocidadeAtual);
        }
    }
    void showInformacao(){
        System.out.println("\nModelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Velocidade atual: " + velocidadeAtual);
    }
}
