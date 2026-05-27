public class Produto implements ItemCaixa {
    private String nome;
    private double valor;

    public Produto(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    @Override
    public double getValor() {
        return valor;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("- " + nome + " (R$ " + String.format("%.2f", valor) + ")");
    }
}