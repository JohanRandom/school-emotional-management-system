package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    Connection con;

    public UsuarioDAO() {
        con = ConexionBD.conectar();
    }

    // INSERTAR
    public boolean insertar(String nombreu, String contrasena,
                            int idperfil, int idpersona, int estado) {

        String sql = "INSERT INTO usuario (nombreu, contrasena, idperfil, idpersona, estado) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombreu);
            ps.setString(2, contrasena);
            ps.setInt(3, idperfil);
            ps.setInt(4, idpersona);
            ps.setInt(5, estado);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error insertar usuario: " + e.getMessage());
            return false;
        }
    }
    
    public boolean actualizar(int idusuario,
            String nombreu,
            String contrasena,
            int idperfil,
            int idpersona,
            int estado) {

        String sql = "UPDATE usuario SET nombreu=?, contrasena=?, "
                + "idperfil=?, idpersona=?, estado=? "
                + "WHERE idusuario=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombreu);
            ps.setString(2, contrasena);
            ps.setInt(3, idperfil);
            ps.setInt(4, idpersona);
            ps.setInt(5, estado);
            ps.setInt(6, idusuario);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error actualizar usuario: " + e.getMessage());
            return false;
        }
    }
    
    public boolean inhabilitar(int idusuario) {

        String sql = "UPDATE usuario SET estado = 0 WHERE idusuario = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idusuario);
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error inhabilitar usuario: " + e.getMessage());
            return false;
        }
    }
    
    public boolean personaYaTieneUsuario(int idpersona) {

        String sql = "SELECT * FROM usuario WHERE idpersona = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idpersona);
            ResultSet rs = ps.executeQuery();

            return rs.next(); // true si ya existe

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // LISTAR
public ResultSet listar() {

        String sql = "SELECT u.idusuario, u.nombreu, p.descripc, "
                + "CONCAT(per.nom1, ' ', per.apell1) AS persona, u.estado "
                + "FROM usuario u "
                + "JOIN perfil p ON u.idperfil = p.idperfil "
                + "JOIN persona per ON u.idpersona = per.idpersona";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error listar usuario: " + e.getMessage());
            return null;
        }
    }

    public ResultSet buscarPorId(int idusuario) {

        String sql = "SELECT * FROM usuario WHERE idusuario = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idusuario);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error buscar usuario: " + e.getMessage());
            return null;
        }
    }
}
