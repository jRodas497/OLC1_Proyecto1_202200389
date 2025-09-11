package Models.Abstractas;

import Models.Entorno.Entorno;
import Models.Utils.TipoInstruccion;

public abstract class Instruccion {
    TipoInstruccion tipoInstruccion;
    public Instruccion(TipoInstruccion tipoInstruccion) {
        this.tipoInstruccion = tipoInstruccion;
    }

    public abstract void ejecutar(Entorno entorno);
}