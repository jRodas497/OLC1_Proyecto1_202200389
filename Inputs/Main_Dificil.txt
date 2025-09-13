import Models.AFD;
import Models.AP;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // ==============================================================
        //                          Archivo Dificil
        // ==============================================================
        // --- AFD Alfabeticos ---
        List<String> estadosAlfabeticos = Arrays.asList("E0", "E1", "E2", "E3", "E4", "E5", "E6");
        List<String> alfabetoAlfabeticos = Arrays.asList("a", "b", "c", "d", "h");
        String estadoInicialAlfabeticos = "E0";
        List<String> aceptacionAlfabeticos = Arrays.asList("E4");
        List<Map<String, String>> transicionesAlfabeticos = new ArrayList<>();
        transicionesAlfabeticos.add(Map.of("origen", "E0", "simbolo", "h", "destino", "E1"));
        transicionesAlfabeticos.add(Map.of("origen", "E0", "simbolo", "b", "destino", "E2"));
        transicionesAlfabeticos.add(Map.of("origen", "E0", "simbolo", "c", "destino", "E3"));
        transicionesAlfabeticos.add(Map.of("origen", "E0", "simbolo", "a", "destino", "E4"));
        transicionesAlfabeticos.add(Map.of("origen", "E1", "simbolo", "b", "destino", "E2"));
        transicionesAlfabeticos.add(Map.of("origen", "E1", "simbolo", "c", "destino", "E3"));
        transicionesAlfabeticos.add(Map.of("origen", "E1", "simbolo", "a", "destino", "E4"));
        transicionesAlfabeticos.add(Map.of("origen", "E2", "simbolo", "c", "destino", "E4"));
        transicionesAlfabeticos.add(Map.of("origen", "E3", "simbolo", "d", "destino", "E4"));
        transicionesAlfabeticos.add(Map.of("origen", "E4", "simbolo", "a", "destino", "E4"));
        transicionesAlfabeticos.add(Map.of("origen", "E4", "simbolo", "b", "destino", "E5"));
        transicionesAlfabeticos.add(Map.of("origen", "E4", "simbolo", "c", "destino", "E6"));
        transicionesAlfabeticos.add(Map.of("origen", "E5", "simbolo", "c", "destino", "E4"));
        transicionesAlfabeticos.add(Map.of("origen", "E6", "simbolo", "d", "destino", "E4"));
        AFD afdAlfabeticos = new AFD("Alfabeticos", estadosAlfabeticos, alfabetoAlfabeticos, estadoInicialAlfabeticos, aceptacionAlfabeticos, transicionesAlfabeticos);

        // --- AFD Alfanumericos ---
        List<String> estadosAlfanumericos = Arrays.asList("S0", "S1", "S2", "S3", "S4", "S5", "S6", "S7", "S8");
        List<String> alfabetoAlfanumericos = Arrays.asList("a", "b", "c", "x", "y", "z", "0", "1");
        String estadoInicialAlfanumericos = "S0";
        List<String> aceptacionAlfanumericos = Arrays.asList("S3", "S6", "S7");
        List<Map<String, String>> transicionesAlfanumericos = new ArrayList<>();
        transicionesAlfanumericos.add(Map.of("origen", "S0", "simbolo", "a", "destino", "S1"));
        transicionesAlfanumericos.add(Map.of("origen", "S0", "simbolo", "x", "destino", "S2"));
        transicionesAlfanumericos.add(Map.of("origen", "S0", "simbolo", "1", "destino", "S3"));
        transicionesAlfanumericos.add(Map.of("origen", "S0", "simbolo", "0", "destino", "S3"));
        transicionesAlfanumericos.add(Map.of("origen", "S1", "simbolo", "b", "destino", "S4"));
        transicionesAlfanumericos.add(Map.of("origen", "S1", "simbolo", "x", "destino", "S2"));
        transicionesAlfanumericos.add(Map.of("origen", "S2", "simbolo", "y", "destino", "S5"));
        transicionesAlfanumericos.add(Map.of("origen", "S3", "simbolo", "0", "destino", "S3"));
        transicionesAlfanumericos.add(Map.of("origen", "S3", "simbolo", "1", "destino", "S3"));
        transicionesAlfanumericos.add(Map.of("origen", "S4", "simbolo", "c", "destino", "S6"));
        transicionesAlfanumericos.add(Map.of("origen", "S5", "simbolo", "z", "destino", "S7"));
        transicionesAlfanumericos.add(Map.of("origen", "S6", "simbolo", "a", "destino", "S8"));
        transicionesAlfanumericos.add(Map.of("origen", "S8", "simbolo", "b", "destino", "S4"));
        AFD afdAlfanumericos = new AFD("Alfanumericos", estadosAlfanumericos, alfabetoAlfanumericos, estadoInicialAlfanumericos, aceptacionAlfanumericos, transicionesAlfanumericos);

        // --- AFD Letras ---
        List<String> estadosLetras = Arrays.asList("E0", "E1", "E2", "E3", "E4", "E6", "E7");
        List<String> alfabetoLetras = Arrays.asList("a", "b", "c");
        String estadoInicialLetras = "E0";
        List<String> aceptacionLetras = Arrays.asList("E7");
        List<Map<String, String>> transicionesLetras = new ArrayList<>();
        transicionesLetras.add(Map.of("origen", "E0", "simbolo", "a", "destino", "E1"));
        transicionesLetras.add(Map.of("origen", "E0", "simbolo", "b", "destino", "E2"));
        transicionesLetras.add(Map.of("origen", "E0", "simbolo", "c", "destino", "E3"));
        transicionesLetras.add(Map.of("origen", "E1", "simbolo", "a", "destino", "E1"));
        transicionesLetras.add(Map.of("origen", "E1", "simbolo", "c", "destino", "E4"));
        transicionesLetras.add(Map.of("origen", "E2", "simbolo", "b", "destino", "E5"));
        transicionesLetras.add(Map.of("origen", "E3", "simbolo", "c", "destino", "E3"));
        transicionesLetras.add(Map.of("origen", "E3", "simbolo", "b", "destino", "E6"));
        transicionesLetras.add(Map.of("origen", "E4", "simbolo", "b", "destino", "E6"));
        transicionesLetras.add(Map.of("origen", "E5", "simbolo", "c", "destino", "E4"));
        transicionesLetras.add(Map.of("origen", "E6", "simbolo", "a", "destino", "E7"));
        AFD afdLetras = new AFD("Letras", estadosLetras, alfabetoLetras, estadoInicialLetras, aceptacionLetras, transicionesLetras);

        // --- AP_5 ---
        List<String> estadosAP5 = Arrays.asList("i", "q", "r", "f");
        List<String> alfabetoAP5 = Arrays.asList("a", "b");
        List<String> pilaAP5 = Arrays.asList("a", "b", "#");
        String estadoInicialAP5 = "i";
        List<String> aceptacionAP5 = Arrays.asList("f");
        List<Map<String, String>> transicionesAP5 = new ArrayList<>();
        transicionesAP5.add(Map.of("origen", "i", "entrada", "$", "tope", "$", "destino", "q", "apilar", "#"));
        transicionesAP5.add(Map.of("origen", "q", "entrada", "a", "tope", "$", "destino", "q", "apilar", "a"));
        transicionesAP5.add(Map.of("origen", "q", "entrada", "b", "tope", "a", "destino", "r", "apilar", "$"));
        transicionesAP5.add(Map.of("origen", "r", "entrada", "b", "tope", "a", "destino", "r", "apilar", "$"));
        transicionesAP5.add(Map.of("origen", "r", "entrada", "$", "tope", "#", "destino", "f", "apilar", "$"));
        AP ap5 = new AP("AP_5", estadosAP5, alfabetoAP5, pilaAP5, estadoInicialAP5, aceptacionAP5, transicionesAP5);

        // --- AP_6 ---
        List<String> estadosAP6 = Arrays.asList("q0", "q1", "q2", "qf");
        List<String> alfabetoAP6 = Arrays.asList("0", "1");
        List<String> pilaAP6 = Arrays.asList("0", "1", "#");
        String estadoInicialAP6 = "q0";
        List<String> aceptacionAP6 = Arrays.asList("qf");
        List<Map<String, String>> transicionesAP6 = new ArrayList<>();
        transicionesAP6.add(Map.of("origen", "q0", "entrada", "$", "tope", "$", "destino", "q1", "apilar", "#"));
        transicionesAP6.add(Map.of("origen", "q1", "entrada", "0", "tope", "$", "destino", "q1", "apilar", "0"));
        transicionesAP6.add(Map.of("origen", "q1", "entrada", "1", "tope", "0", "destino", "q2", "apilar", "$"));
        transicionesAP6.add(Map.of("origen", "q2", "entrada", "1", "tope", "0", "destino", "q2", "apilar", "$"));
        transicionesAP6.add(Map.of("origen", "q2", "entrada", "0", "tope", "#", "destino", "qf", "apilar", "$"));
        AP ap6 = new AP("AP_6", estadosAP6, alfabetoAP6, pilaAP6, estadoInicialAP6, aceptacionAP6, transicionesAP6);

        // ==============
        // Pruebas afdAlfabeticos
        // ==============
        System.out.println("Alfabeticos(\"aa\"): " + afdAlfabeticos.validarCadena("aa"));
        System.out.println("Alfabeticos(\"abccd\"): " + afdAlfabeticos.validarCadena("abccd"));
        System.out.println("Alfabeticos(\"hbcc\"): " + afdAlfabeticos.validarCadena("hbcc"));
        System.out.println("Alfabeticos(\"cdb\"): " + afdAlfabeticos.validarCadena("cdb"));

        // ==============
        // Pruebas afdAlfanumericos
        // ==============
        System.out.println("Alfanumericos(\"0000000\"): " + afdAlfanumericos.validarCadena("0000000"));
        System.out.println("Alfanumericos(\"0000001\"): " + afdAlfanumericos.validarCadena("0000001"));
        System.out.println("Alfanumericos(\"0000001b\"): " + afdAlfanumericos.validarCadena("0000001b"));
        System.out.println("Alfanumericos(\"abca\"): " + afdAlfanumericos.validarCadena("abca"));
        System.out.println("Alfanumericos(\"xy\"): " + afdAlfanumericos.validarCadena("xy"));
        System.out.println("Alfanumericos(\"axy\"): " + afdAlfanumericos.validarCadena("axy"));

        // ==============
        // Pruebas afdLetras
        // ==============
        System.out.println("Letras(\"aaaaaaaa\"): " + afdLetras.validarCadena("aaaaaaaa"));
        System.out.println("Letras(\"bbbcba\"): " + afdLetras.validarCadena("bbbcba"));
        System.out.println("Letras(\"cccccba\"): " + afdLetras.validarCadena("cccccba"));
        System.out.println("Letras(\"cba\"): " + afdLetras.validarCadena("cba"));

        // ==============
        // Pruebas AP_5 y AP_6
        // ==============
        System.out.println("AP_5(\"aabbb\"): " + ap5.validarCadena("aabbb"));
        System.out.println("AP_6(\"0011\"): " + ap6.validarCadena("0011"));
    }
}