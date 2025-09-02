package Pruebas;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import Parser.Scanner;
import Parser.Terminal; // o import Parser.sym; según tu proyecto
import java_cup.runtime.Symbol;

public class ScannerTest {
    public static class Salida {
        public static List<String> tokens = new ArrayList<>();
        public static List<Integer> filas = new ArrayList<>();
        public static List<Integer> columnas = new ArrayList<>();
        public static List<String> tipos = new ArrayList<>();
        public static List<String> salidaConsola = new ArrayList<>();
    }

    public static void main(String content) throws Exception {
        // Analizar archivo de ejemplo
        String contenido = readInput("Inputs/afd_ejemplo.txt"); // Cambia la ruta si lo necesitas
        analizar(contenido);

        // O analizar un string directamente:
        // analizar("texto a analizar");
    }

    public static void analizar(String content) throws Exception {
        try {
            Scanner scanner = new Scanner(
                    new BufferedReader(
                            new StringReader(content)
                    )
            );
            Symbol token;
            Salida.tokens.clear();
            Salida.filas.clear();
            Salida.columnas.clear();
            Salida.tipos.clear();

            do {
                token = scanner.next_token();
                if (token != null && token.value != null) {
                    Salida.tokens.add(token.value.toString());
                    Salida.filas.add(token.left);
                    Salida.columnas.add(token.right);
                    Salida.tipos.add(Terminal.terminalNames[token.sym]); // Si existe el arreglo terminalNames
                }
            } while (token != null && token.value != null);

            System.out.println("Tokens encontrados:");
            for (int i = 0; i < Salida.tokens.size(); i++) {
                System.out.println("Token: " + Salida.tokens.get(i) + ", Tipo: " + Salida.tipos.get(i) + ", Fila: " + Salida.filas.get(i) + ", Columna: " + Salida.columnas.get(i));
            }
        } catch (Exception e) {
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
            System.out.println(e);
        }
        return "";
    }
}