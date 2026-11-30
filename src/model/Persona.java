package model;

import exception.DatoInvalidoException;
import util.Validador;

/**
 * Clase base que representa a cualquier persona vinculada a Llanquihue Tour
 * (clientes, guías, operadores, proveedores, etc.).
 * Contiene los datos comunes para evitar duplicar información en cada rol.
 *
 * Composición: una Persona contiene un objeto Direccion como atributo.
 * Validación: los setters validan los datos y lanzan DatoInvalidoException.
 */
public class Persona {

    private String rut;
    private String nombre;
    private String apellido; // opcional (las empresas pueden no tener apellido)
    private String telefono;
    private String correo;
    private Direccion direccion; // composición

    public Persona(String rut, String nombre, String apellido,
                   String telefono, String correo, Direccion direccion) throws DatoInvalidoException {
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        setTelefono(telefono);
        setCorreo(correo);
        setDireccion(direccion);
    }

    /** Nombre del rol de la persona. Las clases hijas lo sobrescriben. */
    public String getTipo() {
        return "Persona";
    }

    /** Nombre y apellido juntos, sin espacios sobrantes. */
    public String getNombreCompleto() {
        return (nombre + " " + apellido).trim();
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) throws DatoInvalidoException {
        this.rut = Validador.rut(rut);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws DatoInvalidoException {
        this.nombre = Validador.texto(nombre, "nombre");
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = Validador.textoOpcional(apellido);
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) throws DatoInvalidoException {
        this.telefono = Validador.telefono(telefono);
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) throws DatoInvalidoException {
        this.correo = Validador.correo(correo);
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) throws DatoInvalidoException {
        if (direccion == null) {
            throw new DatoInvalidoException("La persona debe tener una dirección.");
        }
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "RUT: " + rut
                + " | Nombre: " + getNombreCompleto()
                + " | Teléfono: " + telefono
                + " | Correo: " + correo
                + " | Dirección: " + direccion;
    }
}
