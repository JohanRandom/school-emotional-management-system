package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PersonaDAO {

    Connection con;

    public PersonaDAO() {
        con = ConexionBD.conectar();
    }
    
    public ResultSet listar() {
        String sql = "SELECT idpersona, nom1, apell1, correo, estado FROM persona";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error listar: " + e.getMessage());
            return null;
        }
    }
    
    public ResultSet buscarPorId(int idpersona) {

        String sql = "SELECT * FROM persona WHERE idpersona = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idpersona);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error buscar: " + e.getMessage());
            return null;
        }
        
     
    }
    
    

    // INSERTAR
    public boolean insertar(String nom1, String nom2, String apell1, String apell2,
                            String direccion, String tele, String movil,
                            String correo, java.sql.Date fecha_nac, int estado) {

        String sql = "INSERT INTO persona (nom1, nom2, apell1, apell2, direccion, tele, movil, correo, fecha_nac, estado) VALUES (?,?,?,?,?,?,?,?,?,?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nom1);
            ps.setString(2, nom2);
            ps.setString(3, apell1);
            ps.setString(4, apell2);
            ps.setString(5, direccion);
            ps.setString(6, tele);
            ps.setString(7, movil);
            ps.setString(8, correo);
            ps.setDate(9, fecha_nac);
            ps.setInt(10, estado);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error insertar persona: " + e.getMessage());
            return false;
        }

    }

    public boolean actualizar(int idpersona,
            String nom1, String nom2,
            String apell1, String apell2,
            String direccion, String tele,
            String movil, String correo,
            java.sql.Date fecha_nac, int estado) {

        String sql = "UPDATE persona SET nom1=?, nom2=?, apell1=?, apell2=?, "
                + "direccion=?, tele=?, movil=?, correo=?, fecha_nac=?, estado=? "
                + "WHERE idpersona=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nom1);
            ps.setString(2, nom2);
            ps.setString(3, apell1);
            ps.setString(4, apell2);
            ps.setString(5, direccion);
            ps.setString(6, tele);
            ps.setString(7, movil);
            ps.setString(8, correo);
            ps.setDate(9, fecha_nac);
            ps.setInt(10, estado);
            ps.setInt(11, idpersona);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error actualizar: " + e.getMessage());
            return false;
        }
    }

    public boolean inhabilitar(int idpersona) {

        String sql = "UPDATE persona SET estado = 0 WHERE idpersona = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idpersona);
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error inhabilitar: " + e.getMessage());
            return false;
        }
    }
}
