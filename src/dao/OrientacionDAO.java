package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrientacionDAO {

    Connection con;

    public OrientacionDAO() {
        con = ConexionBD.conectar();
    }

    // INSERTAR
    public boolean insertar(String nombre, int estado) {

        String sql = "INSERT INTO orientaciones_clinicas (nombreori, estado) VALUES (?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setInt(2, estado);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error insertar orientacion: " + e.getMessage());
            return false;
        }
    }

    // LISTAR
    public ResultSet listar() {

        String sql = "SELECT codorient, nombreori, estado FROM orientaciones_clinicas";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error listar orientacion: " + e.getMessage());
            return null;
        }
    }

    // BUSCAR
    public ResultSet buscarPorId(int id) {

        String sql = "SELECT * FROM orientaciones_clinicas WHERE codorient = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error buscar orientacion: " + e.getMessage());
            return null;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(int id, String nombre, int estado) {

        String sql = "UPDATE orientaciones_clinicas SET nombreori=?, estado=? WHERE codorient=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setInt(2, estado);
            ps.setInt(3, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error actualizar orientacion: " + e.getMessage());
            return false;
        }
    }

    // INHABILITAR
    public boolean inhabilitar(int id) {

        String sql = "UPDATE orientaciones_clinicas SET estado = 0 WHERE codorient = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error inhabilitar orientacion: " + e.getMessage());
            return false;
        }
    }
}