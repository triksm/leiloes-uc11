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

            boolean encontradoNaListagem = false;
            int idAnterior = -1;
            for (ProdutosDTO item : new ProdutosDAO().listarProdutos()) {
                if (item.getId() < idAnterior) {
                    throw new AssertionError("A listagem não está ordenada por ID.");
                }
                idAnterior = item.getId();
                if (item.getId() == id && nome.equals(item.getNome())
                        && item.getValor() == 123 && "A Venda".equals(item.getStatus())) {
                    encontradoNaListagem = true;
                }
            }
            if (!encontradoNaListagem) {
                throw new AssertionError("O produto cadastrado não apareceu na listagem.");
            }

            if (!new ProdutosDAO().venderProduto(id)) {
                throw new AssertionError("A venda do produto disponível falhou.");
            }
            if (new ProdutosDAO().venderProduto(id)) {
                throw new AssertionError("Um produto vendido foi vendido novamente.");
            }
            try (PreparedStatement venda = conn.prepareStatement("SELECT status FROM produtos WHERE id = ?")) {
                venda.setInt(1, id);
                try (ResultSet resultado = venda.executeQuery()) {
                    if (!resultado.next() || !"Vendido".equals(resultado.getString("status"))) {
                        throw new AssertionError("A venda não atualizou o status no banco.");
                    }
                }
            }

            boolean encontradoEntreVendidos = false;
            for (ProdutosDTO item : new ProdutosDAO().listarProdutosVendidos()) {
                if (!"Vendido".equals(item.getStatus())) {
                    throw new AssertionError("A consulta de vendas retornou produto disponível.");
                }
                if (item.getId() == id) {
                    encontradoEntreVendidos = true;
                }
            }
            if (!encontradoEntreVendidos) {
                throw new AssertionError("O produto vendido não apareceu na consulta de vendas.");
            }

            try (PreparedStatement limpeza = conn.prepareStatement("DELETE FROM produtos WHERE id = ?")) {
                limpeza.setInt(1, id);
                limpeza.executeUpdate();
            }
        }

        System.out.println("Cadastro, listagem e venda no MySQL: OK");
    }
}
