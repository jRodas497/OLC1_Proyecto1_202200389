package Gestor;

import Models.*;
import java.util.*;

/**
 * Gestor centralizado para manejar tanto AFDs como Autómatas de Pila
 */
public class GestorAutomatas {
    // Mapas para almacenar los autómatas por nombre
    private static Map<String, AFD> afds = new HashMap<>();
    private static Map<String, AutomataPila> automatasPila = new HashMap<>();
    
    /**
     * Registra un AFD en el gestor
     */
    public static void registrarAFD(AFD afd) {
        if (afd != null && afd.getNombre() != null && !afd.getNombre().isEmpty()) {
            afds.put(afd.getNombre(), afd);
            System.out.println("? AFD '" + afd.getNombre() + "' registrado correctamente");
        } else {
            Errores.mostrarYRegistrarErrorRegistro("No se puede registrar AFD con nombre nulo o vacío", "AFD");
        }
    }
    
    /**
     * Registra un Autómata de Pila en el gestor
     */
    public static void registrarAutomataPila(AutomataPila ap) {
        if (ap != null && ap.getNombre() != null && !ap.getNombre().isEmpty()) {
            automatasPila.put(ap.getNombre(), ap);
            System.out.println("? Autómata de Pila '" + ap.getNombre() + "' registrado correctamente");
        } else {
            Errores.mostrarYRegistrarErrorRegistro("No se puede registrar Autómata de Pila con nombre nulo o vacío", "Autómata de Pila");
        }
    }
    
    /**
     * 4.1 Función verAutomatas() - Lista todos los autómatas creados
     */
    public static void verAutomatas() {
        if (afds.isEmpty() && automatasPila.isEmpty()) {
            System.out.println("\n============================");
            System.out.println("No hay autómatas registrados.");
            System.out.println("============================\n");
            return;
        }

        System.out.println("\n=== LISTADO DE AUTÓMATAS ===");
        
        // Listar AFDs
        for (String nombre : afds.keySet()) {
            System.out.println(nombre + " Autómata Finito Determinista");
        }
        
        // Listar Autómatas de Pila
        for (String nombre : automatasPila.keySet()) {
            System.out.println(nombre + " Autómata de Pila");
        }
        
        System.out.println("============================\n");
    }
    
    /**
     * 4.2 Función desc(nombre) - Descripción detallada de un autómata específico
     */
    public static void desc(String nombreAutomata) {
        if (nombreAutomata == null || nombreAutomata.trim().isEmpty()) {
            Errores.mostrarYRegistrarErrorNombreVacio();
            return;
        }
        
        nombreAutomata = nombreAutomata.trim();
        
        // Buscar en AFDs
        AFD afd = afds.get(nombreAutomata);
        AutomataPila ap = automatasPila.get(nombreAutomata);
        
        boolean encontradoAFD = (afd != null);
        boolean encontradoAP = (ap != null);
        
        if (!encontradoAFD && !encontradoAP) {
            Errores.mostrarYRegistrarErrorAutomataNoEncontrado(nombreAutomata);
            return;
        }

        // Buscar en AP






        
        
        // Si existe en ambos, mostrar advertencia y ambos
        if (encontradoAFD && encontradoAP) {
            Errores.mostrarYRegistrarAdvertenciaDuplicados(nombreAutomata);
            System.out.println();
            mostrarDescripcionAFD(afd);
            System.out.println();
            mostrarDescripcionAP(ap);
            return;
        }
        
        // Mostrar el que existe
        if (encontradoAFD) {
            mostrarDescripcionAFD(afd);
        } else {
            mostrarDescripcionAP(ap);
        }
    }
    
    /**
     * Muestra la descripción detallada de un AFD
     */
    private static void mostrarDescripcionAFD(AFD afd) {
        System.out.println("Nombre: " + afd.getNombre());
        System.out.println("Tipo: Autómata Finito Determinista");
        System.out.println("Estados: " + String.join(", ", afd.getEstados()));
        System.out.println("Alfabeto: " + String.join(", ", afd.getAlfabeto()));
        System.out.println("Estado Inicial: " + afd.getEstadoInicial());
        System.out.println("Estados de aceptación: " + String.join(", ", afd.getEstadosAceptacion()));
        System.out.println("Transiciones: " + afd.formatoTransicionesAFD());
    }
    
    /**
     * Muestra la descripción detallada de un Autómata de Pila
     */
    private static void mostrarDescripcionAP(AutomataPila ap) {
        System.out.println("Nombre: " + ap.getNombre());
        System.out.println("Tipo: Autómata de Pila");
        System.out.println("Estados: " + String.join(", ", ap.getEstados()));
        System.out.println("Alfabeto: " + String.join(", ", ap.getAlfabeto()));
        System.out.println("Alfabeto de Pila: " + String.join(", ", ap.getAlfabetoPila()));
        System.out.println("Estado Inicial: " + ap.getEstadoInicial());
        System.out.println("Estados de aceptación: " + String.join(", ", ap.getEstadosAceptacion()));
        System.out.println("Transiciones: " + formatearTransicionesAP(ap));
    }
    
    /**
     * Formatea las transiciones del Autómata de Pila para mostrar
     */
    private static String formatearTransicionesAP(AutomataPila ap) {
        if (ap.getTransiciones() == null || ap.getTransiciones().isEmpty()) {
            return "Sin transiciones";
        }
        
        StringBuilder sb = new StringBuilder();
        Map<String, Map<String, List<TransicionPila>>> trans = ap.getTransiciones();
        
        for (Map.Entry<String, Map<String, List<TransicionPila>>> estadoEntry : trans.entrySet()) {
            String estado = estadoEntry.getKey();
            Map<String, List<TransicionPila>> transicionesEstado = estadoEntry.getValue();
            
            for (Map.Entry<String, List<TransicionPila>> simboloEntry : transicionesEstado.entrySet()) {
                String simbolo = simboloEntry.getKey();
                List<TransicionPila> listaTransiciones = simboloEntry.getValue();
                
                for (TransicionPila t : listaTransiciones) {
                    if (sb.length() > 0) sb.append("; ");
                    sb.append(estado).append(" -> ")
                      .append(simbolo).append(", ")
                      .append(t.getSimboloExtrae()).append(" / ")
                      .append(t.getEstadoDestino()).append(", ")
                      .append(String.join("", t.getSimbolosInserta()));
                }
            }
        }
        
        return sb.toString();
    }
    
    /**
     * Obtiene un AFD por nombre (para uso interno)
     */
    public static AFD obtenerAFD(String nombre) {
        return afds.get(nombre);
    }
    
    /**
     * Obtiene un Autómata de Pila por nombre (para uso interno)
     */
    public static AutomataPila obtenerAutomataPila(String nombre) {
        return automatasPila.get(nombre);
    }
    
    /**
     * Verifica si existe un autómata con el nombre dado
     */
    public static boolean existeAutomata(String nombre) {
        return afds.containsKey(nombre) || automatasPila.containsKey(nombre);
    }
    
    /**
     * Limpia todos los autómatas registrados (útil para testing)
     */
    public static void limpiarTodos() {
        afds.clear();
        automatasPila.clear();
        System.out.println("? Todos los autómatas han sido eliminados del gestor");
    }
    
    /**
     * Obtiene estadísticas del gestor
     */
    public static void mostrarEstadisticas() {
        System.out.println("=== ESTADÍSTICAS DEL GESTOR ===");
        System.out.println("AFDs registrados: " + afds.size());
        System.out.println("Autómatas de Pila registrados: " + automatasPila.size());
        System.out.println("Total de autómatas: " + (afds.size() + automatasPila.size()));
        System.out.println("================================");
    }
}
