package model;

import exception.DatoInvalidoException;
import util.Validador;

/**
 * Representa a un cliente de la agencia (turista).
 * Hereda de Persona y agrega datos propios del rol.
 */
public class Cliente extends Persona {

    private String nacionalidad;
    private String tipoTour; // tour de interés (ej: gastronómico, lacustre)

    public Cliente(String rut, String nombre, String apellido,
                   String telefono, String correo, Direccion direccion,
                   String nacionalidad, String tipoTour) throws DatoInvalidoException {
        super(rut, nombre, apellido, telefono, correo, direccion);
        setNacionalidad(nacionalidad);
        setTipoTour(tipoTour);
    }

    @Override
    public String getTipo() {
        return "Cliente";
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) throws DatoInvalidoException {
        this.nacionalidad = Validador.texto(nacionalidad, "nacionalidad");
    }

    public String getTipoTour() {
        return tipoTour;
    }

    public void setTipoTour(String tipoTour) throws DatoInvalidoException {
        this.tipoTour = Validador.texto(tipoTour, "tipo de tour");
    }

    @Override
    public String toString() {
        return "[Cliente] " + super.toString()
                + " | Nacionalidad: " + nacionalidad
                + " | Tour de interés: " + tipoTour;
    }
}
