import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    // Dados do servidor MySQL
    // private static final - o valor nao muda e só a própria classe enxerga

    private static final String URL = "jdbc:mysql://localhost:3306/empresa_a";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    // Abre e devolve uma nova conexão com o banco
    // throws SQLException - avisa que o método pode gerar erro de banco. Quem chamar decide como tratar
    
    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

}
