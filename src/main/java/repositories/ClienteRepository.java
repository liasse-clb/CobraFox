package repositories;

import database.Conexao;
import models.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClienteRepository {

    public boolean cadastrar(Cliente cliente) {

        String sql
                = "INSERT INTO clientes "
                + "(nome, cpf, telefone, email, usuario_id, endereco) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection conn
                    = Conexao.getConnection();

            PreparedStatement stmt
                    = conn.prepareStatement(sql);

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCpf());
            stmt.setString(3, cliente.getTelefone());
            stmt.setString(4, cliente.getEmail());
            stmt.setInt(5, cliente.getUsuarioId());
            stmt.setString(6, cliente.getEndereco());

            stmt.executeUpdate();

            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id) {

        String sql = "DELETE FROM clientes WHERE id = ?";

        try {
            Connection conn = Conexao.getConnection();

            PreparedStatement stmt
                    = conn.prepareStatement(sql);

            stmt.setInt(1, id);

            stmt.executeUpdate();

            conn.close();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Cliente buscarPorId(int id) {

        String sql = "SELECT * FROM clientes WHERE id = ?";

        try {

            Connection conn = Conexao.getConnection();

            PreparedStatement stmt
                    = conn.prepareStatement(sql);

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setId(rs.getInt("id"));
                cliente.setNome(rs.getString("nome"));
                cliente.setCpf(rs.getString("cpf"));
                cliente.setTelefone(rs.getString("telefone"));
                cliente.setEmail(rs.getString("email"));
                cliente.setEndereco(rs.getString("endereco"));

                return cliente;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean atualizar(Cliente cliente) {

        String sql
                = "UPDATE clientes "
                + "SET nome = ?, "
                + "cpf = ?, "
                + "telefone = ?, "
                + "email = ?, "
                + "endereco = ?"
                + "WHERE id = ?";

        try {

            Connection conn = Conexao.getConnection();

            PreparedStatement stmt
                    = conn.prepareStatement(sql);

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCpf());
            stmt.setString(3, cliente.getTelefone());
            stmt.setString(4, cliente.getEmail());
            stmt.setString(5, cliente.getEndereco());
            stmt.setInt(6, cliente.getId());

            stmt.executeUpdate();

            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public ResultSet listarClientes(int usuarioId) {

        String sql
            = "SELECT "
            + "c.id, "
            + "c.nome, "
            + "c.email, "
            + "c.telefone, "
            + "c.endereco, "
            + "COUNT(co.id) AS total_cobrancas, "
            + "COALESCE(SUM(CASE "
            + "WHEN co.status <> 'QUITADO' "
            + "THEN co.valor "
            + "ELSE 0 END), 0) AS total_em_aberto, "
            + "MAX(CASE "
            + "WHEN co.status <> 'QUITADO' "
            + "THEN co.data_vencimento "
            + "END) AS data_vencimento "
            + "FROM clientes c "
            + "LEFT JOIN cobrancas co "
            + "ON c.id = co.cliente_id "
            + "WHERE c.usuario_id = ? "
            + "GROUP BY "
            + "c.id, "
            + "c.nome, "
            + "c.email, "
            + "c.telefone, "
            + "c.endereco";

        try {

            Connection conn = Conexao.getConnection();

            PreparedStatement stmt
                    = conn.prepareStatement(sql);

            stmt.setInt(1, usuarioId);

            return stmt.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}
