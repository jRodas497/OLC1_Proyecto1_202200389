package Pruebas;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.StringReader;

import Parser.Parser;
import Parser.Scanner;

public class ParserTest {
    public static void main(String[] args) throws Exception {
        // Si quieres analizar un archivo:
        String contenido = readInput("Inputs/afd_ejemplo.txt"); 
        analizar(contenido);
    }

    public static void analizar(String content) throws Exception {
        try {
            Scanner scanner = new Scanner(
                    new BufferedReader(
                            new StringReader(content)
                    )
            );
            Parser parser = new Parser(scanner);
            parser.parse();
            System.out.println("Parseo exitoso (no se ejecutan instrucciones, solo análisis sintáctico)");
        } catch (Exception e) {
            System.err.println("Syntax error at character on input");
            e.printStackTrace();
            throw new Exception("Can't recover from previous error(s)");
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