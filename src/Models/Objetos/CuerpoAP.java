package Models.Objetos;

import java.util.ArrayList;

public class CuerpoAP {
	public ArrayList<String> estados;
	public ArrayList<String> alfabeto;
	public ArrayList<String> pila;
	public String estadoInicial;
	public ArrayList<String> estadosAceptacion;
	public ArrayList<Transicion> transiciones;

	public CuerpoAP(ArrayList<String> estados, ArrayList<String> alfabeto, ArrayList<String> pila, String estadoInicial, ArrayList<String> estadosAceptacion, ArrayList<Transicion> transiciones) {
		this.estados = estados;
		this.alfabeto = alfabeto;
		this.pila = pila;
		this.estadoInicial = estadoInicial;
		this.estadosAceptacion = estadosAceptacion;
		this.transiciones = transiciones;
	}
}
