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
                Salida.salidaConsola.add("[OK] " + estadoActual + " --" + simbolo + "--> " + estadoSiguiente);
                estadoActual = estadoSiguiente;
            }
        }
        if (estadosAceptacion.contains(estadoActual)) {
            Salida.salidaConsola.add("[OK] Cadena aceptada. Estado final: " + estadoActual);
            return true;
        } else {
            String errorMsg = "[ERROR] Cadena rechazada. Estado final: " + estadoActual + " no es de aceptación.";
            Salida.salidaConsola.add(errorMsg);
            Salida.agregarError(errorMsg, 0, cadena.length(), "");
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

    public String getNombre() { return nombre; }
    public List<String> getEstados() { return estados; }    
    public List<String> getAlfabeto() { return alfabeto; }
    public String getEstadoInicial() { return estadoInicial; }
    public List<String> getEstadosAceptacion() { return estadosAceptacion; }
    public List<Map<String, String>> getTransiciones() { return transiciones; }

}
