package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegistroEstudianteDAO {

    Connection con;

    public RegistroEstudianteDAO() {
        con = ConexionBD.conectar();
    }

    // INSERTAR
    public boolean insertar(String identificacion, String fecha, int codigod, String observaciones, int estado) {

        String sql = "INSERT INTO registro_estudiante (identificacion_estudiante, fecha_nac_persona, codigod, observaciones, estado) VALUES (?, ?, ?, ?, ?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, identificacion);
            ps.setString(2, fecha);
            ps.setInt(3, codigod);
            ps.setString(4, observaciones);
            ps.setInt(5, estado);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {

            System.out.println("Error insertar registro: " + e.getMessage());
            return false;

        }
    }

    // BUSCAR
    public ResultSet buscarPorId(int id) {

        String sql = "SELECT * FROM registro_estudiante WHERE idregistro = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error buscar registro: " + e.getMessage());
            return null;
        }
    }

    // LISTAR
    public ResultSet listar() {

        String sql = """
            SELECT r.idregistro,
                   r.identificacion_estudiante,
                   r.fecha_nac_persona,
                   d.nombre,
                   r.observaciones,
                   r.estado
            FROM registro_estudiante r
            JOIN diagnostico d ON r.codigod = d.codigod;
        """;

        try {

            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();

        } catch (SQLException e) {

            System.out.println("Error listar registros: " + e.getMessage());
            return null;

        }
    }

    // ACTUALIZAR
    public boolean actualizar(int id, String identificacion, String fecha,
                              int codigod, String observaciones, int estado) {

        String sql = """
            UPDATE registro_estudiante 
            SET identificacion_estudiante = ?,
                fecha_nac_persona = ?,
                codigod = ?,
                observaciones = ?,
                estado = ?
            WHERE idregistro = ?
        """;

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, identificacion);
            ps.setString(2, fecha);
            ps.setInt(3, codigod);
            ps.setString(4, observaciones);
            ps.setInt(5, estado);
            ps.setInt(6, id);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {

            System.out.println("Error actualizar registro: " + e.getMessage());
            return false;

        }
    }

    // INHABILITAR
    public boolean inhabilitar(int id) {

        String sql = "UPDATE registro_estudiante SET estado = 0 WHERE idregistro = ?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {

            System.out.println("Error inhabilitar registro: " + e.getMessage());
            return false;

        }
    }
}