package modelo;

public class TipoPersona {

    private int codigotp;
    private String nombretp;
    private String descripciontp;
    private int estado;

    public int getCodigotp() {
        return codigotp;
    }

    public void setCodigotp(int codigotp) {
        this.codigotp = codigotp;
    }

    public String getNombretp() {
        return nombretp;
    }

    public void setNombretp(String nombretp) {
        this.nombretp = nombretp;
    }

    public String getDescripciontp() {
        return descripciontp;
    }

    public void setDescripciontp(String descripciontp) {
        this.descripciontp = descripciontp;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
}