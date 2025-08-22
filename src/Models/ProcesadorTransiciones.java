package Models;

import java.util.*;

public class ProcesadorTransiciones {
    
    /**
     * Procesa una cadena de transiciones en el formato:
     * S -> 1, A | 0, B ; A -> 1, A | 0, B ; B -> 0, C | 1, A ; C -> 1, A;
     * 
     * @param transicionesTexto La cadena con las transiciones
     * @return ListaEnlazadaTransiciones personalizada
     */
    public static ListaEnlazadaTransiciones procesarTransiciones(String transicionesTexto) {
        ListaEnlazadaTransiciones transiciones = new ListaEnlazadaTransiciones();
        
        // Separar por punto y coma para obtener cada línea de transición
        String[] lineasTransicion = transicionesTexto.split(";");
        
        for (String linea : lineasTransicion) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;
            
            // Separar el estado origen del resto
            String[] partes = linea.split("->");
            if (partes.length != 2) {
                Errores.agregarErrorAFD("Formato de transición inválido: " + linea + 
                                       ". Formato esperado: 'EstadoOrigen -> símbolo, EstadoDestino'", 
                                       "Parsing de transiciones");
                continue;
            }
            
            String estadoOrigen = partes[0].trim();
            String transicionesEstado = partes[1].trim();
            
            // Procesar las transiciones para este estado (separadas por |)
            String[] opcionesTransicion = transicionesEstado.split("\\|");
            
            for (String opcion : opcionesTransicion) {
                opcion = opcion.trim();
                
                // Separar símbolo y estado destino (separados por coma)
                String[] simboloDestino = opcion.split(",");
                if (simboloDestino.length != 2) {
                    Errores.agregarErrorAFD("Formato de transición inválido en: " + opcion + 
                                           ". Formato esperado: 'símbolo, EstadoDestino'", 
                                           "Parsing de transiciones");
                    continue;
                }
                
                String simbolo = simboloDestino[0].trim();
                String estadoDestino = simboloDestino[1].trim();
                
                transiciones.agregar(new TransicionAFD(estadoOrigen, simbolo, estadoDestino));
            }
        }
        
        return transiciones;
    }
    
    /**
     * Versión que retorna LinkedList de Java para compatibilidad
     */
    public static LinkedList<TransicionAFD> procesarTransicionesLinkedList(String transicionesTexto) {
        LinkedList<TransicionAFD> transiciones = new LinkedList<>();
        
        // Separar por punto y coma para obtener cada línea de transición
        String[] lineasTransicion = transicionesTexto.split(";");
        
        for (String linea : lineasTransicion) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;
            
            // Separar el estado origen del resto
            String[] partes = linea.split("->");
            if (partes.length != 2) {
                System.err.println("Error: Formato de transición inválido: " + linea);
                continue;
            }
            
            String estadoOrigen = partes[0].trim();
            String transicionesEstado = partes[1].trim();
            
            // Procesar las transiciones para este estado (separadas por |)
            String[] opcionesTransicion = transicionesEstado.split("\\|");
            
            for (String opcion : opcionesTransicion) {
                opcion = opcion.trim();
                
                // Separar símbolo y estado destino (separados por coma)
                String[] simboloDestino = opcion.split(",");
                if (simboloDestino.length != 2) {
                    System.err.println("Error: Formato de transición inválido en: " + opcion);
                    continue;
                }
                
                String simbolo = simboloDestino[0].trim();
                String estadoDestino = simboloDestino[1].trim();
                
                transiciones.add(new TransicionAFD(estadoOrigen, simbolo, estadoDestino));
            }
        }
        
        return transiciones;
    }
    
    /**
     * Valida que las transiciones correspondan a un AFD válido
     * (no debe haber más de una transición desde el mismo estado con el mismo símbolo)
     * 
     * @param transiciones Lista de transiciones a validar
     * @return true si es válido, false si hay conflictos
     */
    public static boolean validarAFD(List<TransicionAFD> transiciones) {
        Map<String, Set<String>> estadoSimbolos = new HashMap<>();
        
        for (TransicionAFD transicion : transiciones) {
            String clave = transicion.getEstadoOrigen();
            String simbolo = transicion.getSimbolo();
            
            estadoSimbolos.putIfAbsent(clave, new HashSet<>());
            
            if (estadoSimbolos.get(clave).contains(simbolo)) {
                System.err.println("Error: Transición duplicada desde el estado '" + 
                                 clave + "' con el símbolo '" + simbolo + "'");
                return false;
            }
            
            estadoSimbolos.get(clave).add(simbolo);
        }
        
        return true;
    }
    
    /**
     * Procesa transiciones con validación completa de estados y alfabeto
     * 
     * @param transicionesTexto La cadena con las transiciones
     * @param estados Lista de estados válidos
     * @param alfabeto Lista de símbolos válidos del alfabeto
     * @return ListaEnlazadaTransiciones personalizada si todo es válido
     * @throws IllegalArgumentException si hay estados o símbolos inválidos
     */
    public static ListaEnlazadaTransiciones procesarTransicionesConValidacion(String transicionesTexto, List<String> estados, List<String> alfabeto) {
        ListaEnlazadaTransiciones transiciones = procesarTransiciones(transicionesTexto);
        
        // Validar que todos los estados y símbolos existan
        for (TransicionAFD transicion : transiciones) {
            // Validar estado origen
            if (!estados.contains(transicion.getEstadoOrigen())) {
                Errores.agregarErrorAFD("Estado origen inexistente en transición: '" + transicion.getEstadoOrigen() + 
                                       "'. Estados válidos: " + estados, "Validación de transiciones");
            }
            
            // Validar estado destino
            if (!estados.contains(transicion.getEstadoDestino())) {
                Errores.agregarErrorAFD("Estado destino inexistente en transición: '" + transicion.getEstadoDestino() + 
                                       "'. Estados válidos: " + estados, "Validación de transiciones");
            }
            
            // Validar símbolo del alfabeto
            if (!alfabeto.contains(transicion.getSimbolo())) {
                Errores.agregarErrorAFD("Símbolo inexistente en el alfabeto: '" + transicion.getSimbolo() + 
                                       "'. Alfabeto válido: " + alfabeto, "Validación de transiciones");
            }
        }
        
        // Validar que sea AFD válido - convertir a List para validar
        List<TransicionAFD> listaValidacion = new ArrayList<>();
        for (TransicionAFD transicion : transiciones) {
            listaValidacion.add(transicion);
        }
        
        if (!validarAFD(listaValidacion)) {
            Errores.agregarErrorAFD("Las transiciones no corresponden a un AFD válido (transiciones duplicadas para el mismo estado y símbolo)", 
                                   "Validación de transiciones");
        }
        
        return transiciones;
    }
    
    /**
     * Versión de validación con LinkedList para compatibilidad
     */
    public static LinkedList<TransicionAFD> procesarTransicionesConValidacionLinkedList(String transicionesTexto, List<String> estados, List<String> alfabeto) {
        LinkedList<TransicionAFD> transiciones = procesarTransicionesLinkedList(transicionesTexto);
        
        // Validar que todos los estados y símbolos existan
        for (TransicionAFD transicion : transiciones) {
            // Validar estado origen
            if (!estados.contains(transicion.getEstadoOrigen())) {
                throw new IllegalArgumentException("Estado origen inexistente: '" + transicion.getEstadoOrigen() + "'");
            }
            
            // Validar estado destino
            if (!estados.contains(transicion.getEstadoDestino())) {
                throw new IllegalArgumentException("Estado destino inexistente: '" + transicion.getEstadoDestino() + "'");
            }
            
            // Validar símbolo del alfabeto
            if (!alfabeto.contains(transicion.getSimbolo())) {
                throw new IllegalArgumentException("Símbolo inexistente en el alfabeto: '" + transicion.getSimbolo() + "'");
            }
        }
        
        // Validar que sea AFD válido
        if (!validarAFD(transiciones)) {
            throw new IllegalArgumentException("Las transiciones no corresponden a un AFD válido.");
        }
        
        return transiciones;
    }
    
    /**
     * Convierte una lista de transiciones al formato de cadena requerido
     * @param transiciones Lista de transiciones
     * @return Cadena formateada
     */
    public static String formatearTransiciones(List<TransicionAFD> transiciones) {
        Map<String, List<String>> transicionesPorEstado = new LinkedHashMap<>();
        
        // Agrupar transiciones por estado origen
        for (TransicionAFD transicion : transiciones) {
            String estado = transicion.getEstadoOrigen();
            String transicionStr = transicion.getSimbolo() + ", " + transicion.getEstadoDestino();
            
            transicionesPorEstado.putIfAbsent(estado, new ArrayList<>());
            transicionesPorEstado.get(estado).add(transicionStr);
        }
        
        // Formatear la salida
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : transicionesPorEstado.entrySet()) {
            if (sb.length() > 0) {
                sb.append(" ;\n");
            }
            sb.append(entry.getKey()).append(" -> ");
            sb.append(String.join(" | ", entry.getValue()));
        }
        sb.append(" ;");
        
        return sb.toString();
    }
}
