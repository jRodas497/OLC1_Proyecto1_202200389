package Models;

import java.util.*;

public class AFD {
    private String nombre;                      // Nombre del autómata
    private List<String> estados;               // N: Conjunto de estados
    private List<String> alfabeto;              // T: Alfabeto
    private String estadoInicial;               // I: Estado inicial
    private List<String> estadosAceptacion;     // A: Estados de aceptación
    private Map<String, Map<String, String>> transiciones;

    // Constructor vacío para CUP
    public AFD(String nombre, String estadoInicial, Map<String, Map<String, String>> transiciones, List<String> estadosAceptacion) {
        this.nombre = nombre;
        this.estadoInicial = estadoInicial;
        this.transiciones = transiciones;
        this.estadosAceptacion = estadosAceptacion;
    }

    // Método para agregar una transición
    public void agregarTransicion(String origen, String simbolo, String destino) {
        transiciones.computeIfAbsent(origen, k -> new HashMap<>()).put(simbolo, destino);
    }

    // Obtener el destino dado un estado y un símbolo
    public String obtenerTransicion(String origen, String simbolo) {
        Map<String, String> mapa = transiciones.get(origen);
        if (mapa != null) {
            return mapa.get(simbolo);
        }
        return null;
    }
    
    // Validación básica (puedes expandirla según tus reglas)
    public void validarAFD() {
        if (estados == null || estados.isEmpty()) {
            Errores.agregarErrorAFD("El conjunto de estados no puede estar vacío", "Validación AFD");
        }
        if (alfabeto == null || alfabeto.isEmpty()) {
            Errores.agregarErrorAFD("El alfabeto no puede estar vacío", "Validación AFD");
        }
        if (estadoInicial == null || estadoInicial.isEmpty() || !estados.contains(estadoInicial)) {
            Errores.agregarErrorAFD("El estado inicial debe pertenecer al conjunto de estados", "Validación AFD");
        }
        if (estadosAceptacion == null || estadosAceptacion.isEmpty()) {
            Errores.agregarErrorAFD("Debe haber al menos un estado de aceptación", "Validación AFD");
        }
        validarAccesibilidadEstadosAceptacion();
    }
    
    // Validar que sea posible llegar a estados de aceptación
    private void validarAccesibilidadEstadosAceptacion() {
        Set<String> estadosAlcanzables = new HashSet<>();
        estadosAlcanzables.add(estadoInicial);

        boolean cambios = true;
        while (cambios) {
            cambios = false;
            Set<String> nuevos = new HashSet<>();
            for (String origen : transiciones.keySet()) {
                if (estadosAlcanzables.contains(origen)) {
                    for (String destino : transiciones.get(origen).values()) {
                        if (!estadosAlcanzables.contains(destino)) {
                            nuevos.add(destino);
                            cambios = true;
                        }
                    }
                }
            }
            estadosAlcanzables.addAll(nuevos);
        }

        boolean puedeAlcanzarAceptacion = false;
        for (String estadoAceptacion : estadosAceptacion) {
            if (estadosAlcanzables.contains(estadoAceptacion)) {
                puedeAlcanzarAceptacion = true;
                break;
            }
        }

        if (!puedeAlcanzarAceptacion) {
            String mensaje = "Advertencia: No es posible alcanzar ningún estado de aceptación desde el estado inicial.";
            System.out.println(mensaje);
            Errores.agregarErrorAFD(mensaje, "Validación AFD");
        }
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public List<String> getEstados() {
        return estados;
    }
    
    public List<String> getAlfabeto() {
        return alfabeto;
    }
    
    public String getEstadoInicial() {
        return estadoInicial;
    }
    
    public List<String> getEstadosAceptacion() {
        return estadosAceptacion;
    }
    
    public Map<String, Map<String, String>> getTransiciones() {
        return transiciones;
    }

    // Métodos setter para CUP
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setEstados(List<String> estados) {
        this.estados = estados;
    }
    
    public void setAlfabeto(List<String> alfabeto) {
        this.alfabeto = alfabeto;
    }
    
    public void setEstadoInicial(String estadoInicial) {
        this.estadoInicial = estadoInicial;
    }
    
    public void setEstadosAceptacion(List<String> estadosAceptacion) {
        this.estadosAceptacion = estadosAceptacion;
    }
    
    public void setTransiciones(Map<String, Map<String, String>> transiciones) {
        this.transiciones = transiciones;
    }


    // Formato de impresión de transiciones
    public void imprimirTransiciones() {
        for (String origen : transiciones.keySet()) {
            for (String simbolo : transiciones.get(origen).keySet()) {
                String destino = transiciones.get(origen).get(simbolo);
                System.out.println(origen + " --" + simbolo + "--> " + destino);
            }
        }
    }
    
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
