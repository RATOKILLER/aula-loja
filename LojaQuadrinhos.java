import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LojaQuadrinhos {
    public static void main(String[] args) {
        List<Produto> catalogo = new ArrayList<>();
        catalogo.add(new Produto("Quadrinho", 15.00));
        catalogo.add(new Produto("Chaveiro", 5.00));
        catalogo.add(new Produto("Busto", 10.00));
        catalogo.add(new Produto("Adesivo", 1.00));
        catalogo.add(new Produto("Poster", 25.00));
        catalogo.add(new Produto("Camiseta", 25.00));
        catalogo.add(new Produto("Caneta", 3.00));
        catalogo.add(new Produto("Miniatura", 20.00));

        Caixa caixaBronze = criarCaixaAleatoria("Bronze", 3, catalogo);
        Caixa caixaPrata = criarCaixaAleatoria("Prata", 5, catalogo);
        Caixa caixaOuro = criarCaixaAleatoria("Ouro", 7, catalogo);
        Caixa caixaPlatina = criarCaixaAleatoria("Platina", 10, catalogo);

        caixaBronze.exibirDetalhes();
        caixaPrata.exibirDetalhes();
        caixaOuro.exibirDetalhes();
        caixaPlatina.exibirDetalhes();
    }

    private static Caixa criarCaixaAleatoria(String nivel, int capacidade, List<Produto> catalogo) {
        Caixa caixa = new Caixa(nivel);
        Random random = new Random();
        
        for (int i = 0; i < capacidade; i++) {
            Produto produtoAleatorio = catalogo.get(random.nextInt(catalogo.size()));
            caixa.adicionarItem(produtoAleatorio);
        }
        
        return caixa;
    }
}