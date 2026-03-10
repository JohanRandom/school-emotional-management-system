package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TipoPersonaDAO {

    Connection con;

    public TipoPersonaDAO() {
        con = ConexionBD.conectar();
    }

    // INSERTAR
    public boolean insertar(String nombretp, String descripciontp, int estado) {

        String sql = "INSERT INTO tipopersona (nombretp, descripciontp, estado) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombretp);
            ps.setString(2, descripciontp);
            ps.setInt(3, estado);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error insertar tipo persona: " + e.getMessage());
            return false;
        }
    }

    // LISTAR
    public ResultSet listar() {

        String sql = "SELECT codigotp, nombretp, descripciontp, estado FROM tipopersona";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error listar tipo persona: " + e.getMessage());
            return null;
        }
    }

    // BUSCAR
    public ResultSet buscarPorId(int codigotp) {

        String sql = "SELECT * FROM tipopersona WHERE codigotp = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, codigotp);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error buscar tipo persona: " + e.getMessage());
            return null;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(int codigotp, String nombretp, String descripciontp, int estado) {

        String sql = "UPDATE tipopersona SET nombretp=?, descripciontp=?, estado=? WHERE codigotp=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombretp);
            ps.setString(2, descripciontp);
            ps.setInt(3, estado);
            ps.setInt(4, codigotp);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error actualizar tipo persona: " + e.getMessage());
            return false;
        }
    }

    // INHABILITAR
    public boolean inhabilitar(int codigotp) {

        String sql = "UPDATE tipopersona SET estado = 0 WHERE codigotp = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, codigotp);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error inhabilitar tipo persona: " + e.getMessage());
            return false;
        }
    }
}