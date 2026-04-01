package br.com.alura.desafios.exercicio4;

public class Principal {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Guilherme");

        aluno1.setNota1(10);
        aluno1.setNota2(10);
        aluno1.setNota3(10);

        System.out.println("Nome do aluno: " + aluno1.getNome());
        System.out.println("Nota 1: " + aluno1.getNota1());
        System.out.println("Nota 2: " + aluno1.getNota2());
        System.out.println("Nota 3: " + aluno1.getNota3());
        System.out.println("Média do aluno: " + aluno1.calcularMedia());
    }
}
