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
                boolean estadoCoincide = trans.get("origen").equals(estado);
                boolean entradaCoincide = trans.get("entrada").equals(entrada);
                boolean topeCoincide = trans.get("tope").equals(tope) || trans.get("tope").equals("$"); 
                // Si tope = $ en la transición, significa "ignorar tope"
                
                if (estadoCoincide && entradaCoincide && topeCoincide) {
                    return trans;
                }
            }
        }
        return null;
    }

    public boolean validarCadena(String cadena) {
        List<PasoAP> pasos = new ArrayList<>();
        int paso = 0;

        if (cadena == null || cadena.isEmpty()) {
            Salida.salidaConsola.add("[ERROR] Cadena vacía. No se puede validar.\n");
            Salida.agregarError("Cadena vacía", 0, 0, "");
            return false;
        }
        Stack<String> pila = new Stack<>();
        pila.push("$"); // símbolo inicial de la pila
        String estadoActual = estadoInicial;
        int posicion = 0;

        Salida.salidaConsola.add("[INFO] Validando cadena AP: " + cadena);

        while (posicion < cadena.length() || !pila.isEmpty()) {
            String simboloEntrada = (posicion < cadena.length()) ? 
                                    String.valueOf(cadena.charAt(posicion)) : "$";
            String topePila = pila.isEmpty() ? "$" : pila.peek();

            // Primero intentamos transición normal
            Map<String, String> trans = obtenerTransicion(estadoActual, simboloEntrada, topePila);

            // Si no hay transición normal, intentamos lambda
            if (trans == null && !simboloEntrada.equals("$")) {
                trans = obtenerTransicion(estadoActual, "$", topePila);
                simboloEntrada = "$"; // estamos aplicando lambda
            }

            // Si no hay transición posible, la cadena se rechaza
            if (trans == null) {
                Salida.salidaConsola.add("[ERROR] Cadena rechazada en estado '" + estadoActual +
                                        "' con entrada '" + simboloEntrada + "' y tope '" + topePila + "'" + "\n");
                Salida.agregarError("Cadena rechazada", 0, posicion, simboloEntrada);
                return false;
            }

            // Aplicar transición
            String destino = trans.get("destino");
            String apilar = trans.get("apilar");
            String topeEsperado = trans.get("tope");

            //Salida.salidaConsola.add("[OK] " + estadoActual + " (" + simboloEntrada + ", " + topePila +
            //                        ") -> " + destino + " : apilar(" + apilar + ")");

            // Desapilar si la transición requiere un tope específico
            if (!topeEsperado.equals("$") && !pila.isEmpty()) {
                pila.pop();
            }

            // Apilar los símbolos indicados en la transición
            if (apilar != null && !apilar.equals("$") && !apilar.isEmpty()) {
                for (int j = apilar.length() - 1; j >= 0; j--) {
                    pila.push(String.valueOf(apilar.charAt(j)));
                }
            }

            // Avanzar en la cadena solo si no es lambda
            if (!simboloEntrada.equals("$")) {
                posicion++;
            }

            // Guardar paso para grafico
            List<String> pilaCopia = new ArrayList<>(pila);
            String entradaRestante = (posicion < cadena.length()) ? cadena.substring(posicion) : "";
            pasos.add(new PasoAP(
                estadoActual,      // estado antes de la transición
                destino,           // estado después de la transición
                simboloEntrada,    // símbolo leído
                topePila,          // tope de la pila antes de la transición
                apilar,            // símbolo(s) apilados
                pilaCopia,         // pila después de la transición
                entradaRestante,   // entrada restante después de la transición
                paso               // número de paso
            ));
            paso++;

            // Actualizar estado
            estadoActual = destino;

            // Si ya consumimos toda la cadena y estamos en un estado de aceptación, terminar
            if (posicion == cadena.length() && estadosAceptacion.contains(estadoActual)) {
                for (PasoAP p : pasos) {
                    generarPasoGraphviz(nombre, p.estadoActual, p.estadoSiguiente, p.simboloLeido, p.topePila, p.apilar, p.pilaActual, p.entradaRestante, p.paso);
                }

                Salida.salidaConsola.add("[OK] Cadena aceptada. Estado final: " + estadoActual + "\n");
                return true;
            }
        }

        // Si salimos del bucle sin aceptar, cadena rechazada
        Salida.salidaConsola.add("\n[ERROR] Cadena rechazada. Estado final: " + estadoActual);
        Salida.agregarError("\nCadena rechazada", 0, posicion, "");
        return false;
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

    // Genera un .dot y PNG del AP resaltando el estado y transición actual, y mostrando pila y entrada
    private void generarPasoGraphviz(String nombreBase, String estadoActual, String estadoSiguiente, String simboloLeido, String topePila, String apilar, List<String> pilaActual, String entradaRestante, int paso) {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph AP {\n");
        sb.append("    rankdir=LR;\n");
        sb.append("    node [shape=circle, style=filled, fillcolor=white];\n");
        // Resaltar estado actual
        sb.append("    " + estadoActual + " [fillcolor=lightblue, style=filled, fontcolor=black];\n");
        // Estados de aceptación
        for (String acept : estadosAceptacion) {
            sb.append("    " + acept + " [shape=doublecircle];\n");
        }
        // Transiciones
        for (Map<String, String> trans : transiciones) {
            String origen = trans.get("origen");
            String entrada = trans.get("entrada");
            String tope = trans.get("tope");
            String destino = trans.get("destino");
            String ap = trans.get("apilar");
            String label = "[" + entrada + "," + tope + "," + ap + "]";
            String extra = "";
            // Resaltar la transición tomada
            if (origen.equals(estadoActual) && destino.equals(estadoSiguiente) && entrada.equals(simboloLeido) && tope.equals(topePila) && ap.equals(apilar)) {
                extra = ", color=blue, penwidth=2";
            }
            sb.append("    " + origen + " -> " + destino + " [label=\"" + label + "\"" + extra + "];\n");
        }
        // Tablas de pila y entrada
        sb.append("    pila [shape=plaintext, label=<\n");
        sb.append("      <table border='1' cellborder='1' cellspacing='0'>\n");
        sb.append("        <tr><td bgcolor='#f9f9c5'><b>Pila</b></td></tr>\n");
        for (int i = pilaActual.size() - 1; i >= 0; i--) {
            sb.append("        <tr><td>" + pilaActual.get(i) + "</td></tr>\n");
        }
        sb.append("      </table>>];\n");
        sb.append("    entrada [shape=plaintext, label=<\n");
        sb.append("      <table border='1' cellborder='1' cellspacing='0'>\n");
        sb.append("        <tr><td bgcolor='#f9f9c5'><b>Entrada</b></td></tr>\n");
        sb.append("        <tr><td>" + entradaRestante + "</td></tr>\n");
        sb.append("      </table>>];\n");
        // Ubicar tablas en el borde
        sb.append("    pila -> " + estadoActual + " [style=invis];\n");
        sb.append("    entrada -> " + estadoActual + " [style=invis];\n");
        sb.append("}\n");
        
        // Guardar archivo DOT y PNG
        String baseName = nombreBase + "_paso" + paso;
        String nombreAP = this.nombre != null ? this.nombre : "AP";
        String carpeta = "Output/Img AP/" + nombreAP + "/";
        java.io.File dir = new java.io.File(carpeta);
        if (!dir.exists()) dir.mkdirs();
        String rutaDot = carpeta + baseName + ".dot";
        String rutaPng = carpeta + baseName + ".png";
        try {
            java.nio.file.Files.write(java.nio.file.Paths.get(rutaDot), sb.toString().getBytes());
            ProcessBuilder pb = new ProcessBuilder("dot", "-Tpng", rutaDot, "-o", rutaPng);
            pb.redirectErrorStream(true);
            Process p = pb.start();
            p.waitFor();
        } catch (Exception e) {
            System.err.println("[ERROR] No se pudo generar el paso Graphviz: " + e.getMessage());
        }
    }

    public String getNombre() { return nombre; }
    public List<String> getEstados() { return estados; }
    public List<String> getAlfabeto() { return alfabeto; }
    public List<String> getSimbolosPila() { return simbolosPila; }
    public String getEstadoInicial() { return estadoInicial; }
    public List<String> getEstadosAceptacion() { return estadosAceptacion; }
    public List<Map<String, String>> getTransiciones() { return transiciones; }

    // Clase interna para guardar los datos de cada paso de la validación
    private static class PasoAP {
        String estadoActual;
        String estadoSiguiente;
        String simboloLeido;
        String topePila;
        String apilar;
        List<String> pilaActual;
        String entradaRestante;
        int paso;

        PasoAP(String estadoActual, String estadoSiguiente, String simboloLeido, String topePila, String apilar, List<String> pilaActual, String entradaRestante, int paso) {
            this.estadoActual = estadoActual;
            this.estadoSiguiente = estadoSiguiente;
            this.simboloLeido = simboloLeido;
            this.topePila = topePila;
            this.apilar = apilar;
            this.pilaActual = new ArrayList<>(pilaActual);
            this.entradaRestante = entradaRestante;
            this.paso = paso;
        }
    }
}
