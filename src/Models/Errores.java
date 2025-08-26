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
    
    // Errores específicos para gestión de autómatas
    public static void agregarErrorGestor(String mensaje, String contexto) {
        agregarError(mensaje, 0, 0, "ERROR_GESTOR", contexto);
    }
    
    public static void agregarErrorAutomataPila(String mensaje, String contexto) {
        agregarError(mensaje, 0, 0, "ERROR_AP", contexto);
    }
    
    public static void agregarErrorRegistro(String mensaje, String tipoAutomata) {
        agregarError(mensaje, 0, 0, "ERROR_REGISTRO", "Registro " + tipoAutomata);
    }
    
    public static void agregarAdvertenciaGestor(String mensaje, String contexto) {
        agregarError(mensaje, 0, 0, "ADVERTENCIA_GESTOR", contexto);
    }
    
    // Errores específicos para las funciones del lenguaje
    public static void agregarErrorVerAutomatas(String mensaje) {
        agregarError(mensaje, 0, 0, "ERROR_VER_AUTOMATAS", "Función verAutomatas()");
    }
    
    public static void agregarErrorDesc(String mensaje, String nombreAutomata) {
        agregarError(mensaje, 0, 0, "ERROR_DESC", "Función desc(" + nombreAutomata + ")");
    }
    
    public static void agregarErrorAutomataNoEncontrado(String nombreAutomata) {
        agregarError("No se encontró ningún autómata con el nombre '" + nombreAutomata + "'", 
                    0, 0, "ERROR_AUTOMATA_NO_ENCONTRADO", "Búsqueda de autómata");
    }
    
    public static void agregarAdvertenciaAutomatasDuplicados(String nombreAutomata) {
        agregarError("Existen dos autómatas con el mismo nombre '" + nombreAutomata + "'", 
                    0, 0, "ADVERTENCIA_DUPLICADOS", "Gestión de autómatas");
    }
    
    public static void agregarErrorNombreVacio() {
        agregarError("El nombre del autómata no puede estar vacío", 
                    0, 0, "ERROR_NOMBRE_VACIO", "Validación de parámetros");
    }
    
    // Métodos que imprimen Y registran errores al mismo tiempo
    public static void mostrarYRegistrarErrorNombreVacio() {
        String mensaje = "? Error: El nombre del autómata no puede estar vacío";
        System.err.println(mensaje);
        agregarErrorNombreVacio();
    }
    
    public static void mostrarYRegistrarErrorAutomataNoEncontrado(String nombreAutomata) {
        String mensaje = "? Error: No se encontró ningún autómata con el nombre '" + nombreAutomata + "'";
        System.err.println(mensaje);
        agregarErrorAutomataNoEncontrado(nombreAutomata);
    }
    
    public static void mostrarYRegistrarAdvertenciaDuplicados(String nombreAutomata) {
        String mensaje = "? Advertencia: Existen dos autómatas con el mismo nombre '" + nombreAutomata + "'. Mostrando ambos:";
        System.out.println(mensaje);
        agregarAdvertenciaAutomatasDuplicados(nombreAutomata);
    }
    
    public static void mostrarYRegistrarErrorRegistro(String mensaje, String tipoAutomata) {
        String mensajeCompleto = "? Error: " + mensaje;
        System.err.println(mensajeCompleto);
        agregarErrorRegistro(mensaje, tipoAutomata);
    }
    
    // Métodos específicos para mostrar errores de funciones
    public static void mostrarErroresFunciones() {
        List<Errores> erroresFunciones = new ArrayList<>();
        for (Errores error : listaErrores) {
            String tipo = error.getTipo();
            if (tipo.contains("VER_AUTOMATAS") || tipo.contains("DESC") || 
                tipo.contains("AUTOMATA_NO_ENCONTRADO") || tipo.contains("NOMBRE_VACIO") ||
                tipo.contains("DUPLICADOS") || tipo.contains("REGISTRO")) {
                erroresFunciones.add(error);
            }
        }
        
        if (erroresFunciones.isEmpty()) {
            System.out.println("? No hay errores en las funciones del lenguaje.");
            return;
        }
        
        System.out.println("=== ERRORES EN FUNCIONES DEL LENGUAJE ===");
        for (int i = 0; i < erroresFunciones.size(); i++) {
            Errores error = erroresFunciones.get(i);
            System.out.println((i + 1) + ". [" + error.getTipo() + "] " + error.getMensaje());
            System.out.println("   Contexto: " + error.getContexto());
        }
        System.out.println("==========================================");
    }
    
    public static boolean hayErroresFunciones() {
        for (Errores error : listaErrores) {
            String tipo = error.getTipo();
            if (tipo.contains("VER_AUTOMATAS") || tipo.contains("DESC") || 
                tipo.contains("AUTOMATA_NO_ENCONTRADO") || tipo.contains("NOMBRE_VACIO") ||
                tipo.contains("DUPLICADOS") || tipo.contains("REGISTRO")) {
                return true;
            }
        }
        return false;
    }
    
    public static void limpiarErroresFunciones() {
        listaErrores.removeIf(error -> {
            String tipo = error.getTipo();
            return tipo.contains("VER_AUTOMATAS") || tipo.contains("DESC") || 
                   tipo.contains("AUTOMATA_NO_ENCONTRADO") || tipo.contains("NOMBRE_VACIO") ||
                   tipo.contains("DUPLICADOS") || tipo.contains("REGISTRO");
        });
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
    
    // Métodos para obtener errores específicos por tipo
    public static List<Errores> getErroresAFD() {
        List<Errores> erroresAFD = new ArrayList<>();
        for (Errores error : listaErrores) {
            if (error.getTipo().contains("AFD")) {
                erroresAFD.add(error);
            }
        }
        return erroresAFD;
    }
    
    public static List<Errores> getErroresGestor() {
        List<Errores> erroresGestor = new ArrayList<>();
        for (Errores error : listaErrores) {
            if (error.getTipo().contains("GESTOR") || error.getTipo().contains("REGISTRO")) {
                erroresGestor.add(error);
            }
        }
        return erroresGestor;
    }
    
    public static List<Errores> getErroresAutomataPila() {
        List<Errores> erroresAP = new ArrayList<>();
        for (Errores error : listaErrores) {
            if (error.getTipo().contains("AP")) {
                erroresAP.add(error);
            }
        }
        return erroresAP;
    }
    
    public static boolean hayErroresGestor() {
        return !getErroresGestor().isEmpty();
    }
    
    public static boolean hayErroresAFD() {
        return !getErroresAFD().isEmpty();
    }
    
    public static boolean hayErroresAutomataPila() {
        return !getErroresAutomataPila().isEmpty();
    }
    
    public static void mostrarErroresPorTipo(String tipo) {
        List<Errores> erroresFiltrados = new ArrayList<>();
        for (Errores error : listaErrores) {
            if (error.getTipo().contains(tipo.toUpperCase())) {
                erroresFiltrados.add(error);
            }
        }
        
        if (erroresFiltrados.isEmpty()) {
            System.out.println("? No hay errores del tipo: " + tipo);
            return;
        }
        
        System.out.println("=== ERRORES DEL TIPO: " + tipo.toUpperCase() + " ===");
        for (int i = 0; i < erroresFiltrados.size(); i++) {
            Errores error = erroresFiltrados.get(i);
            System.out.println((i + 1) + ". " + error.getMensaje());
            System.out.println("   Contexto: " + error.getContexto());
        }
        System.out.println("==============================================");
    }
}