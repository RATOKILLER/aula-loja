import java.util.ArrayList;
import java.util.List;

public class Caixa implements ItemCaixa {
    private String nivel;
    private List<ItemCaixa> itens = new ArrayList<>();

    public Caixa(String nivel) {
        this.nivel = nivel;
    }

    public void adicionarItem(ItemCaixa item) {
        itens.add(item);
    }

    public void removerItem(ItemCaixa item) {
        itens.remove(item);
    }

    @Override
    public double getValor() {
        double total = 0;
        for (ItemCaixa item : itens) {
            total += item.getValor();
        }
        return total;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("=== Caixa Nível: " + nivel + " ===");
        System.out.println("Itens presentes:");
        for (ItemCaixa item : itens) {
            item.exibirDetalhes();
        }
        System.out.println("Valor total da caixa: R$ " + String.format("%.2f", getValor()));
        System.out.println();
    }
}