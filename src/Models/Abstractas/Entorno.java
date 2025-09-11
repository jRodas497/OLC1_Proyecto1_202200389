package Models.Abstractas;

import Models.AFD;
import Models.AP;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Entorno {
    private String nombre;
    private Map<String, AFD> afdMap = new TreeMap<>();
    private Map<String, AP> apMap = new TreeMap<>();

    public Entorno(String nombre) {
        this.nombre = nombre;
    }

    // Guardar un AFD
    public void guardarAFD(String nombre, List<String> estados, List<String> alfabeto, String estadoInicial, List<String> aceptacion, List<Map<String, String>> transiciones) {
        AFD afd = new AFD(nombre, estadoInicial, transiciones, aceptacion);
        afd.setEstados(estados);
        afd.setAlfabeto(alfabeto);
        afd.setEstadosAceptacion(aceptacion);
        afdMap.put(nombre, afd);
    }

    // Guardar un AP
    public void guardarAP(String nombre, List<String> estados, List<String> alfabeto, List<String> pila, String estadoInicial, List<String> aceptacion, List<Map<String, String>> transiciones) {
        AP ap = new AP(nombre, estadoInicial, aceptacion);
        ap.setEstados(estados);
        ap.setAlfabeto(alfabeto);
        ap.setSimbolosPila(pila);
        ap.setTransiciones(transiciones);
        apMap.put(nombre, ap);
    }

    // Ver automatas
    public java.util.List<String> verAFDs() {
        return new java.util.ArrayList<>(afdMap.keySet());
    }
    public java.util.List<String> verAPs() {
        return new java.util.ArrayList<>(apMap.keySet());
    }

    // Obtener un AFD o AP por nombre
    public AFD getAFD(String nombre) {
        return afdMap.get(nombre);
    }
    public AP getAP(String nombre) {
        return apMap.get(nombre);
    }
}
 