package Models;

import java.util.ArrayList;
import java.util.List;

public class Errores {
    private String mensaje;
    private int linea;
    private int columna;
    private String tipo;
    private String contexto;
    
    // Lista estática para almacenar todos los errores
    private static List<Errores> listaErrores = new ArrayList<>();

    public Errores(String mensaje, int linea, int columna) {
        this.mensaje = mensaje;
        this.linea = linea;
        this.columna = columna;
        this.tipo = "ERROR";
        this.contexto = "";
    }
    
    public Errores(String mensaje, int linea, int columna, String tipo, String contexto) {
        this.mensaje = mensaje;
        this.linea = linea;
        this.columna = columna;
        this.tipo = tipo;
        this.contexto = contexto;
    }

    // Getters existentes
    public String getMensaje() {
        return mensaje;
    }

    public int getLinea() {
        return linea;
    }

    public int getColumna() {
        return columna;
    }
    
    // Nuevos getters
    public String getTipo() {
        return tipo;
    }
    
    public String getContexto() {
        return contexto;
    }
    
    // Métodos estáticos para manejar la lista de errores
    public static void agregarError(String mensaje, int linea, int columna, String tipo, String contexto) {
        Errores nuevoError = new Errores(mensaje, linea, columna, tipo, contexto);
        listaErrores.add(nuevoError);
    }
    
    public static void agregarError(String mensaje, int linea, int columna) {
        agregarError(mensaje, linea, columna, "ERROR", "AFD");
    }
    
    public static void agregarErrorAFD(String mensaje, String contexto) {
        agregarError(mensaje, 0, 0, "ERROR_AFD", contexto);
    }
    
    public static List<Errores> getListaErrores() {
        return new ArrayList<>(listaErrores);
    }
    
    public static void limpiarErrores() {
        listaErrores.clear();
    }
    
    public static boolean hayErrores() {
        return !listaErrores.isEmpty();
    }
    
    public static int cantidadErrores() {
        return listaErrores.size();
    }
    
    public static void mostrarTodosLosErrores() {
        if (listaErrores.isEmpty()) {
            System.out.println("No hay errores registrados.");
            return;
        }
        
        System.out.println("=== LISTA DE ERRORES ===");
        for (int i = 0; i < listaErrores.size(); i++) {
            Errores error = listaErrores.get(i);
            System.out.println("Error " + (i + 1) + ":");
            System.out.println("  Tipo: " + error.getTipo());
            System.out.println("  Mensaje: " + error.getMensaje());
            if (error.getLinea() > 0 || error.getColumna() > 0) {
                System.out.println("  Posición: Línea " + error.getLinea() + ", Columna " + error.getColumna());
            }
            System.out.println("  Contexto: " + error.getContexto());
            System.out.println();
        }
    }
    
    public static void mostrarResumenErrores() {
        if (listaErrores.isEmpty()) {
            System.out.println("? No hay errores registrados.");
            return;
        }
        
        System.out.println("? Se encontraron " + listaErrores.size() + " errores:");
        for (int i = 0; i < listaErrores.size(); i++) {
            Errores error = listaErrores.get(i);
            System.out.println("  " + (i + 1) + ". [" + error.getTipo() + "] " + error.getMensaje());
        }
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(tipo).append("] ");
        sb.append(mensaje);
        if (linea > 0 || columna > 0) {
            sb.append(" (Línea: ").append(linea).append(", Columna: ").append(columna).append(")");
        }
        if (!contexto.isEmpty()) {
            sb.append(" - Contexto: ").append(contexto);
        }
        return sb.toString();
    }
}