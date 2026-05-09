class Aluno {
    private String nome;
    private String matricula;
    private double nota1;
    private double nota2;
    private double notaTrabalho;

    public Aluno(String nome, String matricula, double nota1, double nota2, double notaTrabalho) {
        this.nome = nome;
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.notaTrabalho = notaTrabalho;
    }

    public double calcularMedia() {
        return (nota1 + nota2 + notaTrabalho) / 3.0;
    }

    public void verificarSituacao() {
        if (calcularMedia() >= 7.0) {
            System.out.println("APROVADO");
        } else {
            System.out.println("REPROVADO");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Miguel", "202601", 9.0, 8.5, 7.0);
        Aluno aluno2 = new Aluno("Joao", "202602", 5.0, 4.0, 6.0);

        aluno1.verificarSituacao();
        aluno2.verificarSituacao();
    }
}
