package service;

import java.util.ArrayList;
import java.util.List;

/** Resumen de una carga de archivo: cuántos registros entraron y qué líneas fallaron. */
public class ResultadoCarga {

    private int cargados;
    private final List<String> errores = new ArrayList<>();

    public void registrarCargado() {
        cargados++;
    }

    public void registrarError(int numeroLinea, String motivo) {
        errores.add("Línea " + numeroLinea + ": " + motivo);
    }

    public int getCargados() {
        return cargados;
    }

    public List<String> getErrores() {
        return errores;
    }

    @Override
    public String toString() {
        return "ResultadoCarga{cargados=" + cargados + ", errores=" + errores.size() + "}";
    }
}
