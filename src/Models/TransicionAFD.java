package Models;

public class TransicionAFD {
    private String estadoOrigen;
    private String simbolo;
    private String estadoDestino;

    public TransicionAFD(String estadoOrigen, String simbolo, String estadoDestino) {
        this.estadoOrigen = estadoOrigen;
        this.simbolo = simbolo;
        this.estadoDestino = estadoDestino;
    }

    public String getEstadoOrigen() {
        return estadoOrigen;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public String getEstadoDestino() {
        return estadoDestino;
    }

    @Override
    public String toString() {
        return estadoOrigen + " -> [" + simbolo + "], " + estadoDestino;
    }
}