package Models;

import java.util.*;

public class AFD {
    private String                      nombre;                     // Nombre del autómata
    private List<String>                estados;                    // N: Conjunto de estados
    private List<String>                alfabeto;                   // T: Alfabeto
    private String                      estadoInicial;              // I: Estado inicial
    private List<String>                estadosAceptacion;          // A: Estados de aceptación
    private ListaEnlazadaTransiciones   transiciones;               // Lista enlazada personalizada de transiciones

    // Constructor que acepta lista de TransicionAFD
    public AFD(String nombre, List<String> estados, List<String> alfabeto, String estadoInicial, List<String> estadosAceptacion, List<TransicionAFD> transiciones) {
        // Validaciones básicas
        validarParametrosBasicos(estados, alfabeto, estadoInicial, estadosAceptacion);
        
        this.nombre = nombre;
        this.estados = new ArrayList<>(estados);
        this.alfabeto = new ArrayList<>(alfabeto);
        this.estadoInicial = estadoInicial;
        this.estadosAceptacion = new ArrayList<>(estadosAceptacion);
        
        // Convertir a lista enlazada personalizada
        this.transiciones = new ListaEnlazadaTransiciones();
        for (TransicionAFD transicion : transiciones) {
            this.transiciones.agregar(transicion);
        }
        
        // Validar todas las transiciones
        validarTransicionesCompletas(this.transiciones);
    }
    
    // Constructor que acepta directamente ListaEnlazadaTransiciones
    public AFD(String nombre, List<String> estados, List<String> alfabeto, String estadoInicial, List<String> estadosAceptacion, ListaEnlazadaTransiciones transiciones) {
        // Validaciones básicas
        validarParametrosBasicos(estados, alfabeto, estadoInicial, estadosAceptacion);
        
        this.nombre = nombre;
        this.estados = new ArrayList<>(estados);
        this.alfabeto = new ArrayList<>(alfabeto);
        this.estadoInicial = estadoInicial;
        this.estadosAceptacion = new ArrayList<>(estadosAceptacion);
        this.transiciones = transiciones;
        
        // Validar todas las transiciones
        validarTransicionesCompletas(this.transiciones);
    }

    // Validaciones básicas de parámetros | Estados Vacios | Alfabeto Vacio | Estado Inicial | Estados Aceptacion
    private void validarParametrosBasicos(List<String> estados, List<String> alfabeto, String estadoInicial, List<String> estadosAceptacion) {
        if (estados == null || estados.isEmpty()) {
            throw new IllegalArgumentException("El conjunto de estados no puede estar vacío.");
        }
        if (alfabeto == null || alfabeto.isEmpty()) {
            throw new IllegalArgumentException("El alfabeto no puede estar vacío.");
        }
        if (!estados.contains(estadoInicial)) {
            throw new IllegalArgumentException("El estado inicial '" + estadoInicial + "' debe pertenecer al conjunto de estados.");
        }
        if (!estados.containsAll(estadosAceptacion)) {
            throw new IllegalArgumentException("Todos los estados de aceptación deben pertenecer al conjunto de estados.");
        }
    }
    
    // Validaciones completas de transiciones
    private void validarTransicionesCompletas(ListaEnlazadaTransiciones transiciones) {
        // Convertir a List para usar el validador existente
        List<TransicionAFD> listaValidacion = new ArrayList<>();
        for (TransicionAFD transicion : transiciones) {
            listaValidacion.add(transicion);
        }
        
        // Validar que sea AFD válido (no transiciones duplicadas)
        if (!ProcesadorTransiciones.validarAFD(listaValidacion)) {
            throw new IllegalArgumentException("Las transiciones no corresponden a un AFD válido.");
        }
        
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
        
        // Validar que el estado inicial tenga al menos una transición
        boolean tieneTransicionDesdeInicial = false;
        for (TransicionAFD transicion : transiciones) {
            if (transicion.getEstadoOrigen().equals(estadoInicial)) {
                tieneTransicionDesdeInicial = true;
                break;
            }
        }
        if (!tieneTransicionDesdeInicial) {
            System.out.println("Advertencia: El estado inicial '" + estadoInicial + "' no tiene transiciones definidas.");
        }
        
        // Validar que sea posible llegar a algún estado de aceptación
        validarAccesibilidadEstadosAceptacion();
    }
    
    // Validar que sea posible llegar a estados de aceptación
    private void validarAccesibilidadEstadosAceptacion() {
        Set<String> estadosAlcanzables = new HashSet<>();
        estadosAlcanzables.add(estadoInicial);
        
        boolean cambios = true;
        while (cambios) {
            cambios = false;
            for (TransicionAFD transicion : transiciones) {
                if (estadosAlcanzables.contains(transicion.getEstadoOrigen()) && 
                    !estadosAlcanzables.contains(transicion.getEstadoDestino())) {
                    estadosAlcanzables.add(transicion.getEstadoDestino());
                    cambios = true;
                }
            }
        }
        
        boolean puedeAlcanzarAceptacion = false;
        for (String estadoAceptacion : estadosAceptacion) {
            if (estadosAlcanzables.contains(estadoAceptacion)) {
                puedeAlcanzarAceptacion = true;
                break;
            }
        }
        
        if (!puedeAlcanzarAceptacion) {
            System.out.println("Advertencia: No es posible alcanzar ningún estado de aceptación desde el estado inicial.");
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
    
    public ListaEnlazadaTransiciones getTransiciones() {
        return transiciones;
    }

    public String formatoTransicionesAFD() {
        return transiciones.formatearParaAFD();
    }
}
