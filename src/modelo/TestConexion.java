package modelo;

import conexion.ConexionBD;
import java.sql.Connection;

public class TestConexion {

    public static void main(String[] args) {

        Connection con = ConexionBD.conectar();

        if (con != null) {

            System.out.println("Conexion correcta");

        } else {

            System.out.println("Conexion incorrecta");

        }

    }

}