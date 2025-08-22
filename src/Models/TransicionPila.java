package Models;

import java.util.List;

public class TransicionPila {
    private String estadoDestino;
    private String simboloExtrae;
    private List<String> simbolosInserta;

    public TransicionPila(String estadoDestino, String simboloExtrae, List<String> simbolosInserta) {
        this.estadoDestino = estadoDestino;
        this.simboloExtrae = simboloExtrae;
        this.simbolosInserta = simbolosInserta;
    }

    public String getEstadoDestino() {
        return estadoDestino;
    }

    public String getSimboloExtrae() {
        return simboloExtrae;
    }

    public List<String> getSimbolosInserta() {
        return simbolosInserta;
    }
}