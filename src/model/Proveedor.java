package model;

import exception.DatoInvalidoException;
import util.Validador;

/**
 * Representa a un proveedor de la agencia (transporte, alimentación, etc.).
 * Hereda de Persona y agrega datos propios del rol.
 */
public class Proveedor extends Persona {

    private String rubro;
    private int tarifaBase; // en pesos chilenos

    public Proveedor(String rut, String nombre, String apellido,
                     String telefono, String correo, Direccion direccion,
                     String rubro, int tarifaBase) throws DatoInvalidoException {
        super(rut, nombre, apellido, telefono, correo, direccion);
        setRubro(rubro);
        setTarifaBase(tarifaBase);
    }

    @Override
    public String getTipo() {
        return "Proveedor";
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) throws DatoInvalidoException {
        this.rubro = Validador.texto(rubro, "rubro");
    }

    public int getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(int tarifaBase) throws DatoInvalidoException {
        this.tarifaBase = Validador.enteroNoNegativo(tarifaBase, "tarifa base");
    }

    @Override
    public String toString() {
        return "[Proveedor] " + super.toString()
                + " | Rubro: " + rubro
                + " | Tarifa base: $" + tarifaBase;
    }
}
