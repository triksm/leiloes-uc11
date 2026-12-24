import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProdutosDAOIntegrationTest {

    public static void main(String[] args) throws Exception {
        String url = System.getProperty("leiloes.db.url", "");
        if (!url.contains("/uc11_test")) {
            throw new IllegalStateException("Use o banco isolado uc11_test para este teste.");
        }

        String nome = "Teste de cadastro " + System.nanoTime();
        ProdutosDTO produto = new ProdutosDTO();
        produto.setNome(nome);
        produto.setValor(123);
        produto.setStatus("A Venda");

        if (!new ProdutosDAO().cadastrarProduto(produto)) {
            throw new AssertionError("O cadastro não informou sucesso.");
        }

        int id = -1;
        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement consulta = conn.prepareStatement(
                     "SELECT id, valor, status FROM produtos WHERE nome = ? ORDER BY id DESC LIMIT 1")) {
            consulta.setString(1, nome);
            try (ResultSet resultado = consulta.executeQuery()) {
                if (!resultado.next() || resultado.getInt("valor") != 123
                        || !"A Venda".equals(resultado.getString("status"))) {
                    throw new AssertionError("O produto cadastrado não foi encontrado corretamente.");
                }
                id = resultado.getInt("id");
            }
            try (PreparedStatement limpeza = conn.prepareStatement("DELETE FROM produtos WHERE id = ?")) {
                limpeza.setInt(1, id);
                limpeza.executeUpdate();
            }
        }

        System.out.println("Cadastro no MySQL: OK");
    }
}
