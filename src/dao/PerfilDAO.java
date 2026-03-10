package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PerfilDAO {

    Connection con;

    public PerfilDAO() {
        con = ConexionBD.conectar();
    }

    // INSERTAR
    public boolean insertar(String descripc, int estado) {

        String sql = "INSERT INTO perfil (descripc, estado) VALUES (?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, descripc);
            ps.setInt(2, estado);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error insertar perfil: " + e.getMessage());
            return false;
        }
    }

    // LISTAR
    public ResultSet listar() {

        String sql = "SELECT idperfil, descripc, estado FROM perfil";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error listar perfil: " + e.getMessage());
            return null;
        }
    }

    // BUSCAR
    public ResultSet buscarPorId(int idperfil) {

        String sql = "SELECT * FROM perfil WHERE idperfil = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idperfil);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error buscar perfil: " + e.getMessage());
            return null;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(int idperfil, String descripc, int estado) {

        String sql = "UPDATE perfil SET descripc=?, estado=? WHERE idperfil=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, descripc);
            ps.setInt(2, estado);
            ps.setInt(3, idperfil);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error actualizar perfil: " + e.getMessage());
            return false;
        }
    }

    // INHABILITAR
    public boolean inhabilitar(int idperfil) {

        String sql = "UPDATE perfil SET estado = 0 WHERE idperfil = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idperfil);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error inhabilitar perfil: " + e.getMessage());
            return false;
        }
    }
}