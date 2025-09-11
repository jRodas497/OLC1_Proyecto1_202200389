package Models;
import java.util.*;

public class AFD {
    private String                      nombre;                 // Nombre del autómata
    private List<String>                estados;                // N: Conjunto de estados
    private List<String>                alfabeto;               // T: Alfabeto
    private String                      estadoInicial;          // I: Estado inicial
    private List<String>                estadosAceptacion;      // A: Estados de aceptación
    private List<Map<String, String>>   transiciones;           // Transiciones

    // Constructor
    public AFD(String nombre, String estadoInicial, List<Map<String, String>> transiciones, List<String> estadosAceptacion) {
        this.nombre = nombre;
        this.estadoInicial = estadoInicial;
        this.transiciones = transiciones != null ? transiciones : new ArrayList<>();
        this.estadosAceptacion = estadosAceptacion;
        this.estados = new ArrayList<>();
        this.alfabeto = new ArrayList<>();
    }

    // Método para agregar una transición
    public void agregarTransicion(String origen, String simbolo, String destino) {
        Map<String, String> transicion = new HashMap<>();
        transicion.put("origen", origen);
        transicion.put("simbolo", simbolo);
        transicion.put("destino", destino);
        transiciones.add(transicion);
    }
    
    // Validación básica (puedes expandirla según tus reglas)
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
        validarAccesibilidadEstadosAceptacion();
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

    // Formato de impresión de transiciones
    public void imprimirTransiciones() {
        for (Map<String, String> transicion : transiciones) {
            String origen = transicion.get("origen");
            String simbolo = transicion.get("simbolo");
            String destino = transicion.get("destino");
            System.out.println(origen + " --" + simbolo + "--> " + destino);
        }
    }

    // Getters
    public String getNombre() { return nombre; }
    public List<String> getEstados() { return estados; }
    public List<String> getAlfabeto() { return alfabeto; }
    public String getEstadoInicial() { return estadoInicial; }
    public List<String> getEstadosAceptacion() { return estadosAceptacion; }
    public List<Map<String, String>> getTransiciones() { return transiciones; }

    // Setters
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEstados(List<String> estados) { this.estados = estados; }
    public void setAlfabeto(List<String> alfabeto) { this.alfabeto = alfabeto; }
    public void setEstadoInicial(String estadoInicial) { this.estadoInicial = estadoInicial; }
    public void setEstadosAceptacion(List<String> estadosAceptacion) { this.estadosAceptacion = estadosAceptacion; }
    public void setTransiciones(List<Map<String, String>> transiciones) { this.transiciones = transiciones; }
    
    // Método info de AFD
    public void mostrarInformacion() {
        System.out.println("=== INFORMACIÓN DEL AFD ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Estados: " + estados);
        System.out.println("Alfabeto: " + alfabeto);
        System.out.println("Estado inicial: " + estadoInicial);
        System.out.println("Estados de aceptación: " + estadosAceptacion);
        System.out.println("Transiciones:");
        imprimirTransiciones();
    }
}
