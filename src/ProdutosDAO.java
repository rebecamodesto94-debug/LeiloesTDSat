
import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;

public class ProdutosDAO {

    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;

    public void cadastrarProduto(ProdutosDTO produto) {
        try {
            conn = new conectaDAO().connectDB();

            prep = conn.prepareStatement(
                "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)"
            );

            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());

            prep.executeUpdate();

            JOptionPane.showMessageDialog(null,
                "Produto cadastrado com sucesso!");

            prep.close();
            conn.close();

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null,
                "Erro ao cadastrar produto: " + erro.getMessage());
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {

        ArrayList<ProdutosDTO> listagem = new ArrayList<>();

        try {
            conn = new conectaDAO().connectDB();

            prep = conn.prepareStatement("SELECT * FROM produtos");
            resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();

                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));

                listagem.add(produto);
            }

            resultset.close();
            prep.close();
            conn.close();

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos: " + erro.getMessage());
        }

        return listagem;
    }

    public ArrayList<ProdutosDTO> listarProdutosVendidos() {

        ArrayList<ProdutosDTO> vendidos = new ArrayList<>();

        try {
            conn = new conectaDAO().connectDB();

            prep = conn.prepareStatement(
                "SELECT * FROM produtos WHERE status = 'Vendido'"
            );

            resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();

                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));

                vendidos.add(produto);
            }

            resultset.close();
            prep.close();
            conn.close();

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos vendidos: " + erro.getMessage());
        }

        return vendidos;
    }

    public boolean venderProduto(int id) {
        try {
            conn = new conectaDAO().connectDB();

            prep = conn.prepareStatement(
                "UPDATE produtos SET status = ? WHERE id = ? AND status = 'A Venda'"
            );

            prep.setString(1, "Vendido");
            prep.setInt(2, id);

            int resultado = prep.executeUpdate();

            prep.close();
            conn.close();

            return resultado > 0;

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null,
                "Erro ao vender produto: " + erro.getMessage());
            return false;
        }
    }
}
