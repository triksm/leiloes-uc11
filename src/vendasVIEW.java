import java.awt.BorderLayout;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends JFrame {

    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Valor", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    public vendasVIEW() {
        super("Consultar Vendas");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(600, 390);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));

        JLabel titulo = new JLabel("Produtos vendidos", SwingConstants.CENTER);
        add(titulo, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);

        JButton voltar = new JButton("Voltar");
        voltar.addActionListener(evento -> dispose());
        add(voltar, BorderLayout.SOUTH);

        listarVendas();
    }

    private void listarVendas() {
        try {
            for (ProdutosDTO produto : new ProdutosDAO().listarProdutosVendidos()) {
                modelo.addRow(new Object[]{
                    produto.getId(), produto.getNome(), produto.getValor(), produto.getStatus()
                });
            }
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(this, "Não foi possível consultar as vendas: " + erro.getMessage());
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new vendasVIEW().setVisible(true));
    }
}
