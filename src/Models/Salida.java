package Models;
import java.util.ArrayList;

public class Salida {
    public static ArrayList<String> salidaConsola = new ArrayList<>();

    public static ArrayList<String> tokens = new ArrayList<>();
    public static ArrayList<Integer> filas = new ArrayList<>();
    public static ArrayList<Integer> columnas = new ArrayList<>();
    public static ArrayList<String> tipos = new ArrayList<>();

    // Lista para errores con detalles
    public static ArrayList<String> errores = new ArrayList<>();
    public static ArrayList<Integer> erroresLineas = new ArrayList<>();
    public static ArrayList<Integer> erroresColumnas = new ArrayList<>();
    public static ArrayList<String> erroresTokens = new ArrayList<>();

    public static void agregarError(String mensaje, int linea, int columna, String token) {
        errores.add(mensaje);
        erroresLineas.add(linea);
        erroresColumnas.add(columna);
        erroresTokens.add(token);
    }    
}