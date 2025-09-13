package Pruebas;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import Parser.Scanner;
import Parser.Terminal;
import java_cup.runtime.Symbol;
import Models.*;

public class ScannerTest {

    public static void main(String content) throws Exception {
        analizar(content);
    }

    public static void analizar(String content) throws Exception {
        try {
            Scanner scanner = new Scanner(
                    new BufferedReader(
                            new StringReader(content)
                    )
            );
            Symbol token = null;
            Symbol lastSym = null;

            Salida.limpiarTokens();
            Salida.limpiarErrores();
            Salida.limpiarSalida();

            do {
                lastSym = token;
                token = scanner.next_token();
                if (token != null && token.value != null) {
                    Salida.tokens.add(token.value.toString());
                    Salida.filas.add(token.left);
                    Salida.columnas.add(token.right);
                    Salida.tipos.add(Terminal.terminalNames[token.sym]); // Si existe el arreglo terminalNames
                }
            } while (token != null && token.value != null);

            if (lastSym != null) {
                System.err.println("Último token antes del error: " + lastSym.value 
                    + ", Tipo: " + Terminal.terminalNames[lastSym.sym]
                    + ", fila: " + lastSym.left
                    + ", columna: " + lastSym.right);
            }       

            System.out.println("\n Tokens encontrados:");
            for (int i = 0; i < Salida.tokens.size(); i++) {
                System.out.println("\nToken: " + Salida.tokens.get(i) + ", Tipo: " + Salida.tipos.get(i) + ", Fila: " + Salida.filas.get(i) + ", Columna: " + Salida.columnas.get(i));
            }
            for (ErrorLexico error : scanner.getErroresLexicos()) {
                Salida.salidaConsola.add(error.toString());
            }
            for (String salida : Salida.salidaConsola) {
                System.out.println(salida);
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