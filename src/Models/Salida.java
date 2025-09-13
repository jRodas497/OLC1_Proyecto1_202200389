package Models;
import Models.Abstractas.Instruccion;
import java.util.ArrayList;

public class Salida {
    // Lista para la salida de consola
    public static ArrayList<String> salidaConsola = new ArrayList<>();

    // Listas para tokens con detalles
    public static ArrayList<String> tokens = new ArrayList<>();
    public static ArrayList<Integer> filas = new ArrayList<>();
    public static ArrayList<Integer> columnas = new ArrayList<>();
    public static ArrayList<String> tipos = new ArrayList<>();

    // Lista para errores con detalles
    public static ArrayList<String> errores = new ArrayList<>();
    public static ArrayList<Integer> erroresLineas = new ArrayList<>();
    public static ArrayList<Integer> erroresColumnas = new ArrayList<>();
    public static ArrayList<String> erroresTokens = new ArrayList<>();

    // Lista para agregar instrucciones
    public static ArrayList<Instruccion> instrucciones = new ArrayList<>();

    public static void agregarError(String mensaje, int linea, int columna, String token) {
        errores.add(mensaje);
        erroresLineas.add(linea);
        erroresColumnas.add(columna);
        erroresTokens.add(token);
    }

    public static void limpiarErrores() {
        errores.clear();
        erroresLineas.clear();
        erroresColumnas.clear();
        erroresTokens.clear();
    }

    public static void limpiarSalida() {
        salidaConsola.clear();
    }

    public static void limpiarTokens() {
        tokens.clear();
        filas.clear();
        columnas.clear();
        tipos.clear();
    }
}