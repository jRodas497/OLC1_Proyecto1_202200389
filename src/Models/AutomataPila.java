package Models;

import java.util.List;
import java.util.Map;

public class AutomataPila {
    private String nombre;
    private List<String> estados;               // N
    private List<String> alfabeto;              // T
    private List<String> alfabetoPila;          // P
    private String estadoInicial;               // I
    private List<String> estadosAceptacion;     // A
    private Map<String, Map<String, List<TransicionPila>>> transiciones;    // Transiciones

    public AutomataPila(String nombre, List<String> estados, List<String> alfabeto, List<String> alfabetoPila, String estadoInicial, List<String> estadosAceptacion, Map<String, Map<String, List<TransicionPila>>> transiciones) {
        this.nombre = nombre;
        this.estados = estados;
        this.alfabeto = alfabeto;
        this.alfabetoPila = alfabetoPila;
        this.estadoInicial = estadoInicial;
        this.estadosAceptacion = estadosAceptacion;
        this.transiciones = transiciones;
    }

    public String getNombre() {
        return nombre;
    }

    public List<String> getEstados() {
        return estados;
    }

    public List<String> getAlfabeto() {
        return alfabeto;
    }

    public List<String> getAlfabetoPila() {
        return alfabetoPila;
    }

    public String getEstadoInicial() {
        return estadoInicial;
    }

    public List<String> getEstadosAceptacion() {
        return estadosAceptacion;
    }

    public Map<String, Map<String, List<TransicionPila>>> getTransiciones() {
        return transiciones;
    }

    public String formatoTransiciones() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Map<String, List<TransicionPila>>> estadoEntry : transiciones.entrySet()) {
            String estadoOrigen = estadoEntry.getKey();
            for (Map.Entry<String, List<TransicionPila>> simboloEntry : estadoEntry.getValue().entrySet()) {
                String simboloEntrada = simboloEntry.getKey();
                for (TransicionPila transicion : simboloEntry.getValue()) {
                    sb.append("[")
                            .append(estadoOrigen)
                            .append("] (")
                            .append(simboloEntrada)
                            .append(") -> (")
                            .append(transicion.getSimboloExtrae())
                            .append("), [")
                            .append(transicion.getEstadoDestino())
                            .append("] : (")
                            .append(String.join("", transicion.getSimbolosInserta()))
                            .append(") | ");
                }
            }
        }
        // Remove the trailing " | " and add a semicolon
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 3);
            sb.append(";");
        }
        return sb.toString();
    }
}