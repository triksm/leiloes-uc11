
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectaDAO {

    public Connection connectDB() throws SQLException {
        String url = config("leiloes.db.url", "LEILOES_DB_URL", "jdbc:mysql://localhost:3306/uc11?serverTimezone=America/Sao_Paulo");
        String usuario = config("leiloes.db.user", "LEILOES_DB_USER", "root");
        String senha = config("leiloes.db.password", "LEILOES_DB_PASSWORD", "");
        return DriverManager.getConnection(url, usuario, senha);
    }

    private String config(String propriedade, String variavel, String padrao) {
        String valor = System.getProperty(propriedade);
        if (valor == null) {
            valor = System.getenv(variavel);
        }
        return valor == null ? padrao : valor;
    }
}
