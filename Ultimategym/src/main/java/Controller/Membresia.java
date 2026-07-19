package Controller;

import java.io.Serializable;
import java.util.Date;

public class Membresia implements Serializable {
    private int idMembresia;
    private EstadoMembresia estado;
    private Date fechaInicio;
    private Date fechaFin;
    private double costo;

    public Membresia() {}

    public int getIdMembresia() { return idMembresia; }
    public void setIdMembresia(int idMembresia) { this.idMembresia = idMembresia; }

    public EstadoMembresia getEstado() { return estado; }
    public void setEstado(EstadoMembresia estado) { this.estado = estado; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }

    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }
}
