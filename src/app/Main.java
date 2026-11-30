package app;

import model.Persona;
import service.CargadorCsv;
import service.GestorPersonas;
import service.ResultadoCarga;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Clase principal de Llanquihue Tour.
 * Carga el archivo CSV, muestra los datos por consola y ofrece búsquedas y filtros.
 *
 * Uso: ejecutar Main (opcionalmente con la ruta de un CSV como argumento).
 * Por defecto lee data/personas.csv.
 */
public class Main {

    private static final String RUTA_POR_DEFECTO = "data/personas.csv";

    public static void main(String[] args) {
        // Salida en UTF-8 para que se vean bien tildes y ñ en la consola.
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        String ruta = (args.length > 0) ? args[0] : RUTA_POR_DEFECTO;
        GestorPersonas gestor = new GestorPersonas();

        System.out.println("==============================================");
        System.out.println("   LLANQUIHUE TOUR - Gestión de personas");
        System.out.println("==============================================");

        try {
            ResultadoCarga resultado = new CargadorCsv().cargar(ruta, gestor);
            System.out.println("Archivo leído: " + ruta);
            System.out.println("Registros cargados correctamente: " + resultado.getCargados());
            if (!resultado.getErrores().isEmpty()) {
                System.out.println("Registros rechazados: " + resultado.getErrores().size());
                resultado.getErrores().forEach(e -> System.out.println("  - " + e));
            }
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: " + e.getMessage());
            System.out.println("Ejecute el programa desde la carpeta raíz del proyecto o indique la ruta del CSV.");
            return;
        } catch (IOException e) {
            System.out.println("ERROR al leer el archivo: " + e.getMessage());
            return;
        }

        try (Scanner entrada = new Scanner(System.in, StandardCharsets.UTF_8)) {
            ejecutarMenu(gestor, entrada);
        }
    }

    private static void ejecutarMenu(GestorPersonas gestor, Scanner entrada) {
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            String opcion = entrada.hasNextLine() ? entrada.nextLine().trim() : "0";
            System.out.println();
            switch (opcion) {
                case "1":
                    mostrar("Listado completo (ordenado por nombre)", gestor.listarTodas());
                    break;
                case "2":
                    Persona p = gestor.buscarPorRut(pedir(entrada, "RUT (ej: 12.345.678-5): "));
                    if (p == null) {
                        System.out.println("No se encontró ninguna persona con ese RUT.");
                    } else {
                        System.out.println(p);
                    }
                    break;
                case "3":
                    mostrar("Resultado de la búsqueda por nombre",
                            gestor.buscarPorNombre(pedir(entrada, "Nombre o parte del nombre: ")));
                    break;
                case "4":
                    mostrar("Filtro por tipo",
                            gestor.filtrarPorTipo(pedir(entrada, "Tipo (cliente / guia / operador / proveedor): ")));
                    break;
                case "5":
                    mostrar("Filtro por comuna",
                            gestor.filtrarPorComuna(pedir(entrada, "Comuna (ej: Puerto Varas): ")));
                    break;
                case "6":
                    mostrarResumen(gestor);
                    break;
                case "0":
                    continuar = false;
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opción inválida. Ingrese un número del menú.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("--------------- MENÚ ---------------");
        System.out.println("1. Listar todas las personas");
        System.out.println("2. Buscar por RUT");
        System.out.println("3. Buscar por nombre");
        System.out.println("4. Filtrar por tipo (cliente / guía / operador / proveedor)");
        System.out.println("5. Filtrar por comuna");
        System.out.println("6. Ver resumen");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static String pedir(Scanner entrada, String mensaje) {
        System.out.print(mensaje);
        return entrada.hasNextLine() ? entrada.nextLine() : "";
    }

    private static void mostrar(String titulo, List<Persona> lista) {
        System.out.println("=== " + titulo + " (" + lista.size() + ") ===");
        if (lista.isEmpty()) {
            System.out.println("Sin resultados.");
            return;
        }
        for (Persona persona : lista) {
            System.out.println(persona);
        }
    }

    private static void mostrarResumen(GestorPersonas gestor) {
        System.out.println("=== Resumen ===");
        System.out.println("Total de personas registradas: " + gestor.total());
        for (Map.Entry<String, Integer> e : gestor.contarPorTipo().entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }
    }
}
