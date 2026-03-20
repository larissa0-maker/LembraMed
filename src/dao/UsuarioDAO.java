package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import util.Conexao;

public class UsuarioDAO {

   
    public void cadastrar(String nome, String email, String senha) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nome);
            ps.setString(2, email);
            ps.setString(3, senha);

            ps.execute();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public boolean login(String email, String senha) {

    try {

        Connection conn = Conexao.conectar();

        String sql = "SELECT * FROM usuario WHERE email = ? AND senha = ?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, email);
        ps.setString(2, senha);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return true;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
    }


