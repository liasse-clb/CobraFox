
package repositories;

import models.Cobranca;
import database.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class CobrancaRepository {
    public boolean cadastrar(Cobranca cobranca) {

    String sql = """
        INSERT INTO cobrancas
        (cliente_id, descricao, valor, data_vencimento, status)
        VALUES (?, ?, ?, ?, ?)
    """;

    try (
        Connection conn = Conexao.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)
    ) {

        stmt.setInt(1, cobranca.getClienteId());
        stmt.setString(2, cobranca.getDescricao());
        stmt.setDouble(3, cobranca.getValor());
        stmt.setDate(4, new java.sql.Date(
                cobranca.getDataVencimento().getTime()));
        stmt.setString(5, cobranca.getStatus());

        return stmt.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
}
