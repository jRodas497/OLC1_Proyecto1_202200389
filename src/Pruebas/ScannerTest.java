package Pruebas;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import Parser.Scanner;
import java_cup.runtime.Symbol;

// import Clases.Errores.ErrorLexico;
// import Clases.Utilidades.Salida;
// import java_cup.runtime.Symbol;
// import Pruebas.Scanner;

public class ScannerTest {
    // Clase utilitaria interna para pruebas
    public static class Salida {
        public static List<String> tokens = new ArrayList<>();
        public static List<Integer> filas = new ArrayList<>();
        public static List<Integer> columnas = new ArrayList<>();
        public static List<String> tipos = new ArrayList<>();
        public static List<String> salidaConsola = new ArrayList<>();
    }
    public static void main(String content) throws Exception {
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
                    Salida.tipos.add(String.valueOf(token.sym));
                }
            } while (token != null && token.value != null);

            // for (ErrorLexico error : scanner.getErroresLexicos()) {
            //     Salida.salidaConsola.add(error.toString());
            // }

            // Imprimir tokens encontrados
            System.out.println("Tokens encontrados:");
            for (int i = 0; i < Salida.tokens.size(); i++) {
                System.out.println("Token: " + Salida.tokens.get(i) + ", Tipo: " + Salida.tipos.get(i) + ", Fila: " + Salida.filas.get(i) + ", Columna: " + Salida.columnas.get(i));
            }
            // Imprimir errores léxicos
            if (!Salida.salidaConsola.isEmpty()) {
                System.out.println("Errores léxicos:");
                for (String err : Salida.salidaConsola) {
                    System.out.println(err);
                }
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

            String texto = "";
            String linea;
            while ((linea = br.readLine()) != null) {
                texto += linea + "\n";
            }
            br.close();
            fis.close();
            return texto;
        }
        catch(Exception e) {
            System.out.println(e);
        }
        return "";
    }
}