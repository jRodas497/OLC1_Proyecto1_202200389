package Models;

/**
 * Nodo para la lista enlazada de transiciones AFD
 */
public class NodoTransicion {
    private TransicionAFD transicion;
    private NodoTransicion siguiente;
    
    public NodoTransicion(TransicionAFD transicion) {
        this.transicion = transicion;
        this.siguiente = null;
    }
    
    // Getters y Setters
    public TransicionAFD getTransicion() {
        return transicion;
    }
    
    public void setTransicion(TransicionAFD transicion) {
        this.transicion = transicion;
    }
    
    public NodoTransicion getSiguiente() {
        return siguiente;
    }
    
    public void setSiguiente(NodoTransicion siguiente) {
        this.siguiente = siguiente;
    }
    
    @Override
    public String toString() {
        return transicion.toString();
    }
}
