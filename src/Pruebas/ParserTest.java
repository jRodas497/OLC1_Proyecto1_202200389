package Pruebas;

import Parser.Parser;
import Parser.Scanner;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.io.StringReader;
import Models.Salida;

public class ParserTest {
    public static void main(String content) throws Exception {
        analizar(content);
    }

    public static void analizar(String content) throws Exception {
        try {
            Scanner scanner;
            scanner = new Scanner(new BufferedReader(new StringReader(content)));
            Parser parser = new Parser(scanner);
            parser.parse();

            String salida = "";

            for (String instr : Salida.salidaConsola) {
                salida += instr.toString() + "\n";
            }

            System.out.println("Parseo exitoso");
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