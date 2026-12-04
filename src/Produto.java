public class Produto {
    
    // Atributos que cada prdouto vai guardar
    private int id;
    private String codigo;
    private String descricao;
    private double preco;
    private int estoque;

    // Recebe os valores e cria um produto com os dados
    public Produto(int id, String codigo, String descricao, double preco, int estoque) {
        this.id = id;
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
    }

    // devolve o valor de um atributo
    public int getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getDescricao() { return descricao; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    // altera o valor de um atributo
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setEstoque(int estoque) { this.estoque = estoque; }
}
