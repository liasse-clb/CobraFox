package repositories;

import database.Conexao;
import models.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioRepository {
    public Usuario login(
        String email,
        String senha
    ) {

        String sql =
            "SELECT * FROM usuarios " +
            "WHERE email = ? AND senha = ?";

        try {

            Connection conn =
                Conexao.getConnection();

            PreparedStatement stmt =
                conn.prepareStatement(sql);

            stmt.setString(1, email);
            stmt.setString(2, senha);

            ResultSet rs =
                stmt.executeQuery();

            if (rs.next()) {

                Usuario usuario =
                    new Usuario();

                usuario.setId(
                    rs.getInt("id")
                );

                usuario.setNome(
                    rs.getString("nome")
                );

                usuario.setEmail(
                    rs.getString("email")
                );

                return usuario;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
        
    }
    public boolean cadastrar(
        Usuario usuario
    ) {

        String sql =
            "INSERT INTO usuarios " +
            "(nome, cpf, telefone, email, senha) " +
            "VALUES (?, ?, ?, ?, ?)";

        try {

            Connection conn =
                Conexao.getConnection();

            PreparedStatement stmt =
                conn.prepareStatement(sql);

            stmt.setString(
                1,
                usuario.getNome()
            );

            stmt.setString(
                2,
                usuario.getCpf()
            );

            stmt.setString(
                3,
                usuario.getTelefone()
            );

            stmt.setString(
                4,
                usuario.getEmail()
            );

            stmt.setString(
                5,
                usuario.getSenha()
            );

            stmt.executeUpdate();

            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}
