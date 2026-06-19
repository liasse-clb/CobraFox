package database;

import java.sql.Connection;

public class TestarConexao {
    public static void main(String[] args) {

        try {

            Connection conn =
                Conexao.getConnection();

            System.out.println(
                "Conectado com sucesso!"
            );

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
