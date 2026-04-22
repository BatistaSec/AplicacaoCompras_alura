public class Compras implements Comparable<Compras> {
    private String descricao;
    private  double valor;

    public Compras(String descricao, double valor) {
        this.valor = valor;
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return "Compras: + descricao='" + descricao  + ", valor=" + valor + '}';
    }

    @Override
    public int compareTo(Compras outrsCompra) {
        return Double.valueOf(this.valor).compareTo(Double.valueOf(outrsCompra.valor));
    }
}
