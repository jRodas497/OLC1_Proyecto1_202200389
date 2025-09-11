package Models.Instrucciones;

import Models.Abstractas.Instruccion;
import Models.Entorno.Entorno;
import Models.Objetos.CuerpoAFD;
import Models.Utilidades.TipoInstruccion;

public class GuardarAutomata extends Instruccion {
    String nombre;
    String tipo;
    CuerpoAFD cuerpo;

    public GuardarAutomata(String nombre, String tipo, CuerpoAFD cuerpo) {
        super(TipoInstruccion.AFD);
        this.nombre = nombre;
        this.tipo = tipo;
        this.cuerpo = cuerpo;
    }

    @Override
    public void ejecutar(Entorno entorno) {
        entorno.guardarAutomata(nombre.replaceAll("\"", ""), tipo, cuerpo);
    }
}