public class Circulo {
    int raio;

    Circulo(int raio){
        this.raio = raio;
    }
    double area(){
       return raio * raio * Math.PI;
    }
    double circuferencia(){
        return (raio + raio) * Math.PI;
    }
}
