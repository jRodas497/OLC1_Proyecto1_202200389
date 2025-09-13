package Models;
import java.util.*;

public class AFD {
    private String                      nombre;                 // Nombre del autómata
    private List<String>                estados;                // N: Conjunto de estados
    private List<String>                alfabeto;               // T: Alfabeto
    private String                      estadoInicial;          // I: Estado inicial
    private List<String>                estadosAceptacion;      // A: Estados de aceptación
    private List<Map<String, String>>   transiciones;           // Transiciones

    // Nuevo constructor: recibe todo de una vez
    public AFD(String nombre, List<String> estados, List<String> alfabeto, String estadoInicial, List<String> estadosAceptacion, List<Map<String, String>> transiciones) {
        this.nombre = nombre;
        this.estados = estados != null ? estados : new ArrayList<>();
        this.alfabeto = alfabeto != null ? alfabeto : new ArrayList<>();
        this.estadoInicial = estadoInicial;
        this.estadosAceptacion = estadosAceptacion != null ? estadosAceptacion : new ArrayList<>();
        this.transiciones = transiciones != null ? transiciones : new ArrayList<>();
    }

    // Validacion básica
    public void validarAFD() {
        if (estados == null || estados.isEmpty()) {
            String msg = "[ERROR] El conjunto de estados no puede estar vacío";
            Salida.agregarError(msg, 0, 0, "Estados");
            Salida.salidaConsola.add(msg);
        } else {
            Salida.salidaConsola.add("[OK] Estados cargados:" + estados);
        }
        if (alfabeto == null || alfabeto.isEmpty()) {
            String msg = "[ERROR] El alfabeto no puede estar vacío";
            Salida.agregarError(msg, 0, 0, "Alfabeto");
            Salida.salidaConsola.add(msg);
        } else {
            Salida.salidaConsola.add("[OK] Alfabeto cargado:" + alfabeto);
        }
        if (estadoInicial == null || estadoInicial.isEmpty() || !estados.contains(estadoInicial)) {
            String msg = "[ERROR] El estado inicial debe pertenecer al conjunto de estados";
            Salida.agregarError(msg, 0, 0, "EstadoInicial");
            Salida.salidaConsola.add(msg);
        } else {
            Salida.salidaConsola.add("[OK] Estado inicial cargado:" + estadoInicial);
        }
        if (estadosAceptacion == null || estadosAceptacion.isEmpty()) {
            String msg = "[ERROR] Debe haber al menos un estado de aceptación";
            Salida.agregarError(msg, 0, 0, "EstadosAceptacion");
            Salida.salidaConsola.add(msg);
        } else {
            Salida.salidaConsola.add("[OK] Estados de aceptación cargados:" + estadosAceptacion);
        }

        validarTransiciones();
        validarAccesibilidadEstadosAceptacion();
        exportarGraphviz();
    }

    // Validar que no haya ambigüedad en las transiciones del AFD
    public void validarTransiciones() {
        Set<String> transicionesUnicas = new HashSet<>();
        for (Map<String, String> t : transiciones) {
            String clave = t.get("origen") + "|" + t.get("simbolo");
            if (transicionesUnicas.contains(clave)) {
                String errorMsg = "[ERROR] Ambigüedad: ya existe una transición para " + clave;
                Salida.salidaConsola.add(errorMsg);
                Salida.agregarError(errorMsg, 0, 0, clave);
            } else {
                transicionesUnicas.add(clave);
            }
        }
    }
    
    // Validar que sea posible llegar a estados de aceptación
    private void validarAccesibilidadEstadosAceptacion() {
        Set<String> estadosAlcanzables = new HashSet<>();
        estadosAlcanzables.add(estadoInicial);

        Salida.salidaConsola.add("[INFO] Comenzando validación de accesibilidad a estados de aceptación...");
        Salida.salidaConsola.add("\n[INFO] Estado inicial: " + estadoInicial);

        boolean cambios = true;
        int iteracion = 0;
        while (cambios) {
            cambios = false;
            Set<String> nuevos = new HashSet<>();
            for (Map<String, String> trans : transiciones) {
                String origen = trans.get("origen");
                String destino = trans.get("destino");
                    if (origen != null && destino != null && estadosAlcanzables.contains(origen)) {
                        if (!estadosAlcanzables.contains(destino)) {
                            nuevos.add(destino);
                            cambios = true;
                            Salida.salidaConsola.add("[INFO] Iteración " + iteracion + ": Estado alcanzable encontrado: " + destino + " desde " + origen);
                        }
                    }
            }
            estadosAlcanzables.addAll(nuevos);
            iteracion++;
        }

        Salida.salidaConsola.add("[INFO] Estados alcanzables desde el estado inicial: " + estadosAlcanzables);

        boolean puedeAlcanzarAceptacion = false;
        for (String estadoAceptacion : estadosAceptacion) {
            if (estadosAlcanzables.contains(estadoAceptacion)) {
                puedeAlcanzarAceptacion = true;
                Salida.salidaConsola.add("[OK] Estado de aceptación alcanzable: " + estadoAceptacion);
            } else {
                Salida.salidaConsola.add("[ADVERTENCIA] Estado de aceptación NO alcanzable: " + estadoAceptacion);
            }
        }

        if (!puedeAlcanzarAceptacion) {
            String mensaje = "Advertencia: No es posible alcanzar ningún estado de aceptación desde el estado inicial.";
            Salida.agregarError(mensaje, 0, 0, "AccesibilidadAceptacion");
            Salida.salidaConsola.add("[ADVERTENCIA] " + mensaje);
        } else {
            Salida.salidaConsola.add("[OK] Se puede alcanzar al menos un estado de aceptación desde el estado inicial.");
        }
    }

    // Obtener el destino dado un estado y un símbolo
    public String obtenerTransicion(String origen, String simbolo) {
        for (Map<String, String> transicion : transiciones) {
            if (transicion.get("origen") != null && transicion.get("simbolo") != null) {
                if (transicion.get("origen").equals(origen) && transicion.get("simbolo").equals(simbolo)) {
                    return transicion.get("destino");
                }
            }
        }
        return null;
    }

    // Valida una cadena y agrega mensajes a salidaConsola
    public boolean validarCadena(String cadena) {
        String estadoActual = estadoInicial;
        Salida.salidaConsola.add("[INFO] Validando cadena: " + cadena);
        for (int i = 0; i < cadena.length(); i++) {
            String simbolo = String.valueOf(cadena.charAt(i));

            String estadoSiguiente = obtenerTransicion(estadoActual, simbolo);
            
            if (estadoSiguiente == null) {
                String errorMsg = "[ERROR] No existe transición para estado '" + estadoActual + "' con símbolo '" + simbolo + "' en posición " + i;
                Salida.salidaConsola.add(errorMsg);
                Salida.agregarError(errorMsg, 0, i, simbolo);
                return false;
            } else {
                //Salida.salidaConsola.add("[OK] " + estadoActual + " --" + simbolo + "--> " + estadoSiguiente);
                estadoActual = estadoSiguiente;
            }
        }
        if (estadosAceptacion.contains(estadoActual)) {
            Salida.salidaConsola.add("[OK] Cadena aceptada. Estado final: " + estadoActual);
            exportarGraphviz();
            return true;
        } else {
            String errorMsg = "[ERROR] Cadena rechazada. Estado final: " + estadoActual + " no es de aceptación.";
            Salida.salidaConsola.add(errorMsg);
            Salida.agregarError(errorMsg, 0, cadena.length(), "");
            exportarGraphviz();
            return false;
        }
    }

    // =======================================================================================
    //                              FUNCIONES DE VERIFICACIÓN
    // =======================================================================================
    
    // Método info de AFD
    public void mostrarInformacion() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== INFORMACIÓN DEL AFD ===\n");
        sb.append("Nombre: ").append(nombre).append("\n");
        sb.append("Estados: ").append(estados).append("\n");
        sb.append("Alfabeto: ").append(alfabeto).append("\n");
        sb.append("Estado inicial: ").append(estadoInicial).append("\n");
        sb.append("Estados de aceptación: ").append(estadosAceptacion).append("\n");
        sb.append("Transiciones:\n");
        for (Map<String, String> transicion : transiciones) {
            String origen = transicion.get("origen");
            String simbolo = transicion.get("simbolo");
            String destino = transicion.get("destino");
            sb.append(origen).append(" --").append(simbolo).append("--> ").append(destino).append("\n");
        }
        //System.out.print(sb.toString());
        Salida.salidaConsola.add(sb.toString());
    }

    // AFD a un archivo Graphviz DOT y genera un PNG en Output
    public void exportarGraphviz() {

        StringBuilder sb = new StringBuilder();
        sb.append("digraph AFD {\n");
        sb.append("    rankdir=LR;\n");
        sb.append("    nodesep=1.0;\n");
        sb.append("    ranksep=1.0;\n");
        sb.append("    node [shape=circle, width=0.8, fixedsize=true, fontsize=18];\n");
        // Estado inicial con flecha vacía
        sb.append("    inicio [shape=point, width=0.2];\n");
        sb.append("    inicio -> " + estadoInicial + ";\n");
        // Estados de aceptación
        for (String acept : estadosAceptacion) {
            sb.append("    " + acept + " [shape=doublecircle, style=bold];\n");
        }

        // Calcular niveles de cada estado (BFS desde el inicial)
        Map<String, Integer> niveles = new HashMap<>();
        Queue<String> cola = new LinkedList<>();
        niveles.put(estadoInicial, 0);
        cola.add(estadoInicial);
        while (!cola.isEmpty()) {
            String actual = cola.poll();
            int nivelActual = niveles.get(actual);
            for (Map<String, String> trans : transiciones) {
                String origen = trans.get("origen");
                String destino = trans.get("destino");
                if (origen.equals(actual) && !niveles.containsKey(destino)) {
                    niveles.put(destino, nivelActual + 1);
                    cola.add(destino);
                }
            }
        }
        // Agrupar estados por nivel
        Map<Integer, List<String>> porNivel = new TreeMap<>();
        for (String estado : estados) {
            int nivel = niveles.getOrDefault(estado, 0);
            porNivel.computeIfAbsent(nivel, k -> new ArrayList<>()).add(estado);
        }
        // Generar subgrafos rank=same por nivel
        for (Map.Entry<Integer, List<String>> entry : porNivel.entrySet()) {
            sb.append("    { rank=same; ");
            for (String estado : entry.getValue()) {
                sb.append(estado + "; ");
            }
            sb.append("}\n");
        }

        // Transiciones
        for (Map<String, String> trans : transiciones) {
            String origen = trans.get("origen");
            String simbolo = trans.get("simbolo");
            String destino = trans.get("destino");
            sb.append("    " + origen + " -> " + destino + " [label=\"" + simbolo + "\", fontsize=16];\n");
        }

            // Cuadro de información en un subgrafo aparte, sin edges ni estilos que afecten el grafo principal
            StringBuilder info = new StringBuilder();
            info.append("Estados: " + String.join(", ", estados) + "\\l");
            info.append("Alfabeto: " + String.join(", ", alfabeto) + "\\l");
            info.append("Estado Inicial: " + estadoInicial + "\\l");
            info.append("Estados de Aceptación: " + String.join(", ", estadosAceptacion) + "\\l");
            info.append("Transiciones\\l");
            for (Map<String, String> trans : transiciones) {
                String origen = trans.get("origen");
                String simbolo = trans.get("simbolo");
                String destino = trans.get("destino");
                info.append(origen + " --" + simbolo + "--> " + destino + "\\l");
            }
        sb.append("    subgraph cluster_info {\n");
        sb.append("        label=\"\"; style=invis;\n");
        sb.append("        info [shape=note, width=3, height=1, fixedsize=false, label=\"" + info.toString() + "\", fontsize=12, fontname=Courier, style=filled, fillcolor=\"#f9f9c5\"];\n");
        sb.append("    }\n");

        sb.append("}\n");

        // Guardar archivo DOT y PNG con nombre AFD_nombre
        String nombreArchivo = "AFD_" + nombre;
        String carpeta = "Output/Img AFD/";
        java.io.File dir = new java.io.File(carpeta);
        if (!dir.exists()) dir.mkdirs();
        String rutaDot = carpeta + nombreArchivo + ".dot";
        String rutaPng = carpeta + nombreArchivo + ".png";
        try {
            java.nio.file.Files.write(java.nio.file.Paths.get(rutaDot), sb.toString().getBytes());
        } catch (Exception e) {
            System.err.println("[ERROR] No se pudo guardar el archivo DOT: " + e.getMessage());
            return;
        }

        // Ejecutar Graphviz para generar PNG
        try {
            ProcessBuilder pb = new ProcessBuilder("dot", "-Tpng", rutaDot, "-o", rutaPng);
            pb.redirectErrorStream(true);
            Process p = pb.start();
            p.waitFor();
            System.out.println("[OK] Imagen generada en: " + rutaPng);
        } catch (Exception e) {
            System.err.println("[ERROR] No se pudo ejecutar Graphviz (dot): " + e.getMessage());
        }
    }

    public String getNombre() { return nombre; }
    public List<String> getEstados() { return estados; }    
    public List<String> getAlfabeto() { return alfabeto; }
    public String getEstadoInicial() { return estadoInicial; }
    public List<String> getEstadosAceptacion() { return estadosAceptacion; }
    public List<Map<String, String>> getTransiciones() { return transiciones; }
}
