package model;

import exception.DatoInvalidoException;
import util.Validador;

/**
 * Representa a un guía turístico de la agencia.
 * Hereda de Persona y agrega datos propios del rol.
 */
public class GuiaTuristico extends Persona {

    private String idioma;
    private int aniosExperiencia;

    public GuiaTuristico(String rut, String nombre, String apellido,
                         String telefono, String correo, Direccion direccion,
                         String idioma, int aniosExperiencia) throws DatoInvalidoException {
        super(rut, nombre, apellido, telefono, correo, direccion);
        setIdioma(idioma);
        setAniosExperiencia(aniosExperiencia);
    }

    @Override
    public String getTipo() {
        return "Guía";
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) throws DatoInvalidoException {
        this.idioma = Validador.texto(idioma, "idioma");
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) throws DatoInvalidoException {
        this.aniosExperiencia = Validador.enteroNoNegativo(aniosExperiencia, "años de experiencia");
    }

    @Override
    public String toString() {
        return "[Guía turístico] " + super.toString()
                + " | Idioma: " + idioma
                + " | Años de experiencia: " + aniosExperiencia;
    }
}
