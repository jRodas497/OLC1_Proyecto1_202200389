package Models;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Lista enlazada personalizada para transiciones AFD
 * Facilita la generación de reportes y el manejo de transiciones
 */
public class ListaEnlazadaTransiciones implements Iterable<TransicionAFD> {
    private NodoTransicion cabeza;
    private NodoTransicion cola;
    private int tamaño;
    
    public ListaEnlazadaTransiciones() {
        this.cabeza = null;
        this.cola = null;
        this.tamaño = 0;
    }
    
    /**
     * Agregar una transición al final de la lista
     */
    public void agregar(TransicionAFD transicion) {
        NodoTransicion nuevoNodo = new NodoTransicion(transicion);
        
        if (cabeza == null) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else {
            cola.setSiguiente(nuevoNodo);
            cola = nuevoNodo;
        }
        tamaño++;
    }
    
    /**
     * Agregar una transición al inicio de la lista
     */
    public void agregarAlInicio(TransicionAFD transicion) {
        NodoTransicion nuevoNodo = new NodoTransicion(transicion);
        
        if (cabeza == null) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else {
            nuevoNodo.setSiguiente(cabeza);
            cabeza = nuevoNodo;
        }
        tamaño++;
    }
    
    /**
     * Obtener la primera transición
     */
    public TransicionAFD getPrimera() {
        if (cabeza == null) {
            throw new NoSuchElementException("La lista está vacía");
        }
        return cabeza.getTransicion();
    }
    
    /**
     * Obtener la última transición
     */
    public TransicionAFD getUltima() {
        if (cola == null) {
            throw new NoSuchElementException("La lista está vacía");
        }
        return cola.getTransicion();
    }
    
    /**
     * Obtener transición por índice
     */
    public TransicionAFD get(int indice) {
        if (indice < 0 || indice >= tamaño) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        }
        
        NodoTransicion actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.getSiguiente();
        }
        
        return actual.getTransicion();
    }
    
    /**
     * Buscar transiciones desde un estado específico
     */
    public ListaEnlazadaTransiciones buscarPorEstadoOrigen(String estado) {
        ListaEnlazadaTransiciones resultado = new ListaEnlazadaTransiciones();
        
        NodoTransicion actual = cabeza;
        while (actual != null) {
            if (actual.getTransicion().getEstadoOrigen().equals(estado)) {
                resultado.agregar(actual.getTransicion());
            }
            actual = actual.getSiguiente();
        }
        
        return resultado;
    }
    
    /**
     * Buscar transiciones hacia un estado específico
     */
    public ListaEnlazadaTransiciones buscarPorEstadoDestino(String estado) {
        ListaEnlazadaTransiciones resultado = new ListaEnlazadaTransiciones();
        
        NodoTransicion actual = cabeza;
        while (actual != null) {
            if (actual.getTransicion().getEstadoDestino().equals(estado)) {
                resultado.agregar(actual.getTransicion());
            }
            actual = actual.getSiguiente();
        }
        
        return resultado;
    }
    
    /**
     * Buscar transiciones por símbolo
     */
    public ListaEnlazadaTransiciones buscarPorSimbolo(String simbolo) {
        ListaEnlazadaTransiciones resultado = new ListaEnlazadaTransiciones();
        
        NodoTransicion actual = cabeza;
        while (actual != null) {
            if (actual.getTransicion().getSimbolo().equals(simbolo)) {
                resultado.agregar(actual.getTransicion());
            }
            actual = actual.getSiguiente();
        }
        
        return resultado;
    }
    
    /**
     * Verificar si la lista está vacía
     */
    public boolean estaVacia() {
        return cabeza == null;
    }
    
    /**
     * Obtener el tamaño de la lista
     */
    public int getTamaño() {
        return tamaño;
    }
    
    /**
     * Limpiar la lista
     */
    public void limpiar() {
        cabeza = null;
        cola = null;
        tamaño = 0;
    }
    
    /**
     * Convertir a formato de reporte
     */
    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE DE TRANSICIONES ===\n");
        sb.append("Total de transiciones: ").append(tamaño).append("\n\n");
        
        int contador = 1;
        NodoTransicion actual = cabeza;
        while (actual != null) {
            sb.append(contador).append(". ");
            sb.append(actual.getTransicion().toString()).append("\n");
            actual = actual.getSiguiente();
            contador++;
        }
        
        return sb.toString();
    }
    
    /**
     * Convertir a formato de transiciones agrupadas por estado
     */
    public String formatearParaAFD() {
        StringBuilder sb = new StringBuilder();
        String estadoActual = "";
        boolean primerEstado = true;
        
        NodoTransicion actual = cabeza;
        while (actual != null) {
            String estadoOrigen = actual.getTransicion().getEstadoOrigen();
            
            if (!estadoOrigen.equals(estadoActual)) {
                if (!primerEstado) {
                    sb.append(" ;\n");
                }
                sb.append(estadoOrigen).append(" -> ");
                estadoActual = estadoOrigen;
                primerEstado = false;
            } else {
                sb.append(" | ");
            }
            
            sb.append(actual.getTransicion().getSimbolo())
              .append(", ")
              .append(actual.getTransicion().getEstadoDestino());
            
            actual = actual.getSiguiente();
        }
        
        if (!primerEstado) {
            sb.append(" ;");
        }
        
        return sb.toString();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        
        NodoTransicion actual = cabeza;
        boolean primero = true;
        while (actual != null) {
            if (!primero) {
                sb.append(", ");
            }
            sb.append(actual.getTransicion().toString());
            actual = actual.getSiguiente();
            primero = false;
        }
        
        sb.append("]");
        return sb.toString();
    }
    
    @Override
    public Iterator<TransicionAFD> iterator() {
        return new IteradorTransiciones();
    }
    
    /**
     * Iterador personalizado para recorrer las transiciones
     */
    private class IteradorTransiciones implements Iterator<TransicionAFD> {
        private NodoTransicion actual = cabeza;
        
        @Override
        public boolean hasNext() {
            return actual != null;
        }
        
        @Override
        public TransicionAFD next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            
            TransicionAFD transicion = actual.getTransicion();
            actual = actual.getSiguiente();
            return transicion;
        }
    }
}
