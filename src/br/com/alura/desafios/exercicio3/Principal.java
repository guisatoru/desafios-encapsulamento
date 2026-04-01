package br.com.alura.desafios.exercicio3;

public class Principal {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.setNome("Tenis");
        produto1.setPreco(100.00);
        System.out.println("Nome do produto: " + produto1.getNome());
        System.out.println("Preço do produto: " + produto1.getPreco());
        produto1.aplicarDesconto(10);
        System.out.println("Preco com desconto: " + produto1.getPreco());
    }
}
