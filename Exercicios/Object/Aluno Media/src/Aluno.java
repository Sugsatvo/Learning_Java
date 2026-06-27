public class Aluno {
    String nome;
    int matricula;
    double notaProva1;
    double notaProva2;
    double notatrabalho;


    Aluno(String aluno, int matricula, double notaProva1, double notaProva2, double notatrabalho){
        this.nome = aluno;
        this.matricula = matricula;
        this.notaProva1 = notaProva1;
        this.notaProva2 = notaProva2;
        this.notatrabalho = notatrabalho;
    }
    double mediaFinal(){
        return (notaProva1 * 2.5 + notaProva2 * 2.5 + notatrabalho * 2) / 7;
    }
    boolean passouOuNao(){
        return mediaFinal() >=5;
    }
}
