package AULA005_001;
import java.util.Comparator;

public class ComparaProduto implements Comparator<Produto> {

    @Override
    public int compare(Produto a, Produto b) {
        // Double.compare trata corretamente NaN e -0.0
        return Double.compare(a.getPreco(), b.getPreco());
    }
}

