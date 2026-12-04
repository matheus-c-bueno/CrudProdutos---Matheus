import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ProdutoDAO {
    
    // c - create: cadastrar um produto
    public void inserir(Produto p) throws SQLException {
        String sql = "INSERT INTO produto (codigo, descricao, preco, estoque) " + "VALUES (?, ?, ?, ?)";
        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, p.getCodigo());
                ps.setString(2, p.getDescricao());
                ps.setDouble(3, p.getPreco());
                ps.setInt(4, p.getEstoque());
                ps.executeUpdate(); // Executa INSERT, UPDATE ou DELETE. Devolve quantas linhas foram afetadas. Caso 0, não havia produto no id.
            }
    }

    // r = read: devolve todos os produtos, em ordem de código
    public List<Produto> listar() throws SQLException {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT id, codigo, descricao, preco, estoque " + "FROM produto ORDER BY codigo";

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Produto p = new Produto(
                            rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("descricao"),
                            rs.getDouble("preco"),
                            rs.getInt("estoque"));
                    lista.add(p);
                }
            }
        return lista;
    }

    // u - update: altera os atributos de um produto com este id
    public int atualizar(Produto p) throws SQLException {
        String sql = "UPDATE produto SET descricao = ?, preco = ?, estoque = ? " + "WHERE id = ?";

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, p.getDescricao());
                ps.setDouble(2, p.getPreco());
                ps.setInt(3, p.getEstoque());
                ps.setInt(4, p.getId());
                return ps.executeUpdate(); // Executa INSERT, UPDATE ou DELETE. Devolve quantas linhas foram afetadas. Caso 0, não havia produto no id.
            }
    }

    // d - delete: exclui o produto com este id
    public int excluir(int id) throws SQLException {
        String sql = "DELETE FROM produto WHERE id = ?";

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate(); // Executa INSERT, UPDATE ou DELETE. Devolve quantas linhas foram afetadas. Caso 0, não havia produto no id.
            }
    }

    // DESAFIOS 

    // buscar um produto pelo seu código 

    public List<Produto> buscaPorCodigo(String codigo) throws SQLException {
        String sql = "SELECT id, codigo, descricao, preco, estoque FROM produto WHERE codigo = ?";
        List<Produto> produto = new ArrayList<>();

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
    
        try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Produto p = new Produto(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("descricao"),
                        rs.getDouble("preco"),
                        rs.getInt("estoque"));
                    produto.add(p);
                }
        }}
            if(produto.isEmpty()) {
                return null;
            }

            return produto;
    }

    // listar os produtos com estoque abaixo do limite

    public List<Produto> listarEstoqueBaixo(int limite) throws SQLException {
        String sql = "SELECT id, codigo, descricao, preco, estoque FROM produto WHERE estoque < ? ORDER BY estoque";
        List<Produto> produtosAbaixo = new ArrayList<>();

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, limite);

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        Produto p = new Produto (
                            rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("descricao"),
                            rs.getDouble("preco"),
                            rs.getInt("estoque"));
                        produtosAbaixo.add(p);
                    }
                }
            }

        if (produtosAbaixo.isEmpty()) {
            return null;
        }
        return produtosAbaixo;
    }

    // mostrar o valor total do estoque 

    public double valorTotalEstoque() throws SQLException {
        String sql = "SELECT SUM(preco * estoque) AS total FROM produto";
        double totalEstoque;

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
                rs.next();
                totalEstoque = rs.getDouble("total");
            }

            return totalEstoque;  
    }

    // busca pela descrição usando o LIKE
    
    public List<Produto> buscarPorDescricao(String trecho) throws SQLException {
        String sql = "SELECT id, codigo, descricao, preco, estoque FROM produto WHERE descricao LIKE ?";
        List<Produto> produto = new ArrayList<>();

        try (Connection con = Conexao.getConexao();
            PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, "%" + trecho + "%");

                try (ResultSet rs = ps.executeQuery()) {
                    while(rs.next()) {
                        Produto p = new Produto (
                            rs.getInt("id"),
                            rs.getString("codigo"),
                            rs.getString("descricao"),
                            rs.getDouble("preco"),
                            rs.getInt("estoque"));
                        produto.add(p);
                    }
                }
            }
        if (produto.isEmpty()) {
            return null;
        }
        return produto;
    }
}
