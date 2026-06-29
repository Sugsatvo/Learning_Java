public class Pet {
    String nome;
    String tipo;
    static int petsTotal;

    Pet(String nome, String tipo){
        this.nome = nome;
        this.tipo = tipo;
    }
    @Override
    public String toString(){
        petsTotal++;
        return "\nTipo: " + tipo + "\nNome: " + nome;
    }
}
