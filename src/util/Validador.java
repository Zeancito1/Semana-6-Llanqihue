package util;

import exception.DatoInvalidoException;

/**
 * Utilidades de validación reutilizables por todas las clases del modelo.
 */
public final class Validador {

    private Validador() {
        // Clase utilitaria: no se instancia.
    }

    /** Valida que el texto no sea nulo ni vacío y lo devuelve sin espacios sobrantes. */
    public static String texto(String valor, String campo) throws DatoInvalidoException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DatoInvalidoException("El campo '" + campo + "' no puede estar vacío.");
        }
        return valor.trim();
    }

    /** Texto opcional: si viene nulo lo transforma en cadena vacía. */
    public static String textoOpcional(String valor) {
        return (valor == null) ? "" : valor.trim();
    }

    /** Quita puntos y espacios del RUT y lo deja en mayúscula (ej: 12345678-5). */
    public static String limpiarRut(String rut) {
        return (rut == null) ? "" : rut.replace(".", "").replace(" ", "").toUpperCase();
    }

    /**
     * Valida un RUT chileno (formato y dígito verificador) y lo devuelve
     * con puntos, por ejemplo 12.345.678-5.
     */
    public static String rut(String valor) throws DatoInvalidoException {
        String limpio = limpiarRut(texto(valor, "RUT"));
        if (!limpio.matches("\\d{7,8}-[\\dK]")) {
            throw new DatoInvalidoException("RUT con formato inválido: '" + valor + "' (use 12.345.678-5).");
        }
        String[] partes = limpio.split("-");
        if (!calcularDigitoVerificador(partes[0]).equals(partes[1])) {
            throw new DatoInvalidoException("RUT con dígito verificador incorrecto: '" + valor + "'.");
        }
        return formatearRut(partes[0], partes[1]);
    }

    private static String formatearRut(String cuerpo, String dv) {
        StringBuilder sb = new StringBuilder();
        int contador = 0;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            sb.insert(0, cuerpo.charAt(i));
            contador++;
            if (contador % 3 == 0 && i > 0) {
                sb.insert(0, '.');
            }
        }
        return sb + "-" + dv;
    }

    private static String calcularDigitoVerificador(String cuerpo) {
        int suma = 0;
        int multiplicador = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(cuerpo.charAt(i)) * multiplicador;
            multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
        }
        int resto = 11 - (suma % 11);
        if (resto == 11) {
            return "0";
        }
        return (resto == 10) ? "K" : String.valueOf(resto);
    }

    /** Valida un correo electrónico simple. */
    public static String correo(String valor) throws DatoInvalidoException {
        String limpio = texto(valor, "correo");
        if (!limpio.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            throw new DatoInvalidoException("Correo inválido: '" + valor + "'.");
        }
        return limpio;
    }

    /** Valida un teléfono: entre 8 y 11 dígitos, con + inicial opcional (se aceptan espacios). */
    public static String telefono(String valor) throws DatoInvalidoException {
        String limpio = texto(valor, "teléfono");
        if (!limpio.replace(" ", "").matches("\\+?\\d{8,11}")) {
            throw new DatoInvalidoException("Teléfono inválido: '" + valor + "'.");
        }
        return limpio;
    }

    /** Convierte un texto a entero y valida que no sea negativo. */
    public static int enteroNoNegativo(String valor, String campo) throws DatoInvalidoException {
        try {
            return enteroNoNegativo(Integer.parseInt(texto(valor, campo)), campo);
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("El campo '" + campo + "' debe ser un número entero: '" + valor + "'.");
        }
    }

    /** Valida un número entero ya convertido. */
    public static int enteroNoNegativo(int valor, String campo) throws DatoInvalidoException {
        if (valor < 0) {
            throw new DatoInvalidoException("El campo '" + campo + "' no puede ser negativo.");
        }
        return valor;
    }
}
