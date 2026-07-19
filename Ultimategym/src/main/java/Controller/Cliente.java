package Controller;

import java.io.Serializable;

public class Cliente extends Persona implements Serializable {
    private Membresia membresiaActual;
    private String contactoEmergencia;

    public Cliente() {
        super();
    }

    public Membresia getMembresiaActual() { return membresiaActual; }
    public void setMembresiaActual(Membresia membresiaActual) { this.membresiaActual = membresiaActual; }

    public String getContactoEmergencia() { return contactoEmergencia; }
    public void setContactoEmergencia(String contactoEmergencia) { this.contactoEmergencia = contactoEmergencia; }
}