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

import Models.Salida;

public class ParserTest {
    public static void main(String content) throws Exception {
        analizar(content);
    }

    public static void analizar(String content) throws Exception {
        Parser parser = null;
        try {
            Scanner scanner;
            scanner = new Scanner(new BufferedReader(new StringReader(content)));
            parser = new Parser(scanner);
            parser.debug_parse();
            
            Symbol sym = parser.parse();

            if (sym == null || sym.value == null) {
                System.err.println("Error: análisis falló.");
                return;
            }

            Object resultado = sym.value;

            if (resultado instanceof java.util.List) {
                @SuppressWarnings("unchecked")
                java.util.List<Instruccion> listaParseada = (java.util.List<Instruccion>) resultado;

                // Agregamos todas las instrucciones a la lista global
                Salida.instrucciones.addAll(listaParseada);

                // Ejecutamos cada instrucción
                for (Instruccion instr : listaParseada) {
                    instr.ejecutar();
                }
            }

            String salida = "";

            for (String instr : Salida.salidaConsola) {
                salida += instr.toString() + "\n";
            }

            System.out.println("Salida consola:");
            System.out.println(salida);

            System.out.println("Parseo exitoso");
        } catch (Exception e) {
            Symbol lastSym = parser.debug_last_sym; // Si activaste debug_parse()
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