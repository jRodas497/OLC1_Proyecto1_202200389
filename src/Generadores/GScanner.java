package Generadores;

import java.io.File;

public class GScanner {
    public static void main(String[] args) {
        try {
            jflex.Main.generate(new File("src/Parser/Scanner.flex"));
            System.out.println("Scanner generado exitosamente.");
        } catch (Exception e) {
            System.out.println("Error generando scanner: " + e);
        }
    }
}