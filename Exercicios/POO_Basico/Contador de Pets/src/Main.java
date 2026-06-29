public class Main {
    public static void main(String[] args){

    Pet[] pets = {
            new Pet("Bob", "Cachorro"),
            new Pet("Esponja", "Gato"),
            new Pet("Max", "Passaro"),
            new Pet("Jorge", "Boi"),
            new Pet("Flavio", "Arara"),
    };

    for (Pet pet : pets){
        System.out.println(pet);
    }

        System.out.println("\nNumero total de pets: " + Pet.petsTotal);
    }
}
