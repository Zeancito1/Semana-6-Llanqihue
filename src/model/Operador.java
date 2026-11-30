package model;

import exception.DatoInvalidoException;
import util.Validador;

/**
 * Representa a un operador local que presta servicios turísticos
 * (paseos lacustres, excursiones, rutas gastronómicas, etc.).
 * Hereda de Persona y agrega datos propios del rol.
 */
public class Operador extends Persona {

    private String tipoServicio;
    private String zona;

    public Operador(String rut, String nombre, String apellido,
                    String telefono, String correo, Direccion direccion,
                    String tipoServicio, String zona) throws DatoInvalidoException {
        super(rut, nombre, apellido, telefono, correo, direccion);
        setTipoServicio(tipoServicio);
        setZona(zona);
    }

    @Override
    public String getTipo() {
        return "Operador";
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) throws DatoInvalidoException {
        this.tipoServicio = Validador.texto(tipoServicio, "tipo de servicio");
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) throws DatoInvalidoException {
        this.zona = Validador.texto(zona, "zona");
    }

    @Override
    public String toString() {
        return "[Operador] " + super.toString()
                + " | Servicio: " + tipoServicio
                + " | Zona: " + zona;
    }
}
