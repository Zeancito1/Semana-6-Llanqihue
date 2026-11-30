package service;

import exception.DatoInvalidoException;
import model.Cliente;
import model.Direccion;
import model.GuiaTuristico;
import model.Operador;
import model.Persona;
import model.Proveedor;
import util.Validador;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Lee un archivo CSV (separador coma) y carga las personas en un {@link GestorPersonas}.
 *
 * Formato de cada línea (12 columnas):
 * tipo,rut,nombre,apellido,telefono,correo,calle,numero,comuna,region,dato1,dato2
 *   CLIENTE   -> dato1 = nacionalidad,      dato2 = tipo de tour de interés
 *   GUIA      -> dato1 = idioma,            dato2 = años de experiencia
 *   OPERADOR  -> dato1 = tipo de servicio,  dato2 = zona
 *   PROVEEDOR -> dato1 = rubro,             dato2 = tarifa base (CLP)
 */
public class CargadorCsv {

    private static final int COLUMNAS_ESPERADAS = 12;

    public ResultadoCarga cargar(String ruta, GestorPersonas gestor) throws IOException {
        ResultadoCarga resultado = new ResultadoCarga();
        Path archivo = Paths.get(ruta);

        try (BufferedReader lector = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            String linea;
            int numeroLinea = 0;
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;
                if (numeroLinea == 1 || linea.trim().isEmpty() || linea.startsWith("#")) {
                    continue; // encabezado, líneas vacías y comentarios
                }
                try {
                    gestor.agregar(crearPersona(linea));
                    resultado.registrarCargado();
                } catch (DatoInvalidoException e) {
                    resultado.registrarError(numeroLinea, e.getMessage());
                }
            }
        } catch (NoSuchFileException e) {
            throw new FileNotFoundException("No se encontró el archivo: " + ruta);
        }
        return resultado;
    }

    private Persona crearPersona(String linea) throws DatoInvalidoException {
        String[] c = linea.split(",", -1);
        if (c.length != COLUMNAS_ESPERADAS) {
            throw new DatoInvalidoException("Se esperaban " + COLUMNAS_ESPERADAS
                    + " columnas y se encontraron " + c.length + ".");
        }
        String tipo = Validador.texto(c[0], "tipo").toUpperCase();

        // Composición: la Direccion se crea y se entrega a la Persona.
        Direccion direccion = new Direccion(c[6], Validador.enteroNoNegativo(c[7], "número de dirección"), c[8], c[9]);

        switch (tipo) {
            case "CLIENTE":
                return new Cliente(c[1], c[2], c[3], c[4], c[5], direccion, c[10], c[11]);
            case "GUIA":
                return new GuiaTuristico(c[1], c[2], c[3], c[4], c[5], direccion, c[10],
                        Validador.enteroNoNegativo(c[11], "años de experiencia"));
            case "OPERADOR":
                return new Operador(c[1], c[2], c[3], c[4], c[5], direccion, c[10], c[11]);
            case "PROVEEDOR":
                return new Proveedor(c[1], c[2], c[3], c[4], c[5], direccion, c[10],
                        Validador.enteroNoNegativo(c[11], "tarifa base"));
            default:
                throw new DatoInvalidoException("Tipo de persona desconocido: '" + c[0] + "'.");
        }
    }
}
