import Models.AFD;
import Models.ListaEnlazadaTransiciones;
import Models.ProcesadorTransiciones;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Definir componentes del AFD
        List<String> estados = Arrays.asList("S", "A", "B", "C");
        List<String> alfabeto = Arrays.asList("0", "1");
        String estadoInicial = "S";
        List<String> estadosAceptacion = Arrays.asList("B", "C");
        
        // Cadena de transiciones en el formato especificado
        String transicionesTexto = "S -> 1, A | 0, B ; A -> 1, A | 0, B ; B -> 0, C | 1, A ; C -> 1, A ;";
        
        try {
            System.out.println("Procesando transiciones...");
            
            // Procesar transiciones con validación de estados y alfabeto
            ListaEnlazadaTransiciones transiciones = ProcesadorTransiciones.procesarTransicionesConValidacion(
                transicionesTexto, estados, alfabeto);
            
            // Crear AFD con validaciones automáticas
            AFD afd = new AFD("AFD_1", estados, alfabeto, estadoInicial, estadosAceptacion, transiciones);
            
            System.out.println("✓ AFD creado exitosamente");
            System.out.println("Nombre: " + afd.getNombre());
            System.out.println("Total de transiciones: " + afd.getTransiciones().getTamaño());
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}