package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DiagnosticoDAO {

    Connection con;

    public DiagnosticoDAO() {
        con = ConexionBD.conectar();
    }

    // INSERTAR
    public boolean insertar(String nombre, int estado) {

        String sql = "INSERT INTO diagnostico (nombre, estado) VALUES (?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setInt(2, estado);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error insertar diagnostico: " + e.getMessage());
            return false;
        }
    }

    // LISTAR
    public ResultSet listar() {

        String sql = "SELECT codigod, nombre, estado FROM diagnostico";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error listar diagnostico: " + e.getMessage());
            return null;
        }
    }

    // BUSCAR
    public ResultSet buscarPorId(int id) {

        String sql = "SELECT * FROM diagnostico WHERE codigod = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error buscar diagnostico: " + e.getMessage());
            return null;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(int id, String nombre, int estado) {

        String sql = "UPDATE diagnostico SET nombre=?, estado=? WHERE codigod=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setInt(2, estado);
            ps.setInt(3, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error actualizar diagnostico: " + e.getMessage());
            return false;
        }
    }

    // INHABILITAR
    public boolean inhabilitar(int id) {

        String sql = "UPDATE diagnostico SET estado = 0 WHERE codigod = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error inhabilitar diagnostico: " + e.getMessage());
            return false;
        }
    }
}