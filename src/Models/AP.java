package Models;
import java.util.*;

public class AP {
    private String          nombre;                     // Nombre del autómata
    private List<String>    estados;                    // N: Conjunto de estados
    private List<String>    alfabeto;                   // T: Alfabeto de entrada
    private List<String>    simbolosPila;               // P: Símbolos de pila
    private String          estadoInicial;              // I: Estado inicial
    private List<String>    estadosAceptacion;          // A: Estados de aceptación
    private List<Map<String, String>> transiciones;     // Transiciones

    public AP(String nombre, String estadoInicial, List<String> estadosAceptacion) {
        this.nombre = nombre;
        this.estados = new ArrayList<>();
        this.alfabeto = new ArrayList<>();
        this.simbolosPila = new ArrayList<>();
        this.estadoInicial = estadoInicial;
        this.estadosAceptacion = estadosAceptacion;        
        this.transiciones = new ArrayList<>();
    }

    // Agregar una transición
    public void agregarTransicion(String origen, String entrada, String tope, String destino, String apilar) {
        Map<String, String> trans = new HashMap<>();
        trans.put("origen", origen);
        trans.put("entrada", entrada);
        trans.put("tope", tope);
        trans.put("destino", destino);
        trans.put("apilar", apilar);
        transiciones.add(trans);
    }

    // Validar que no haya ambigüedad en las transiciones
    public void validarTransiciones() {
        Set<String> transicionesUnicas = new HashSet<>();
        for (Map<String, String> t : transiciones) {
            String clave = t.get("origen") + "|" + t.get("entrada") + "|" + t.get("tope");
            if (transicionesUnicas.contains(clave)) {
                String errorMsg = "[ERROR] Ambigüedad: ya existe una transición para " + clave;
                Salida.salidaConsola.add(errorMsg);
                Salida.agregarError(errorMsg, 0, 0, clave);
            } else {
                transicionesUnicas.add(clave);
            }
        }
    }

    // Devuelve la transición válida para el estado, entrada y tope
    public Map<String, String> obtenerTransicion(String estado, String entrada, String tope) {
        for (Map<String, String> trans : transiciones) {
            if (trans.get("origen") != null && trans.get("entrada") != null && trans.get("tope") != null) {
                if (trans.get("origen").equals(estado) && trans.get("entrada").equals(entrada) && trans.get("tope").equals(tope)) {
                    return trans;
                }
            }
        }
        String errorMsg = "[ERROR] No existe transición para estado '" + estado + "' con entrada '" + entrada + "' y tope '" + tope + "'.";
        Salida.salidaConsola.add(errorMsg);
        Salida.agregarError(errorMsg, 0, 0, entrada);
        return null;
    }

    // Valida una cadena y agrega mensajes a salidaConsola
    public boolean validarCadena(String cadena) {
        String estadoActual = estadoInicial;
        Stack<String> pila = new Stack<>();
        pila.push(simbolosPila.isEmpty() ? "$" : simbolosPila.get(0)); // Símbolo inicial de pila
        Salida.salidaConsola.add("[INFO] Validando cadena AP: " + cadena);
        for (int i = 0; i <= cadena.length(); i++) {
            String entrada = (i < cadena.length()) ? String.valueOf(cadena.charAt(i)) : "$";
            String tope = pila.isEmpty() ? "$" : pila.peek();
            Map<String, String> trans = obtenerTransicion(estadoActual, entrada, tope);
            if (trans == null) {
                String errorMsg = "[ERROR] No existe transición para estado '" + estadoActual + "' con entrada '" + entrada + "' y tope '" + tope + "' en posición " + i;
                Salida.salidaConsola.add(errorMsg);
                Salida.agregarError(errorMsg, 0, i, entrada);
                return false;
            } else {
                String apilar = trans.get("apilar");
                String destino = trans.get("destino");
                Salida.salidaConsola.add("[OK] " + estadoActual + " (" + entrada + ", " + tope + ") -> " + destino + " : apilar(" + apilar + ")");
                // Manejo de la pila
                if (!pila.isEmpty()) pila.pop();
                if (apilar != null && !apilar.equals("$") && !apilar.isEmpty()) {
                    for (int j = apilar.length() - 1; j >= 0; j--) {
                        pila.push(String.valueOf(apilar.charAt(j)));
                    }
                }
                estadoActual = destino;
            }
        }
        if (estadosAceptacion.contains(estadoActual)) {
            Salida.salidaConsola.add("[OK] Cadena aceptada por AP. Estado final: " + estadoActual);
            return true;
        } else {
            String errorMsg = "[ERROR] Cadena rechazada por AP. Estado final: " + estadoActual + " no es de aceptación.";
            Salida.salidaConsola.add(errorMsg);
            Salida.agregarError(errorMsg, 0, cadena.length(), "");
            return false;
        }
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getEstadoInicial() { return estadoInicial; }
    public List<String> getEstadosAceptacion() { return estadosAceptacion; }
    public List<Map<String, String>> getTransiciones() { return transiciones; }
    public List<String> getEstados() { return estados; }
    public List<String> getAlfabeto() { return alfabeto; }
    public List<String> getSimbolosPila() { return simbolosPila; }

    // Setters
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEstadoInicial(String estadoInicial) { this.estadoInicial = estadoInicial; }
    public void setEstadosAceptacion(List<String> estadosAceptacion) { this.estadosAceptacion = estadosAceptacion; }
    public void setTransiciones(List<Map<String, String>> transiciones) { this.transiciones = transiciones; }
    public void setEstados(List<String> estados) { this.estados = estados; }
    public void setAlfabeto(List<String> alfabeto) { this.alfabeto = alfabeto; }
    public void setSimbolosPila(List<String> simbolosPila) { this.simbolosPila = simbolosPila; }

    // Imprimir información del AP
    public void mostrarInformacion() {
        System.out.println("=== INFORMACIÓN DEL AP ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Estados: " + estados);
        System.out.println("Alfabeto: " + alfabeto);
        System.out.println("Símbolos de pila: " + simbolosPila);
        System.out.println("Estado inicial: " + estadoInicial);
        System.out.println("Estados de aceptación: " + estadosAceptacion);
        System.out.println("Transiciones:");
        for (Map<String, String> t : transiciones) {
            System.out.println(
                t.get("origen") + " (" + t.get("entrada") + ") -> (" + t.get("tope") + "), " +
                t.get("destino") + " : (" + t.get("apilar") + ")"
            );
        }
    }
}