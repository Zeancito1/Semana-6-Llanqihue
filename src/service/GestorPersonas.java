package service;

import exception.DatoInvalidoException;
import model.Persona;
import util.Validador;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Administra la colección de personas vinculadas a la agencia
 * (clientes, guías, operadores y proveedores) y ofrece búsquedas y filtros.
 */
public class GestorPersonas {

    private final List<Persona> personas = new ArrayList<>();

    /** Agrega una persona evitando duplicados por RUT. */
    public void agregar(Persona persona) throws DatoInvalidoException {
        if (persona == null) {
            throw new DatoInvalidoException("No se puede agregar una persona nula.");
        }
        Persona existente = buscarPorRut(persona.getRut());
        if (existente != null) {
            throw new DatoInvalidoException("RUT duplicado: " + persona.getRut()
                    + " ya está registrado (" + existente.getNombreCompleto() + ").");
        }
        personas.add(persona);
    }

    /** Devuelve todas las personas ordenadas por nombre (copia, no la lista interna). */
    public List<Persona> listarTodas() {
        List<Persona> copia = new ArrayList<>(personas);
        copia.sort(Comparator.comparing(Persona::getNombreCompleto, String.CASE_INSENSITIVE_ORDER));
        return copia;
    }

    /** Busca una persona por RUT exacto (con o sin puntos). Retorna null si no existe. */
    public Persona buscarPorRut(String rut) {
        String buscado = Validador.limpiarRut(rut);
        for (Persona p : personas) {
            if (Validador.limpiarRut(p.getRut()).equals(buscado)) {
                return p;
            }
        }
        return null;
    }

    /** Busca personas cuyo nombre completo contenga el texto indicado (sin distinguir mayúsculas ni tildes). */
    public List<Persona> buscarPorNombre(String texto) {
        List<Persona> resultado = new ArrayList<>();
        if (texto == null || texto.trim().isEmpty()) {
            return resultado;
        }
        String patron = normalizar(texto);
        for (Persona p : personas) {
            if (normalizar(p.getNombreCompleto()).contains(patron)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /** Filtra por tipo: "cliente", "guia", "operador" o "proveedor" (con o sin tilde). */
    public List<Persona> filtrarPorTipo(String tipo) {
        List<Persona> resultado = new ArrayList<>();
        if (tipo == null) {
            return resultado;
        }
        String buscado = normalizar(tipo);
        for (Persona p : personas) {
            if (normalizar(p.getTipo()).equals(buscado)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /** Filtra por comuna de la dirección (sin distinguir mayúsculas ni tildes). */
    public List<Persona> filtrarPorComuna(String comuna) {
        List<Persona> resultado = new ArrayList<>();
        if (comuna == null) {
            return resultado;
        }
        String buscada = normalizar(comuna);
        for (Persona p : personas) {
            if (normalizar(p.getDireccion().getComuna()).equals(buscada)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /** Cantidad de personas registradas por tipo. */
    public Map<String, Integer> contarPorTipo() {
        Map<String, Integer> conteo = new LinkedHashMap<>();
        for (Persona p : personas) {
            conteo.merge(p.getTipo(), 1, Integer::sum);
        }
        return conteo;
    }

    public int total() {
        return personas.size();
    }

    private String normalizar(String texto) {
        return Normalizer.normalize(texto.trim().toLowerCase(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
    }
}
