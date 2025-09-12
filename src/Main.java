import Models.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        /* try {
            MainView.main(new String[0]);
        } catch (Exception e) {
            e.printStackTrace();
        } */

        /*List<String> estados = Arrays.asList("S", "A", "B", "C");
        List<String> alfabeto = Arrays.asList("0", "1");
        String estadoInicial = "S";
        List<String> estadosAceptacion = Arrays.asList("B", "C");
        List<Map<String, String>> transiciones = new ArrayList<>();

        // S -> 1, A | 0, B
        Map<String, String> t1 = new HashMap<>();
        t1.put("origen", "S"); 
        t1.put("simbolo", "1"); 
        t1.put("destino", "A");
        Map<String, String> t2 = new HashMap<>();
        t2.put("origen", "S"); 
        t2.put("simbolo", "0"); 
        t2.put("destino", "B");
        // A -> 1, A | 0, B
        Map<String, String> t3 = new HashMap<>();
        t3.put("origen", "A"); 
        t3.put("simbolo", "1"); 
        t3.put("destino", "A");
        Map<String, String> t4 = new HashMap<>();
        t4.put("origen", "A"); 
        t4.put("simbolo", "0"); 
        t4.put("destino", "B");
        // B -> 0, C | 1, A
        Map<String, String> t5 = new HashMap<>();
        t5.put("origen", "B"); 
        t5.put("simbolo", "0"); 
        t5.put("destino", "C");
        Map<String, String> t6 = new HashMap<>();
        t6.put("origen", "B"); 
        t6.put("simbolo", "1"); 
        t6.put("destino", "A");
        // C -> 1, A
        Map<String, String> t7 = new HashMap<>();
        t7.put("origen", "C"); 
        t7.put("simbolo", "1"); 
        t7.put("destino", "A");

        transiciones.add(t1); transiciones.add(t2);
        transiciones.add(t3); transiciones.add(t4);
        transiciones.add(t5); transiciones.add(t6);
        transiciones.add(t7);

        AFD afd = new AFD("AFD_1", estados, alfabeto, estadoInicial, estadosAceptacion, transiciones);

        afd.validarAFD();
        afd.mostrarInformacion();

        // Prueba de cadenas
        String[] cadenas = {"1", "0", "10", "100", "101", "110", "1101", "1001", "1000"};
        for (String cadena : cadenas) {
            boolean aceptada = afd.validarCadena(cadena);
            System.out.println("Cadena: " + cadena + " -> " + (aceptada ? "ACEPTADA" : "NO ACEPTADA"));
        }

        // Mostrar la salida acumulada
        System.out.println("\n=== Salida acumulada ===");
        for (String msg : Salida.salidaConsola) {
            System.out.println(msg);
        }          */

        // Definición del AFD_Simple
        /* List<String> estados = Arrays.asList("S", "F");
        List<String> alfabeto = Arrays.asList("0", "1");
        String estadoInicial = "S";
        List<String> estadosAceptacion = Arrays.asList("F");
        List<Map<String, String>> transiciones = new ArrayList<>();

        // S -> 0, F | 1, S
        Map<String, String> t1 = new HashMap<>();
        t1.put("origen", "S"); 
        t1.put("simbolo", "0"); 
        t1.put("destino", "F");
        Map<String, String> t2 = new HashMap<>();
        t2.put("origen", "S"); 
        t2.put("simbolo", "1"); 
        t2.put("destino", "S");
        // F -> 0, F | 1, S
        Map<String, String> t3 = new HashMap<>();
        t3.put("origen", "F"); 
        t3.put("simbolo", "0"); 
        t3.put("destino", "F");
        Map<String, String> t4 = new HashMap<>();
        t4.put("origen", "F"); 
        t4.put("simbolo", "1"); 
        t4.put("destino", "S");

        transiciones.add(t1); transiciones.add(t2);
        transiciones.add(t3); transiciones.add(t4);

        AFD afd = new AFD("AFD_Simple", estados, alfabeto, estadoInicial, estadosAceptacion, transiciones);

        afd.validarAFD();
        afd.mostrarInformacion();

        // Prueba de cadenas
        String[] cadenas = {"1010", "0", "1", "11", "100", "1100"};
        for (String cadena : cadenas) {
            boolean aceptada = afd.validarCadena(cadena);
            System.out.println("Cadena: " + cadena + " -> " + (aceptada ? "ACEPTADA" : "NO ACEPTADA"));
        }

        afd.exportarGraphviz();

        // Mostrar la salida acumulada
        System.out.println("\n=== Salida acumulada ===");
        for (String msg : Salida.salidaConsola) {
            System.out.println(msg);
        } */

        // Definición del AFD_Par1 (pares de 1's)
        /* List<String> estados = Arrays.asList("S", "A");
        List<String> alfabeto = Arrays.asList("0", "1");
        String estadoInicial = "S";
        List<String> estadosAceptacion = Arrays.asList("S");
        List<Map<String, String>> transiciones = new ArrayList<>();

        // S -> 0, S | 1, A
        Map<String, String> t1 = new HashMap<>();
        t1.put("origen", "S"); 
        t1.put("simbolo", "0"); 
        t1.put("destino", "S");
        Map<String, String> t2 = new HashMap<>();
        t2.put("origen", "S"); 
        t2.put("simbolo", "1"); 
        t2.put("destino", "A");
        // A -> 0, A | 1, S
        Map<String, String> t3 = new HashMap<>();
        t3.put("origen", "A"); 
        t3.put("simbolo", "0"); 
        t3.put("destino", "A");
        Map<String, String> t4 = new HashMap<>();
        t4.put("origen", "A"); 
        t4.put("simbolo", "1"); 
        t4.put("destino", "S");

        transiciones.add(t1); transiciones.add(t2);
        transiciones.add(t3); transiciones.add(t4);

        AFD afd = new AFD("AFD_Par1", estados, alfabeto, estadoInicial, estadosAceptacion, transiciones);

        afd.validarAFD();
        afd.mostrarInformacion();

        // Prueba solo con la cadena "1101"
        String cadena = "1101";
        boolean aceptada = afd.validarCadena(cadena);
        System.out.println("Cadena: " + cadena + " -> " + (aceptada ? "ACEPTADA" : "NO ACEPTADA"));

        afd.exportarGraphviz();

        // Mostrar la salida acumulada
        System.out.println("\n=== Salida acumulada ===");
        for (String msg : Salida.salidaConsola) {
            System.out.println(msg);
        }    */
        
        // Definición del AP_ab
        /* List<String> estados = Arrays.asList("I", "P", "F");
        List<String> alfabeto = Arrays.asList("a", "b");
        List<String> simbolosPila = Arrays.asList("a", "#");
        String estadoInicial = "I";
        List<String> estadosAceptacion = Arrays.asList("F");
        List<Map<String, String>> transiciones = new ArrayList<>();

        // I ($) -> ($), P : (#)
        Map<String, String> t1 = new HashMap<>();
        t1.put("origen", "I"); 
        t1.put("entrada", "$"); 
        t1.put("tope", "$"); 
        t1.put("destino", "P"); 
        t1.put("apilar", "#");
        // P (a) -> ($), P : (a)
        Map<String, String> t2 = new HashMap<>();
        t2.put("origen", "P"); 
        t2.put("entrada", "a"); 
        t2.put("tope", "$"); 
        t2.put("destino", "P"); 
        t2.put("apilar", "a");
        // P (b) -> (a), P : ($)
        Map<String, String> t3 = new HashMap<>();
        t3.put("origen", "P"); 
        t3.put("entrada", "b"); 
        t3.put("tope", "a"); 
        t3.put("destino", "P"); 
        t3.put("apilar", "$");
        // P ($) -> (#), F : ($)
        Map<String, String> t4 = new HashMap<>();
        t4.put("origen", "P"); 
        t4.put("entrada", "$"); 
        t4.put("tope", "#"); 
        t4.put("destino", "F"); 
        t4.put("apilar", "$");

        transiciones.add(t1); transiciones.add(t2); transiciones.add(t3); transiciones.add(t4);

        AP ap = new AP("AP_ab", estados, alfabeto, simbolosPila, estadoInicial, estadosAceptacion, transiciones);

        ap.validarAP();
        ap.mostrarInformacion();

        String cadenaPrueba = "aabb";

        boolean aceptadaPrueba = ap.validarCadena(cadenaPrueba);
        System.out.println("Cadena: " + cadenaPrueba + " -> " + (aceptadaPrueba ? "ACEPTADA" : "NO ACEPTADA"));

        // Mostrar la salida acumulada
        System.out.println("\n=== Salida acumulada ===");
        for (String msg : Salida.salidaConsola) {
            System.out.println(msg);
        }    */
        
        // Ejemplo de construcción del AP para a^n b^n
        /*List<String> estados = Arrays.asList("I", "A", "F");
        List<String> alfabeto = Arrays.asList("a", "b");
        List<String> simbolosPila = Arrays.asList("a", "#");
        String estadoInicial = "I";
        List<String> estadosAceptacion = Arrays.asList("F");
        List<Map<String, String>> transiciones = new ArrayList<>();

        // I ($) -> ($), A : (#)
        Map<String, String> t1 = new HashMap<>();
        t1.put("origen", "I");
        t1.put("entrada", "$");
        t1.put("tope", "$");
        t1.put("destino", "A");
        t1.put("apilar", "#");
        transiciones.add(t1);

        // A (a) -> ($), A : (a)
        Map<String, String> t2 = new HashMap<>();
        t2.put("origen", "A");
        t2.put("entrada", "a");
        t2.put("tope", "$");
        t2.put("destino", "A");
        t2.put("apilar", "a");
        transiciones.add(t2);

        // A (b) -> (a), A : ($)
        Map<String, String> t3 = new HashMap<>();
        t3.put("origen", "A");
        t3.put("entrada", "b");
        t3.put("tope", "a");
        t3.put("destino", "A");
        t3.put("apilar", "$");
        transiciones.add(t3);

        // A ($) -> (#), F : ($)
        Map<String, String> t4 = new HashMap<>();
        t4.put("origen", "A");
        t4.put("entrada", "$");
        t4.put("tope", "#");
        t4.put("destino", "F");
        t4.put("apilar", "$");
        transiciones.add(t4);

        // Instancia del AP
        AP ap_anbn = new AP("AP_anbn", estados, alfabeto, simbolosPila, estadoInicial, estadosAceptacion, transiciones);

        ap_anbn.validarAP();
        ap_anbn.mostrarInformacion();

        String[] cadenas = {
            "ab", "aabb", "aaabbb", "aaaabbbb",         // válidas
            "aabbb", "abb", "a", "b", "", "ba", "abab", // inválidas
            "aababb", "abbbabbaba"                      // más inválidas
        };
        for (String cadenaPrueba : cadenas) {
            boolean aceptadaPrueba = ap_anbn.validarCadena(cadenaPrueba);
            System.out.println("Cadena: " + cadenaPrueba + " -> " + (aceptadaPrueba ? "ACEPTADA" : "NO ACEPTADA"));
        }

        // Mostrar la salida acumulada
        System.out.println("\n=== Salida acumulada ===");
        for (String msg : Salida.salidaConsola) {
            System.out.println(msg);
        }    */
    
        // AFD de PDF
        List<String> estadosEj = Arrays.asList("S", "A", "B", "C");
        List<String> alfabetoEj = Arrays.asList("0", "1");
        String estadoInicialEj = "S";
        List<String> estadosAceptacionEj = Arrays.asList("B", "C");
        List<Map<String, String>> transicionesEj = new ArrayList<>();

        // S -> 1, A | 0, B
        Map<String, String> t1Ej = new HashMap<>();
        t1Ej.put("origen", "S");
        t1Ej.put("simbolo", "1");
        t1Ej.put("destino", "A");
        Map<String, String> t2Ej = new HashMap<>();
        t2Ej.put("origen", "S");
        t2Ej.put("simbolo", "0");
        t2Ej.put("destino", "B");
        // A -> 1, A | 0, B
        Map<String, String> t3Ej = new HashMap<>();
        t3Ej.put("origen", "A");
        t3Ej.put("simbolo", "1");
        t3Ej.put("destino", "A");
        Map<String, String> t4Ej = new HashMap<>();
        t4Ej.put("origen", "A");
        t4Ej.put("simbolo", "0");
        t4Ej.put("destino", "B");
        // B -> 0, C | 1, A
        Map<String, String> t5Ej = new HashMap<>();
        t5Ej.put("origen", "B");
        t5Ej.put("simbolo", "0");
        t5Ej.put("destino", "C");
        Map<String, String> t6Ej = new HashMap<>();
        t6Ej.put("origen", "B");
        t6Ej.put("simbolo", "1");
        t6Ej.put("destino", "A");
        // C -> 1, A
        Map<String, String> t7Ej = new HashMap<>();
        t7Ej.put("origen", "C");
        t7Ej.put("simbolo", "1");
        t7Ej.put("destino", "A");

        transicionesEj.add(t1Ej); transicionesEj.add(t2Ej);
        transicionesEj.add(t3Ej); transicionesEj.add(t4Ej);
        transicionesEj.add(t5Ej); transicionesEj.add(t6Ej);
        transicionesEj.add(t7Ej);

        AFD afdEjemplo = new AFD("PDF", estadosEj, alfabetoEj, estadoInicialEj, estadosAceptacionEj, transicionesEj);

        afdEjemplo.validarAFD();
        afdEjemplo.mostrarInformacion();

        String cadena = "1100";

        boolean aceptada = afdEjemplo.validarCadena(cadena);
        System.out.println("Cadena: " + cadena + " -> " + (aceptada ? "ACEPTADA" : "NO ACEPTADA"));

        // Mostrar la salida acumulada
        System.out.println("\n=== Salida acumulada (PDF) ===");
        for (String msg : Salida.salidaConsola) {
            System.out.println(msg);
        }
    }
}