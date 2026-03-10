package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DetalleRegistroDAO {

    public boolean insertar(
            int idregistro,
            String fecha,
            String hora,
            String criterio,
            int codorient,
            String personaRealiza,
            String observaciones) {

        try {

            Connection con = ConexionBD.conectar();

            String sql = "INSERT INTO detalle_registro "
                    + "(idregistro, fecha, hora, criterio_alerta, codorient, persona_realiza, observaciones) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idregistro);
            ps.setString(2, fecha);
            ps.setString(3, hora);
            ps.setString(4, criterio);
            ps.setInt(5, codorient);
            ps.setString(6, personaRealiza);
            ps.setString(7, observaciones);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        
    }

    public ResultSet buscarPorId(int id) {
        try {

            Connection con = ConexionBD.conectar();

            String sql = "SELECT * FROM detalle_registro WHERE codigodetalle = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ResultSet listar() {

        try {

            Connection con = ConexionBD.conectar();

            String sql = "SELECT d.codigodetalle, d.idregistro, r.identificacion_estudiante, "
                    + "d.fecha, d.hora, d.criterio_alerta, "
                    + "o.nombreori, d.persona_realiza, d.observaciones "
                    + "FROM detalle_registro d "
                    + "JOIN registro_estudiante r ON d.idregistro = r.idregistro "
                    + "JOIN orientaciones_clinicas o ON d.codorient = o.codorient";

            PreparedStatement ps = con.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean actualizar(
            int idDetalle,
            String fecha,
            String hora,
            int codorient,
            String observaciones,
            int estado) {

        try {

            Connection con = ConexionBD.conectar();

            String sql = "UPDATE detalle_registro SET "
                    + "fecha=?, hora=?, codorient=?, observaciones=? "
                    + "WHERE codigodetalle=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, fecha);
            ps.setString(2, hora);
            ps.setInt(3, codorient);
            ps.setString(4, observaciones);
            ps.setInt(5, idDetalle);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
