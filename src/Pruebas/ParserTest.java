package Pruebas;

import Parser.Parser;
import Parser.Scanner;
import Models.Abstractas.Instruccion;
import java_cup.runtime.Symbol;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.List;
import Parser.Terminal;
import Models.AFD;
import Models.Salida;

public class ParserTest {
    public static void main(String content) throws Exception {
        analizar(content);
    }

    public static void analizar(String content) throws Exception {
    
    System.err.println("Analizando contenido:\n" + content);
    Scanner scanner = new Scanner(new BufferedReader(new StringReader(content)));
    Parser parser = new Parser(scanner);
    parser.debug_parse();

    Symbol sym = null;
    Symbol lastSym = null;

    try {
        Symbol token = null;
        do {
            lastSym = token;
            token = scanner.next_token(); // leer tokens uno por uno
        } while (token != null && token.value != null);

        sym = parser.parse();

        if (sym == null || sym.value == null) {
            System.err.println("Error: análisis falló.");
            if (lastSym != null) {
                System.err.println("Último token antes del error: " + lastSym.value
                        + ", Tipo: " + Terminal.terminalNames[lastSym.sym]
                        + ", fila: " + lastSym.left
                        + ", columna: " + lastSym.right);
            }
            return;
        }

        Object resultado = sym.value;

        if(resultado == null){
            System.err.println("Resultado parseado es null, hubo un error.");
        } else {
            System.out.println("Objeto parseado: " + resultado);
        }

        if (resultado instanceof java.util.List) {
            @SuppressWarnings("unchecked")
            java.util.List<Object> listaParseada = (java.util.List<Object>) resultado;

            for (Object obj : listaParseada) {
                if (obj instanceof Instruccion) {
                    ((Instruccion) obj).ejecutar();
                } else {
                    System.out.println("Objeto parseado: " + obj);
                }
            }
        }

        String salida = "";
        for (String instr : Salida.salidaConsola) {
            salida += instr + "\n";
        }

        System.out.println("Salida consola:");
        System.out.println(salida);
        System.out.println("Parseo exitoso");

    } catch (Exception e) {
        // Solo usa lastSym que ya declaraste y controlaste
        if (lastSym != null) {
            System.err.println("Último token antes del error: " + lastSym.value
                    + ", Tipo: " + Terminal.terminalNames[lastSym.sym]
                    + ", fila: " + lastSym.left
                    + ", columna: " + lastSym.right);
        }
        e.printStackTrace();
    }
}


    public static String readInput(String path) {
        try {
            File archivo = new File(path);
            FileInputStream fis = new FileInputStream(archivo);
            InputStreamReader isr = new InputStreamReader(fis,"UTF-8");
            BufferedReader br = new BufferedReader(isr);
            StringBuilder texto = new StringBuilder();
            String linea;
            while ((linea = br.readLine()) != null) {
                texto.append(linea).append("\n");
            }
            br.close();
            fis.close();
            return texto.toString();
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        return "";
    }
}