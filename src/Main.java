import Models.AFD;
import Models.Errores;
import Vistas.MainView;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.BufferedReader;
import java.io.StringReader;
import Parser.Scanner;
import Parser.Parser;
import java_cup.runtime.Symbol;

public class Main {

    public static void main(String[] args) {
        // Hacer Pruebas en Consola de Inputs de Prueba

        // Lista de archivos a procesar
        String[] archivosAFD = {
            "Inputs/afd_comentarios_completos.txt"
            //"Inputs/afd_con_comentarios.txt",
            //"Inputs/afd_con_errores.txt",
            //"Inputs/afd_ejemplo.txt",
            //"Inputs/afd_errores_validacion.txt",
            //"Inputs/afd_errores_transiciones_duplicadas.txt"
        };

        System.out.println("=".repeat(70));
        System.out.println("SISTEMA DE PROCESAMIENTO DE AUTÓMATAS FINITOS DETERMINISTAS (AFD)");
        System.out.println("=".repeat(70));

        for (String archivo : archivosAFD) {
            procesarArchivoAFD(archivo);
        }

        System.out.println("\n" + "=".repeat(70));
        System.out.println("PROCESAMIENTO COMPLETO");
        System.out.println("=".repeat(70));

        try {
            MainView.main(new String[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Procesa un archivo de AFD y muestra los resultados
     *
     * @param rutaArchivo La ruta del archivo a procesar
     */
    private static void procesarArchivoAFD(String rutaArchivo) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("? PROCESANDO ARCHIVO: " + rutaArchivo);
        System.out.println("=".repeat(60));

        try {
            String contenido = leerArchivoTexto(rutaArchivo);

            if (contenido != null && !contenido.trim().isEmpty()) {
                // Procesar el contenido usando JFlex/CUP
                Scanner scanner = new Scanner(new BufferedReader(new StringReader(contenido)));
                Parser parser = new Parser(scanner);
                Symbol resultado = parser.parse();
                AFD afd = null;
                if (resultado != null && resultado.value instanceof AFD) {
                    afd = (AFD) resultado.value;
                }

                if (afd != null && !Errores.hayErrores()) {
                    System.out.println("? AFD procesado exitosamente");
                    mostrarInformacionAFD(afd);
                } else if (afd != null) {
                    System.out.println("? Se encontraron errores al procesar el AFD:");
                    System.out.println("\nInformación parcial extraída:");
                    mostrarInformacionAFD(afd);
                    System.out.println("\nDetalles de errores encontrados:");
                    Errores.mostrarTodosLosErrores();
                } else {
                    System.err.println("? Error: No se pudo construir el AFD desde el parser.");
                }
            } else {
                System.err.println("? Error: El archivo está vacío o no se pudo leer.");
            }

        } catch (Exception e) {
            System.err.println("? Error inesperado al procesar el archivo: " + e.getMessage());
        }
    }

    /**
     * Muestra la información detallada de un AFD
     *
     * @param afd El autómata a mostrar
     */
    private static void mostrarInformacionAFD(AFD afd) {
        System.out.println("\n? INFORMACIÓN DEL AFD:");
        System.out.println("   Nombre: " + afd.getNombre());
        System.out.println("   Estados (N): " + afd.getEstados());
        System.out.println("   Alfabeto (T): " + afd.getAlfabeto());
        System.out.println("   Estado inicial (I): " + afd.getEstadoInicial());
        System.out.println("   Estados de aceptación (A): " + afd.getEstadosAceptacion());

        if (afd.getTransiciones() != null) {
            System.out.println("   Total de transiciones: " + afd.getTransiciones().getTamaño());
            System.out.println("\n? TRANSICIONES:");
            for (Models.TransicionAFD transicion : afd.getTransiciones()) {
                System.out.println("      " + transicion);
            }
        } else {
            System.out.println("   ? No se pudieron procesar las transiciones");
        }
    }

    /**
     * Lee el contenido completo de un archivo de texto
     *
     * @param rutaArchivo La ruta del archivo a leer
     * @return El contenido del archivo como String, o null si hay error
     */
    private static String leerArchivoTexto(String rutaArchivo) {
        try {
            Path path = Paths.get(rutaArchivo);
            return Files.readString(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("? Error al leer el archivo '" + rutaArchivo + "': " + e.getMessage());
            return null;
        }
    }
}
