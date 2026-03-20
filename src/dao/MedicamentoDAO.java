package dao;

import java.sql.*;
import java.util.List;
import util.Conexao;
import model.Medicamento;

public class MedicamentoDAO {

    public List<Medicamento> listar() {

        List<Medicamento> lista = new java.util.ArrayList<>();

        try {

            Connection conn = Conexao.conectar();

            String sql = "SELECT * FROM medicamento";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Medicamento m = new Medicamento();

                m.setNome(rs.getString("nome"));
                m.setDosagem(rs.getString("dosagem"));
                m.setHorario(rs.getString("horario"));

                lista.add(m);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void cadastrar(String nome, String dosagem, String horario) {

        try {

            Connection conn = Conexao.conectar();

            String sql = "INSERT INTO medicamento (nome, dosagem, horario) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nome);
            ps.setString(2, dosagem);
            ps.setString(3, horario);

            ps.executeUpdate();

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}