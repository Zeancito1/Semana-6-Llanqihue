package model;

import exception.DatoInvalidoException;
import util.Validador;

/**
 * Representa una dirección física en la Región de Los Lagos.
 * Se usa por composición dentro de la clase Persona:
 * una Persona "tiene una" Direccion.
 */
public class Direccion {

    private String calle;
    private int numero;
    private String comuna;
    private String region;

    public Direccion(String calle, int numero, String comuna, String region) throws DatoInvalidoException {
        setCalle(calle);
        setNumero(numero);
        setComuna(comuna);
        setRegion(region);
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) throws DatoInvalidoException {
        this.calle = Validador.texto(calle, "calle");
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) throws DatoInvalidoException {
        this.numero = Validador.enteroNoNegativo(numero, "número de dirección");
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) throws DatoInvalidoException {
        this.comuna = Validador.texto(comuna, "comuna");
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) throws DatoInvalidoException {
        this.region = Validador.texto(region, "región");
    }

    @Override
    public String toString() {
        return calle + " " + numero + ", " + comuna + ", " + region;
    }
}
