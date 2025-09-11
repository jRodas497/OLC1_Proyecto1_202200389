package Models;
import java.util.*;

public class AP {
    private String                      nombre;                 // Nombre del autómata
    private List<String>                estados;                // N: Conjunto de estados
    private List<String>                alfabeto;               // T: Alfabeto de entrada
    private List<String>                simbolosPila;           // P: Símbolos de pila
    private String                      estadoInicial;          // I: Estado inicial
    private List<String>                estadosAceptacion;      // A: Estados de aceptación
    private List<Map<String, String>>   transiciones;           // Transiciones

    // Nuevo constructor: recibe todo de una vez
    public AP(String nombre, List<String> estados, List<String> alfabeto, List<String> simbolosPila, String estadoInicial, List<String> estadosAceptacion, List<Map<String, String>> transiciones) {
        this.nombre = nombre;
        this.estados = estados != null ? estados : new ArrayList<>();
        this.alfabeto = alfabeto != null ? alfabeto : new ArrayList<>();
        this.simbolosPila = simbolosPila != null ? simbolosPila : new ArrayList<>();
        this.estadoInicial = estadoInicial;
        this.estadosAceptacion = estadosAceptacion != null ? estadosAceptacion : new ArrayList<>();
        this.transiciones = transiciones != null ? transiciones : new ArrayList<>();
    }

    // Validacion básica
    public void validarAP() {
    if (estados == null || estados.isEmpty()) {
        String msg = "[ERROR] El conjunto de estados no puede estar vacío";
        Salida.agregarError(msg, 0, 0, "Estados");
        Salida.salidaConsola.add(msg);
    } else {
        Salida.salidaConsola.add("[OK] Estados cargados: " + estados);
    }
    if (alfabeto == null || alfabeto.isEmpty()) {
        String msg = "[ERROR] El alfabeto no puede estar vacío";
        Salida.agregarError(msg, 0, 0, "Alfabeto");
        Salida.salidaConsola.add(msg);
    } else {
        Salida.salidaConsola.add("[OK] Alfabeto cargado: " + alfabeto);
    }
    if (simbolosPila == null || simbolosPila.isEmpty()) {
        String msg = "[ERROR] El conjunto de símbolos de pila no puede estar vacío";
        Salida.agregarError(msg, 0, 0, "SimbolosPila");
        Salida.salidaConsola.add(msg);
    } else {
        Salida.salidaConsola.add("[OK] Símbolos de pila cargados: " + simbolosPila);
    }
    if (estadoInicial == null || estadoInicial.isEmpty() || !estados.contains(estadoInicial)) {
        String msg = "[ERROR] El estado inicial debe pertenecer al conjunto de estados";
        Salida.agregarError(msg, 0, 0, "EstadoInicial");
        Salida.salidaConsola.add(msg);
    } else {
        Salida.salidaConsola.add("[OK] Estado inicial cargado: " + estadoInicial);
    }
    if (estadosAceptacion == null || estadosAceptacion.isEmpty()) {
        String msg = "[ERROR] Debe haber al menos un estado de aceptación";
        Salida.agregarError(msg, 0, 0, "EstadosAceptacion");
        Salida.salidaConsola.add(msg);
    } else {
        Salida.salidaConsola.add("[OK] Estados de aceptación cargados: " + estadosAceptacion);
    }

    validarTransiciones();
}

    // Validar que no haya ambigüedad en las transiciones
    public void validarTransiciones() {
        System.out.println("Validando transiciones...");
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
        pila.push("$"); // Símbolo inicial de pila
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

    // Imprimir información del AP
    public void mostrarInformacion() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== INFORMACIÓN DEL AP ===\n");
        sb.append("Nombre: ").append(nombre).append("\n");
        sb.append("Estados: ").append(estados).append("\n");
        sb.append("Alfabeto: ").append(alfabeto).append("\n");
        sb.append("Símbolos de pila: ").append(simbolosPila).append("\n");
        sb.append("Estado inicial: ").append(estadoInicial).append("\n");
        sb.append("Estados de aceptación: ").append(estadosAceptacion).append("\n");
        sb.append("\nTransiciones:\n");
        for (Map<String, String> t : transiciones) {
            sb.append(t.get("origen")).append(" (").append(t.get("entrada")).append(") -> (")
            .append(t.get("tope")).append("), ").append(t.get("destino"))
            .append(" : (").append(t.get("apilar")).append(")\n");
        }
        System.out.print(sb.toString());
        Salida.salidaConsola.add(sb.toString());
    }

    public String getNombre() { return nombre; }
    public List<String> getEstados() { return estados; }
    public List<String> getAlfabeto() { return alfabeto; }
    public List<String> getSimbolosPila() { return simbolosPila; }
    public String getEstadoInicial() { return estadoInicial; }
    public List<String> getEstadosAceptacion() { return estadosAceptacion; }
    public List<Map<String, String>> getTransiciones() { return transiciones; }

}
